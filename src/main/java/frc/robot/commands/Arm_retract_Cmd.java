// package frc.robot.commands;

// import java.util.function.BooleanSupplier;
// import java.util.function.DoubleSupplier;
// import edu.wpi.first.wpilibj2.command.Command;
// import frc.robot.Constants;
// import frc.robot.subsystems.RobotArmSubsystem;

// public class Arm_retract_Cmd extends Command{
//     private final RobotArmSubsystem Arm;
//     private final double ArmSpeed;

//     public Arm_retract_Cmd(RobotArmSubsystem Arm, double ArmSpeed){
//         this.ArmSpeed = ArmSpeed;
//         this.Arm = Arm;
//         addRequirements(Arm);
//     }

//     @Override
//     public void initialize() {}

//     @Override
//     public void execute() {
//         Arm.ArmIn(ArmSpeed);
//     }


    
// }