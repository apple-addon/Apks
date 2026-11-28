.class Lorg/apache/log4j/chainsaw/Main$1;
.super Ljava/awt/event/WindowAdapter;
.source "SourceFile"


# instance fields
.field private final synthetic this$0:Lorg/apache/log4j/chainsaw/Main;


# direct methods
.method public constructor <init>(Lorg/apache/log4j/chainsaw/Main;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/apache/log4j/chainsaw/Main$1;->this$0:Lorg/apache/log4j/chainsaw/Main;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/awt/event/WindowAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public windowClosing(Ljava/awt/event/WindowEvent;)V
    .locals 1

    .line 1
    sget-object p1, Lorg/apache/log4j/chainsaw/ExitAction;->INSTANCE:Lorg/apache/log4j/chainsaw/ExitAction;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Lorg/apache/log4j/chainsaw/ExitAction;->actionPerformed(Ljava/awt/event/ActionEvent;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
