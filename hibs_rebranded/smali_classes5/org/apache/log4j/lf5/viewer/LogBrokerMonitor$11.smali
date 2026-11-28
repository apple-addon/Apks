.class Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$11;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/awt/event/ActionListener;


# instance fields
.field private final synthetic this$0:Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;

.field private final synthetic val$logLevel:Lorg/apache/log4j/lf5/LogLevel;

.field private final synthetic val$result:Ljavax/swing/JMenuItem;


# direct methods
.method public constructor <init>(Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;Ljavax/swing/JMenuItem;Lorg/apache/log4j/lf5/LogLevel;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$11;->this$0:Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;

    .line 2
    .line 3
    iput-object p2, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$11;->val$result:Ljavax/swing/JMenuItem;

    .line 4
    .line 5
    iput-object p3, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$11;->val$logLevel:Lorg/apache/log4j/lf5/LogLevel;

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
    .locals 2

    .line 1
    iget-object p1, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$11;->this$0:Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;

    .line 2
    .line 3
    iget-object v0, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$11;->val$result:Ljavax/swing/JMenuItem;

    .line 4
    .line 5
    iget-object v1, p0, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor$11;->val$logLevel:Lorg/apache/log4j/lf5/LogLevel;

    .line 6
    .line 7
    invoke-virtual {p1, v0, v1}, Lorg/apache/log4j/lf5/viewer/LogBrokerMonitor;->showLogLevelColorChangeDialog(Ljavax/swing/JMenuItem;Lorg/apache/log4j/lf5/LogLevel;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
