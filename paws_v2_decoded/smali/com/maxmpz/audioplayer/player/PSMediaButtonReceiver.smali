.class public final Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;
.super Landroid/content/BroadcastReceiver;
.source "_"


# static fields
.field public static A:I

.field public static B:Z

.field public static final K:Lׅ/fd;

.field public static X:J

.field public static x:Z

.field public static y:Ljava/lang/ref/SoftReference;

.field public static А:J

.field public static final В:Lׅ/i01;

.field public static К:Landroid/content/ComponentName;

.field public static Х:J

.field public static у:I

.field public static х:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lׅ/i01;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В:Lׅ/i01;

    .line 7
    .line 8
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lׅ/fd;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-direct {v1, v0, v2, v3}, Lׅ/fd;-><init>(Landroid/os/Looper;IZ)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->K:Lׅ/fd;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final В(Landroid/content/Context;IILandroid/os/Bundle;)V
    .locals 7

    .line 1
    const-wide/16 v3, 0x0

    .line 2
    .line 3
    const-string v6, "MediaSessionWrapper"

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    move v1, p1

    .line 7
    move v2, p2

    .line 8
    move-object v5, p3

    .line 9
    invoke-static/range {v0 .. v6}, Lׅ/i01;->X(Landroid/content/Context;IIJLandroid/os/Bundle;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lׅ/i01;->х(Landroid/content/Context;Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->isOrderedBroadcast()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->abortBroadcast()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
