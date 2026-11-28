.class public final Lׅ/zh2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final X:Lׅ/zm0;


# instance fields
.field public final A:Lׅ/wh2;

.field public final B:Ljava/util/Set;

.field public final А:Lׅ/fd;

.field public final В:Lcom/google/android/gms/cast/framework/CastOptions;

.field public Х:Lׅ/ao1;

.field public х:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/zm0;

    .line 2
    .line 3
    const-string v1, "SessionTransController"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/zm0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/zh2;->X:Lׅ/zm0;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/cast/framework/CastOptions;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashSet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Lj$/util/DesugarCollections;->synchronizedSet(Ljava/util/Set;)Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lׅ/zh2;->B:Ljava/util/Set;

    .line 14
    .line 15
    iput-object p1, p0, Lׅ/zh2;->В:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 16
    .line 17
    new-instance p1, Lׅ/fd;

    .line 18
    .line 19
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v1, 0x5

    .line 24
    invoke-direct {p1, v0, v1}, Lׅ/fd;-><init>(Landroid/os/Looper;I)V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lׅ/zh2;->А:Lׅ/fd;

    .line 28
    .line 29
    new-instance p1, Lׅ/wh2;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-direct {p1, p0, v0}, Lׅ/wh2;-><init>(Lׅ/zh2;I)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lׅ/zh2;->A:Lׅ/wh2;

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final В()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/zh2;->А:Lׅ/fd;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/zh2;->A:Lׅ/wh2;

    .line 7
    .line 8
    invoke-static {v1}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
