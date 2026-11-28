.class Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final synthetic this$0:Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;

.field private final synthetic val$lr:Lorg/apache/log4j/lf5/LogRecord;


# direct methods
.method public constructor <init>(Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;Lorg/apache/log4j/lf5/LogRecord;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$2;->this$0:Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;

    .line 2
    .line 3
    iput-object p2, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$2;->val$lr:Lorg/apache/log4j/lf5/LogRecord;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$2;->this$0:Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;

    .line 2
    .line 3
    iget-object v0, v0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;->_categoryExplorerTree:Lorg/apache/log4j/lf5/viewer/categoryexplorer/CategoryExplorerTree;

    .line 4
    .line 5
    invoke-virtual {v0}, Lorg/apache/log4j/lf5/viewer/categoryexplorer/CategoryExplorerTree;->getExplorerModel()Lorg/apache/log4j/lf5/viewer/categoryexplorer/CategoryExplorerModel;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$2;->val$lr:Lorg/apache/log4j/lf5/LogRecord;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/lf5/viewer/categoryexplorer/CategoryExplorerModel;->addLogRecord(Lorg/apache/log4j/lf5/LogRecord;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$2;->this$0:Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;

    .line 15
    .line 16
    iget-object v0, v0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;->_table:Lorg/apache/log4j/lf5/viewer/LogTable;

    .line 17
    .line 18
    invoke-virtual {v0}, Lorg/apache/log4j/lf5/viewer/LogTable;->getFilteredLogTableModel()Lorg/apache/log4j/lf5/viewer/FilteredLogTableModel;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$2;->val$lr:Lorg/apache/log4j/lf5/LogRecord;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lorg/apache/log4j/lf5/viewer/FilteredLogTableModel;->addLogRecord(Lorg/apache/log4j/lf5/LogRecord;)Z

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$2;->this$0:Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;

    .line 28
    .line 29
    invoke-virtual {v0}, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;->updateStatusLabel()V

    .line 30
    .line 31
    .line 32
    return-void
.end method
