public class ProPlan extends AIModel
{
    private int availableSlots;

    public ProPlan(String modelName, double price, int parameterCount,
                   String contextWindow, int availableSlots)
    {
        super(modelName, price, parameterCount, contextWindow);
        this.availableSlots = availableSlots;
    }

    public int getAvailableSlots()
    {
        return availableSlots;
    }

    public String addTeamMember(String memberName)
    {
        if(availableSlots > 0)
        {
    
            return memberName + " added successfully.\nRemaining Slots: " + availableSlots;
        }
        else
        {
            return "No available team slots.";
        }
    }

    public String removeTeamMember(String memberName)
    {
    
        return memberName + " removed successfully.\nRemaining Slots: " + availableSlots;
    }

    public String display()
    {
        return super.display() +
               "\nAvailable Team Slots: " + availableSlots;
    }
}