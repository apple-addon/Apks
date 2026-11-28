.class Lorg/apache/log4j/chainsaw/ControlPanel$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/awt/event/ActionListener;


# instance fields
.field private final synthetic this$0:Lorg/apache/log4j/chainsaw/ControlPanel;

.field private final synthetic val$aModel:Lorg/apache/log4j/chainsaw/MyTableModel;

.field private final synthetic val$priorities:Ljavax/swing/JComboBox;


# direct methods
.method public constructor <init>(Lorg/apache/log4j/chainsaw/ControlPanel;Lorg/apache/log4j/chainsaw/MyTableModel;Ljavax/swing/JComboBox;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/apache/log4j/chainsaw/ControlPanel$1;->this$0:Lorg/apache/log4j/chainsaw/ControlPanel;

    .line 2
    .line 3
    iput-object p2, p0, Lorg/apache/log4j/chainsaw/ControlPanel$1;->val$aModel:Lorg/apache/log4j/chainsaw/MyTableModel;

    .line 4
    .line 5
    iput-object p3, p0, Lorg/apache/log4j/chainsaw/ControlPanel$1;->val$priorities:Ljavax/swing/JComboBox;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public actionPerformed(Ljava/awt/event/ActionEvent;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lorg/apache/log4j/chainsaw/ControlPanel$1;->val$aModel:Lorg/apache/log4j/chainsaw/MyTableModel;

    .line 2
    .line 3
    iget-object v0, p0, Lorg/apache/log4j/chainsaw/ControlPanel$1;->val$priorities:Ljavax/swing/JComboBox;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljavax/swing/JComboBox;->getSelectedItem()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lorg/apache/log4j/Priority;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lorg/apache/log4j/chainsaw/MyTableModel;->setPriorityFilter(Lorg/apache/log4j/Priority;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
