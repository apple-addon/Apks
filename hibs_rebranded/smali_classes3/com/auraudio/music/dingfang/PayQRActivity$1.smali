.class Lcom/auraudio/music/dingfang/PayQRActivity$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/PayQRActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/PayQRActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/PayQRActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$1;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 3

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/16 v0, 0x3e9

    .line 4
    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    const/16 v0, 0x3ea

    .line 8
    .line 9
    if-eq p1, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$1;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$100(Lcom/auraudio/music/dingfang/PayQRActivity;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$1;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 19
    .line 20
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$000(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/os/Handler;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$1;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$000(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/os/Handler;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v0, Lcom/auraudio/music/dingfang/PayQRActivity$1$1;

    .line 33
    .line 34
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/PayQRActivity$1$1;-><init>(Lcom/auraudio/music/dingfang/PayQRActivity$1;)V

    .line 35
    .line 36
    .line 37
    const-wide/16 v1, 0x3e8

    .line 38
    .line 39
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 40
    .line 41
    .line 42
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 43
    return p1
.end method
