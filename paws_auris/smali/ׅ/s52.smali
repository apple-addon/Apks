.class public final Lׅ/s52;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/dd;


# instance fields
.field public final A:Ljava/lang/Object;

.field public B:Z

.field public final K:Ljava/lang/Object;

.field public final X:Ljava/lang/Object;

.field public x:Ljava/lang/Object;

.field public y:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Handler;Lׅ/h21;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lׅ/s52;->A:Ljava/lang/Object;

    .line 4
    iput-object p2, p0, Lׅ/s52;->X:Ljava/lang/Object;

    .line 5
    iput-object p3, p0, Lׅ/s52;->x:Ljava/lang/Object;

    .line 6
    const-string p2, "usb"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type android.hardware.usb.UsbManager"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Landroid/hardware/usb/UsbManager;

    iput-object p1, p0, Lׅ/s52;->y:Ljava/lang/Object;

    .line 7
    new-instance p1, Lׅ/r52;

    const/4 p2, 0x0

    invoke-direct {p1, p2, p0}, Lׅ/r52;-><init>(ILjava/lang/Object;)V

    iput-object p1, p0, Lׅ/s52;->K:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/ka0;Lׅ/y5;Lׅ/b6;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/s52;->K:Ljava/lang/Object;

    const/4 p1, 0x0

    iput-object p1, p0, Lׅ/s52;->x:Ljava/lang/Object;

    iput-object p1, p0, Lׅ/s52;->y:Ljava/lang/Object;

    const/4 p1, 0x0

    iput-boolean p1, p0, Lׅ/s52;->B:Z

    iput-object p2, p0, Lׅ/s52;->A:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/s52;->X:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public B(Lcom/google/android/gms/common/ConnectionResult;)V
    .locals 3

    .line 1
    new-instance v0, Lׅ/kk2;

    .line 2
    .line 3
    const/16 v1, 0x12

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, p0, p1, v1, v2}, Lׅ/kk2;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lׅ/s52;->K:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p1, Lׅ/ka0;

    .line 12
    .line 13
    iget-object p1, p1, Lׅ/ka0;->Н:Lׅ/fd;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public В(Lcom/google/android/gms/common/ConnectionResult;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/s52;->K:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ka0;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/ka0;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/s52;->X:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lׅ/b6;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lׅ/bd2;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lׅ/bd2;->К(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
