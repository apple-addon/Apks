.class final Lantlr/debug/misc/ASTFrame$1;
.super Ljava/awt/event/WindowAdapter;
.source "SourceFile"


# instance fields
.field final synthetic this$0:Lantlr/debug/misc/ASTFrame;


# direct methods
.method public constructor <init>(Lantlr/debug/misc/ASTFrame;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/awt/event/WindowAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lantlr/debug/misc/ASTFrame$1;->this$0:Lantlr/debug/misc/ASTFrame;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public windowClosing(Ljava/awt/event/WindowEvent;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/awt/event/WindowEvent;->getSource()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/awt/Frame;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p1, v0}, Ljava/awt/Frame;->setVisible(Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/awt/Frame;->dispose()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
