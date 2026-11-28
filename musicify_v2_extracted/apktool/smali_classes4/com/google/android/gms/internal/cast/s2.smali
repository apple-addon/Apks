.class public final Lcom/google/android/gms/internal/cast/s2;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lcom/google/android/gms/internal/cast/s2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/cast/s2;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/cast/s2;->a:Lcom/google/android/gms/internal/cast/s2;

    .line 7
    .line 8
    return-void
.end method

.method public static a()Lke/c;
    .locals 4

    .line 1
    new-instance v0, Lke/e;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, -0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-direct {v0, v2, v2, v3, v1}, Lke/e;-><init>(IIIZ)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lke/c;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 10
    .line 11
    new-instance v1, Lke/c;

    .line 12
    .line 13
    invoke-direct {v1, v0, v3}, Lke/c;-><init>(Lke/e;Z)V

    .line 14
    .line 15
    .line 16
    iput-boolean v3, v1, Lke/c;->c:Z

    .line 17
    .line 18
    return-object v1
.end method
