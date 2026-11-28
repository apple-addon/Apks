.class public final Lcom/google/android/gms/internal/cast/X;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final c:Lge/b;


# instance fields
.field public final a:Lcom/google/android/gms/internal/cast/d0;

.field public final b:Lcom/google/android/gms/internal/cast/s0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lge/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "MediaRouterOPTListener"

    .line 5
    .line 6
    invoke-direct {v0, v2, v1}, Lge/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/google/android/gms/internal/cast/X;->c:Lge/b;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/cast/d0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/X;->a:Lcom/google/android/gms/internal/cast/d0;

    .line 8
    .line 9
    new-instance p1, Lcom/google/android/gms/internal/cast/s0;

    .line 10
    .line 11
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-direct {p1, v0}, Lcom/google/android/gms/internal/cast/s0;-><init>(Landroid/os/Looper;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/X;->b:Lcom/google/android/gms/internal/cast/s0;

    .line 19
    .line 20
    return-void
.end method
