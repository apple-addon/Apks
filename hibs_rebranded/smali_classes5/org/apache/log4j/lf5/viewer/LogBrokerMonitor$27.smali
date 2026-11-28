.class Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$27;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/awt/event/ActionListener;


# instance fields
.field private final synthetic this$0:Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;


# direct methods
.method public constructor <init>(Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$27;->this$0:Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public actionPerformed(Ljava/awt/event/ActionEvent;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$27;->this$0:Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;

    .line 2
    .line 3
    iget-object p1, p1, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;->_logMonitorFrame:Ljavax/swing/JFrame;

    .line 4
    .line 5
    const-string v0, "Sort Log Records by NDC"

    .line 6
    .line 7
    const/4 v1, 0x3

    .line 8
    const-string v2, "Sort by this NDC: "

    .line 9
    .line 10
    invoke-static {p1, v2, v0, v1}, Ljavax/swing/JOptionPane;->showInputDialog(Ljava/awt/Component;Ljava/lang/Object;Ljava/lang/String;I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object v0, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$27;->this$0:Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;->setNDCTextFilter(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$27;->this$0:Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;

    .line 20
    .line 21
    invoke-virtual {p1}, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;->sortByNDC()V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$27;->this$0:Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;

    .line 25
    .line 26
    iget-object p1, p1, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;->_table:Lorg/apache/log4j/lf5/viewer/LogTable;

    .line 27
    .line 28
    invoke-virtual {p1}, Lorg/apache/log4j/lf5/viewer/LogTable;->getFilteredLogTableModel()Lorg/apache/log4j/lf5/viewer/FilteredLogTableModel;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Lorg/apache/log4j/lf5/viewer/FilteredLogTableModel;->refresh()V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$27;->this$0:Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;

    .line 36
    .line 37
    invoke-virtual {p1}, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;->updateStatusLabel()V

    .line 38
    .line 39
    .line 40
    return-void
.end method
