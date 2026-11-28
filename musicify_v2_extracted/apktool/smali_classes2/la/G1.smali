.class public final Lla/G1;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:J

.field public static final b:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-wide v0, LV0/y;->e:J

    .line 2
    .line 3
    sput-wide v0, Lla/G1;->a:J

    .line 4
    .line 5
    const/high16 v2, 0x3f400000    # 0.75f

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, LV0/y;->b(JF)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    sput-wide v0, Lla/G1;->b:J

    .line 12
    .line 13
    return-void
.end method
