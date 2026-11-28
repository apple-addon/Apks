.class public LM6/p0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/p0;->S1(Ljava/lang/String;[B)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/p0;


# direct methods
.method public constructor <init>(LM6/p0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/p0$a;->a:LM6/p0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSendFileDatasAction(III)V
    .locals 2

    .line 1
    if-ne p3, p2, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LM6/p0$a;->a:LM6/p0;

    .line 4
    .line 5
    iget-object p1, p1, LM6/p0;->r:Landroid/os/Handler;

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    const-wide/16 v0, 0x1f4

    .line 9
    .line 10
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public onSendFileDatasCallback(I)V
    .locals 1

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LM6/p0$a;->a:LM6/p0;

    .line 4
    .line 5
    iget-object p1, p1, LM6/p0;->r:Landroid/os/Handler;

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onSendFileInitAction(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/p0$a;->a:LM6/p0;

    .line 2
    .line 3
    iget-object p1, p1, LM6/p0;->r:Landroid/os/Handler;

    .line 4
    .line 5
    const/4 p2, 0x2

    .line 6
    invoke-virtual {p1, p2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onSendFileInitCallback(I)V
    .locals 1

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LM6/p0$a;->a:LM6/p0;

    .line 4
    .line 5
    iget-object p1, p1, LM6/p0;->r:Landroid/os/Handler;

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method
