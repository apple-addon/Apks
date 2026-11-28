.class public final Lׅ/iu1;
.super Lׅ/de0;
.source "_"


# static fields
.field public static final x:Landroid/os/Handler;


# instance fields
.field public X:Z

.field public final Х:Landroid/content/ComponentName;

.field public final х:Ljava/util/HashSet;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lׅ/iu1;->x:Landroid/os/Handler;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Lׅ/bu1;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lׅ/de0;-><init>(I)V

    .line 3
    .line 4
    .line 5
    const-string v0, "moe.shizuku.server.IShizukuServiceConnection"

    .line 6
    .line 7
    invoke-virtual {p0, p0, v0}, Landroid/os/Binder;->attachInterface(Landroid/os/IInterface;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Ljava/util/HashSet;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lׅ/iu1;->х:Ljava/util/HashSet;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-boolean v0, p0, Lׅ/iu1;->X:Z

    .line 19
    .line 20
    iget-object p1, p1, Lׅ/bu1;->А:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p1, Landroid/content/ComponentName;

    .line 23
    .line 24
    iput-object p1, p0, Lׅ/iu1;->Х:Landroid/content/ComponentName;

    .line 25
    .line 26
    return-void
.end method
