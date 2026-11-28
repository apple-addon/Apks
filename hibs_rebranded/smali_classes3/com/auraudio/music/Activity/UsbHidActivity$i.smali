.class public Lcom/auraudio/music/Activity/UsbHidActivity$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/UsbHidActivity;->W3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final synthetic b:LZ6/d;

.field public final synthetic c:Lcom/auraudio/music/Activity/UsbHidActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/UsbHidActivity;Ljava/util/concurrent/atomic/AtomicBoolean;LZ6/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$i;->c:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/UsbHidActivity$i;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Activity/UsbHidActivity$i;->b:LZ6/d;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$i;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$i;->c:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/auraudio/music/Activity/UsbHidActivity;->L3(Lcom/auraudio/music/Activity/UsbHidActivity;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v2, "getDeviceVersion(V2) failed, fallback to V1: "

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {v0, p1}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$i;->c:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 39
    .line 40
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->H3(Lcom/auraudio/music/Activity/UsbHidActivity;)LZ6/n;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$i;->b:LZ6/d;

    .line 45
    .line 46
    invoke-virtual {p1, v0}, LZ6/n;->H0(LZ6/d;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public onFailed(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/UsbHidActivity$i;->a(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onSuccess([B)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$i;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$i;->c:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/auraudio/music/Activity/UsbHidActivity;->H3(Lcom/auraudio/music/Activity/UsbHidActivity;)LZ6/n;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, LZ6/n;->w0()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    const-string p1, "empty version"

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/UsbHidActivity$i;->a(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$i;->b:LZ6/d;

    .line 33
    .line 34
    invoke-interface {v0, p1}, LZ6/d;->onSuccess([B)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
