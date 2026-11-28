.class public Lcom/auraudio/music/buttom/playview/CircleProgress$a$b;
.super Ljava/util/TimerTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/buttom/playview/CircleProgress$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/buttom/playview/CircleProgress$a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/buttom/playview/CircleProgress$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a$b;->a:Lcom/auraudio/music/buttom/playview/CircleProgress$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a$b;->a:Lcom/auraudio/music/buttom/playview/CircleProgress$a;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->a:Landroid/os/Handler;

    .line 4
    .line 5
    const/16 v1, 0x10

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
