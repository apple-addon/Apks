.class public final Lׅ/bj2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:Lׅ/sn0;


# instance fields
.field public final B:Lׅ/fd;

.field public final А:Lׅ/xd2;

.field public final В:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/sn0;

    .line 2
    .line 3
    const-string v1, "AnalyticsConsent"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/sn0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/bj2;->A:Lׅ/sn0;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;J)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/xd2;

    .line 5
    .line 6
    new-instance v1, Lׅ/hm2;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    sget-object v2, Lׅ/jm2;->В:Lׅ/i7;

    .line 12
    .line 13
    sget-object v3, Lׅ/ea0;->А:Lׅ/ea0;

    .line 14
    .line 15
    invoke-direct {v0, p1, v2, v1, v3}, Lׅ/fa0;-><init>(Landroid/content/Context;Lׅ/i7;Lׅ/x5;Lׅ/ea0;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lׅ/bj2;->А:Lׅ/xd2;

    .line 19
    .line 20
    iput-wide p2, p0, Lׅ/bj2;->В:J

    .line 21
    .line 22
    new-instance p1, Lׅ/fd;

    .line 23
    .line 24
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    const/4 p3, 0x5

    .line 29
    invoke-direct {p1, p2, p3}, Lׅ/fd;-><init>(Landroid/os/Looper;I)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lׅ/bj2;->B:Lׅ/fd;

    .line 33
    .line 34
    return-void
.end method
