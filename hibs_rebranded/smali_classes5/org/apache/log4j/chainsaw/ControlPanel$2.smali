.class Lorg/apache/log4j/chainsaw/ControlPanel$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljavax/swing/event/DocumentListener;


# instance fields
.field private final synthetic this$0:Lorg/apache/log4j/chainsaw/ControlPanel;

.field private final synthetic val$aModel:Lorg/apache/log4j/chainsaw/MyTableModel;

.field private final synthetic val$threadField:Ljavax/swing/JTextField;


# direct methods
.method public constructor <init>(Lorg/apache/log4j/chainsaw/ControlPanel;Lorg/apache/log4j/chainsaw/MyTableModel;Ljavax/swing/JTextField;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/apache/log4j/chainsaw/ControlPanel$2;->this$0:Lorg/apache/log4j/chainsaw/ControlPanel;

    .line 2
    .line 3
    iput-object p2, p0, Lorg/apache/log4j/chainsaw/ControlPanel$2;->val$aModel:Lorg/apache/log4j/chainsaw/MyTableModel;

    .line 4
    .line 5
    iput-object p3, p0, Lorg/apache/log4j/chainsaw/ControlPanel$2;->val$threadField:Ljavax/swing/JTextField;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public changedUpdate(Ljavax/swing/event/DocumentEvent;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lorg/apache/log4j/chainsaw/ControlPanel$2;->val$aModel:Lorg/apache/log4j/chainsaw/MyTableModel;

    .line 2
    .line 3
    iget-object v0, p0, Lorg/apache/log4j/chainsaw/ControlPanel$2;->val$threadField:Ljavax/swing/JTextField;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljavax/swing/JTextField;->getText()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Lorg/apache/log4j/chainsaw/MyTableModel;->setThreadFilter(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public insertUpdate(Ljavax/swing/event/DocumentEvent;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lorg/apache/log4j/chainsaw/ControlPanel$2;->val$aModel:Lorg/apache/log4j/chainsaw/MyTableModel;

    .line 2
    .line 3
    iget-object v0, p0, Lorg/apache/log4j/chainsaw/ControlPanel$2;->val$threadField:Ljavax/swing/JTextField;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljavax/swing/JTextField;->getText()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Lorg/apache/log4j/chainsaw/MyTableModel;->setThreadFilter(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public removeUpdate(Ljavax/swing/event/DocumentEvent;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lorg/apache/log4j/chainsaw/ControlPanel$2;->val$aModel:Lorg/apache/log4j/chainsaw/MyTableModel;

    .line 2
    .line 3
    iget-object v0, p0, Lorg/apache/log4j/chainsaw/ControlPanel$2;->val$threadField:Ljavax/swing/JTextField;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljavax/swing/JTextField;->getText()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Lorg/apache/log4j/chainsaw/MyTableModel;->setThreadFilter(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
