.class public Lcom/auraudio/music/Activity/UsbHidActivity$k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/UsbHidActivity;->Y3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/UsbHidActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$k;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$k;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->S3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x0

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$k;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->S3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$l;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-interface {p1, v0}, Lcom/auraudio/music/Activity/UsbHidActivity$l;->b(Z)V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$k;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->K3(Lcom/auraudio/music/Activity/UsbHidActivity;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onSuccess([B)V
    .locals 6

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    const/4 v1, 0x4

    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    const/4 v1, 0x0

    .line 10
    :try_start_0
    aget-byte v2, p1, v1

    .line 11
    .line 12
    aget-byte v3, p1, v0

    .line 13
    .line 14
    const/4 v4, 0x2

    .line 15
    aget-byte v4, p1, v4

    .line 16
    .line 17
    const/4 v5, 0x3

    .line 18
    aget-byte p1, p1, v5

    .line 19
    .line 20
    iget-object v5, p0, Lcom/auraudio/music/Activity/UsbHidActivity$k;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 21
    .line 22
    invoke-static {v5}, Lcom/auraudio/music/Activity/UsbHidActivity;->N3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    iput v2, v5, Lcom/auraudio/music/Activity/UsbHidActivity$m;->c:I

    .line 27
    .line 28
    iget-object v2, p0, Lcom/auraudio/music/Activity/UsbHidActivity$k;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 29
    .line 30
    invoke-static {v2}, Lcom/auraudio/music/Activity/UsbHidActivity;->N3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iput v3, v2, Lcom/auraudio/music/Activity/UsbHidActivity$m;->d:I

    .line 35
    .line 36
    iget-object v2, p0, Lcom/auraudio/music/Activity/UsbHidActivity$k;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 37
    .line 38
    invoke-static {v2}, Lcom/auraudio/music/Activity/UsbHidActivity;->N3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    iput v4, v2, Lcom/auraudio/music/Activity/UsbHidActivity$m;->e:I

    .line 43
    .line 44
    iget-object v2, p0, Lcom/auraudio/music/Activity/UsbHidActivity$k;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 45
    .line 46
    invoke-static {v2}, Lcom/auraudio/music/Activity/UsbHidActivity;->N3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    iput p1, v2, Lcom/auraudio/music/Activity/UsbHidActivity$m;->f:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$k;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 58
    .line 59
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->S3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$l;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    if-eqz p1, :cond_1

    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$k;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 66
    .line 67
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->S3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$l;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-interface {p1, v0}, Lcom/auraudio/music/Activity/UsbHidActivity$l;->b(Z)V

    .line 72
    .line 73
    .line 74
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$k;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 75
    .line 76
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->K3(Lcom/auraudio/music/Activity/UsbHidActivity;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_2
    :goto_1
    const-string p1, "power config response too short"

    .line 85
    .line 86
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/UsbHidActivity$k;->onFailed(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method
