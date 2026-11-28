.class Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$19;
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
    iput-object p1, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$19;->this$0:Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;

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
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$19;->this$0:Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;->requestOpenMRU(Ljava/awt/event/ActionEvent;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
