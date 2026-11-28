.class public final Lcom/apple/android/music/profiles/f0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F

.field public static final d:F

.field public static final e:F

.field public static final f:F

.field public static final g:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lcom/apple/android/music/profiles/f0;->a:F

    .line 5
    .line 6
    const/16 v1, 0x8

    .line 7
    .line 8
    int-to-float v1, v1

    .line 9
    sput v1, Lcom/apple/android/music/profiles/f0;->b:F

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/profiles/f0;->c:F

    .line 12
    .line 13
    const/16 v0, 0x5a

    .line 14
    .line 15
    int-to-float v0, v0

    .line 16
    sput v0, Lcom/apple/android/music/profiles/f0;->d:F

    .line 17
    .line 18
    const/16 v0, 0xf

    .line 19
    .line 20
    int-to-float v0, v0

    .line 21
    sput v0, Lcom/apple/android/music/profiles/f0;->e:F

    .line 22
    .line 23
    const/16 v0, 0x78

    .line 24
    .line 25
    int-to-float v0, v0

    .line 26
    sput v0, Lcom/apple/android/music/profiles/f0;->f:F

    .line 27
    .line 28
    sget-wide v0, LV0/y;->b:J

    .line 29
    .line 30
    const/high16 v2, 0x3e800000    # 0.25f

    .line 31
    .line 32
    invoke-static {v0, v1, v2}, LV0/y;->b(JF)J

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    sput-wide v0, Lcom/apple/android/music/profiles/f0;->g:J

    .line 37
    .line 38
    return-void
.end method
