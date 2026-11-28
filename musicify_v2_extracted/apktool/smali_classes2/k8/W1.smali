.class public final Lk8/W1;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:J

.field public static final d:J

.field public static final e:F

.field public static final f:F

.field public static final g:F

.field public static final h:F

.field public static final i:F

.field public static final j:F

.field public static final k:F


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/16 v0, 0x78

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lk8/W1;->a:F

    .line 5
    .line 6
    const-wide/high16 v0, 0x3fe8000000000000L    # 0.75

    .line 7
    .line 8
    double-to-float v0, v0

    .line 9
    sput v0, Lk8/W1;->b:F

    .line 10
    .line 11
    sget-wide v0, LV0/y;->e:J

    .line 12
    .line 13
    const v2, 0x3da3d70a    # 0.08f

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1, v2}, LV0/y;->b(JF)J

    .line 17
    .line 18
    .line 19
    move-result-wide v2

    .line 20
    sput-wide v2, Lk8/W1;->c:J

    .line 21
    .line 22
    const v2, 0x3d23d70a    # 0.04f

    .line 23
    .line 24
    .line 25
    invoke-static {v0, v1, v2}, LV0/y;->b(JF)J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    sput-wide v0, Lk8/W1;->d:J

    .line 30
    .line 31
    const/16 v0, 0xc

    .line 32
    .line 33
    int-to-float v0, v0

    .line 34
    sput v0, Lk8/W1;->e:F

    .line 35
    .line 36
    sput v0, Lk8/W1;->f:F

    .line 37
    .line 38
    const/16 v0, 0x58

    .line 39
    .line 40
    int-to-float v0, v0

    .line 41
    sput v0, Lk8/W1;->g:F

    .line 42
    .line 43
    const/16 v0, 0x8

    .line 44
    .line 45
    int-to-float v0, v0

    .line 46
    sput v0, Lk8/W1;->h:F

    .line 47
    .line 48
    const/16 v1, 0x14

    .line 49
    .line 50
    int-to-float v1, v1

    .line 51
    sput v1, Lk8/W1;->i:F

    .line 52
    .line 53
    sput v1, Lk8/W1;->j:F

    .line 54
    .line 55
    sput v0, Lk8/W1;->k:F

    .line 56
    .line 57
    return-void
.end method
