package frc.robot.commands;

import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.subsystems.RobotArmSubsystem;

public class Arm_Cmd extends Command{
    private final RobotArmSubsystem Arm;
    private final BooleanSupplier isToggled;
    private final boolean ArmSpeed;

    public Arm_Cmd(RobotArmSubsystem Arm, BooleanSupplier isToggled, Boolean ArmSpeed){
        this.Arm = Arm;
        this.isToggled = isToggled;
        this.ArmSpeed = ArmSpeed;
        addRequirements(Arm);

    }


  @Override
  public void togglePosition() {
    double ToggleSpeed = ArmSpeed;
    Arm.intakeMotorRun(ArmSpeed);
  }



  @Override
  public void end(boolean interrupted) {}

  @Override
  public boolean isFinished() { return false; }
}
