public class PersonalPlan extends AIModel
{
    private int promptsRemaining;

    public PersonalPlan(String modelName, double price, int parameterCount,
                        String contextWindow, int promptsRemaining)
    {
        super(modelName, price, parameterCount, contextWindow);
        this.promptsRemaining = promptsRemaining;
    }

    public int getPromptsRemaining()
    {
        return promptsRemaining;
    }

    public String purchasePrompts(int prompts)
    {
        if (prompts < 0)
        {
            return "Please enter a positive value or upgrade to Pro Plan.";
        }
        else
        {
            promptsRemaining = promptsRemaining + prompts;
            return "New prompts remaining: " + promptsRemaining;
        }
    }

    public String enterPrompt(String promptText, int responseLength)
    {
        if (promptsRemaining > 0)
        {
            promptsRemaining = promptsRemaining - 1;

            return "Prompt: " + promptText +
                   "\nResponse Length: " + responseLength + " tokens" +
                   "\nRemaining Prompts: " + promptsRemaining;
        }
        else
        {
            return "Monthly prompt limit reached.";
        }
    }

    public String display()
    {
        return super.display() +
               "\nPrompts Remaining: " + promptsRemaining;
    }
}