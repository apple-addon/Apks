.class public final Lcom/google/android/gms/internal/cast/i0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final d:Lge/b;


# instance fields
.field public final a:Lcom/google/android/gms/internal/cast/C0;

.field public final b:J

.field public final c:Lcom/google/android/gms/internal/cast/s0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lge/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "AnalyticsConsent"

    .line 5
    .line 6
    invoke-direct {v0, v2, v1}, Lge/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/google/android/gms/internal/cast/i0;->d:Lge/b;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;J)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/google/android/gms/internal/cast/J0;->a:Lke/a;

    .line 5
    .line 6
    new-instance v1, Lcom/google/android/gms/internal/cast/C0;

    .line 7
    .line 8
    new-instance v5, Lcom/google/android/gms/internal/cast/H0;

    .line 9
    .line 10
    invoke-direct {v5}, Lcom/google/android/gms/internal/cast/H0;-><init>()V

    .line 11
    .line 12
    .line 13
    sget-object v4, Lcom/google/android/gms/internal/cast/J0;->a:Lke/a;

    .line 14
    .line 15
    sget-object v6, Lke/f$a;->c:Lke/f$a;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    move-object v2, p1

    .line 19
    invoke-direct/range {v1 .. v6}, Lke/f;-><init>(Landroid/content/Context;Landroid/app/Activity;Lke/a;Lke/a$d;Lke/f$a;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/google/android/gms/internal/cast/i0;->a:Lcom/google/android/gms/internal/cast/C0;

    .line 23
    .line 24
    iput-wide p2, p0, Lcom/google/android/gms/internal/cast/i0;->b:J

    .line 25
    .line 26
    new-instance p1, Lcom/google/android/gms/internal/cast/s0;

    .line 27
    .line 28
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-direct {p1, p2}, Lcom/google/android/gms/internal/cast/s0;-><init>(Landroid/os/Looper;)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/i0;->c:Lcom/google/android/gms/internal/cast/s0;

    .line 36
    .line 37
    return-void
.end method
