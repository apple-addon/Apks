.class public final Lcom/google/android/gms/internal/cast/J0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lke/a;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lke/a$g;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/google/android/gms/internal/cast/G0;

    .line 7
    .line 8
    invoke-direct {v1}, Lke/a$a;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, Lke/a;

    .line 12
    .line 13
    const-string v3, "UsageReporting.API"

    .line 14
    .line 15
    invoke-direct {v2, v3, v1, v0}, Lke/a;-><init>(Ljava/lang/String;Lke/a$a;Lke/a$g;)V

    .line 16
    .line 17
    .line 18
    sput-object v2, Lcom/google/android/gms/internal/cast/J0;->a:Lke/a;

    .line 19
    .line 20
    return-void
.end method
