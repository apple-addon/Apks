.class public Lcom/auraudio/music/Activity/DspManagerActivity$f;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/DspManagerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "f"
.end annotation


# instance fields
.field public a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/auraudio/music/Activity/DspManagerActivity;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/ref/WeakReference;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Lcom/auraudio/music/Activity/DspManagerActivity;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$f;->a:Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity$f;->a:Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget p1, p1, Landroid/os/Message;->what:I

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/util/DspUtil;->OnDspRemove(I)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$f;->a:Ljava/lang/ref/WeakReference;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/auraudio/music/Activity/DspManagerActivity;->H3(Lcom/auraudio/music/Activity/DspManagerActivity;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$f;->a:Ljava/lang/ref/WeakReference;

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 42
    .line 43
    invoke-static {p1}, Lcom/auraudio/music/Activity/DspManagerActivity;->C3(Lcom/auraudio/music/Activity/DspManagerActivity;)Lcom/auraudio/music/ui/adapters/DspsAdapter;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity$f;->a:Ljava/lang/ref/WeakReference;

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 54
    .line 55
    invoke-static {v0}, Lcom/auraudio/music/Activity/DspManagerActivity;->B3(Lcom/auraudio/music/Activity/DspManagerActivity;)Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters/DspsAdapter;->setData(Ljava/util/List;)V

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$f;->a:Ljava/lang/ref/WeakReference;

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 69
    .line 70
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity$f;->a:Ljava/lang/ref/WeakReference;

    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 81
    .line 82
    invoke-static {v0}, Lcom/auraudio/music/Activity/DspManagerActivity;->x3(Lcom/auraudio/music/Activity/DspManagerActivity;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/DspManagerUtils;->saveCurrentDspData(Landroid/content/Context;Z)V

    .line 87
    .line 88
    .line 89
    :cond_1
    :goto_0
    return-void
.end method
