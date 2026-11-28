.class public final Lcom/apple/android/music/player2/H;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player2/H$a;
    }
.end annotation


# static fields
.field public static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x22

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lcom/apple/android/music/player2/H;->a:F

    .line 5
    .line 6
    return-void
.end method

.method public static a(FFJJLz0/n;I)Lcom/apple/android/music/player2/H$a;
    .locals 10

    .line 1
    move-object/from16 v0, p6

    .line 2
    .line 3
    const v1, -0x24e3b00a

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, Lz0/n;->P(I)V

    .line 7
    .line 8
    .line 9
    and-int/lit8 v1, p7, 0x2

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    sget p1, Lcom/apple/android/music/player2/H;->a:F

    .line 14
    .line 15
    :cond_0
    move v2, p1

    .line 16
    and-int/lit8 p1, p7, 0x8

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    const p1, 0x77243861

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, p1}, Lz0/n;->P(I)V

    .line 24
    .line 25
    .line 26
    sget-object p1, LRb/n;->d:Lz0/E1;

    .line 27
    .line 28
    invoke-interface {v0, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lbc/a;

    .line 33
    .line 34
    iget-wide v3, p1, Lbc/a;->C:J

    .line 35
    .line 36
    invoke-interface {v0}, Lz0/n;->J()V

    .line 37
    .line 38
    .line 39
    move-wide v6, v3

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    move-wide v6, p4

    .line 42
    :goto_0
    const p1, -0x268385df

    .line 43
    .line 44
    .line 45
    invoke-interface {v0, p1}, Lz0/n;->P(I)V

    .line 46
    .line 47
    .line 48
    sget-object p1, LRb/n;->d:Lz0/E1;

    .line 49
    .line 50
    invoke-interface {v0, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Lbc/a;

    .line 55
    .line 56
    iget-wide v3, v1, Lbc/a;->d:J

    .line 57
    .line 58
    const/high16 v1, 0x3f000000    # 0.5f

    .line 59
    .line 60
    invoke-static {v3, v4, v1}, LV0/y;->b(JF)J

    .line 61
    .line 62
    .line 63
    move-result-wide v3

    .line 64
    invoke-interface {v0}, Lz0/n;->J()V

    .line 65
    .line 66
    .line 67
    const v1, -0x5c33325f

    .line 68
    .line 69
    .line 70
    invoke-interface {v0, v1}, Lz0/n;->P(I)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v0, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Lbc/a;

    .line 78
    .line 79
    iget-wide v8, p1, Lbc/a;->d:J

    .line 80
    .line 81
    const/high16 p1, 0x3e800000    # 0.25f

    .line 82
    .line 83
    invoke-static {v8, v9, p1}, LV0/y;->b(JF)J

    .line 84
    .line 85
    .line 86
    move-result-wide v8

    .line 87
    invoke-interface {v0}, Lz0/n;->J()V

    .line 88
    .line 89
    .line 90
    new-instance v1, Lcom/apple/android/music/player2/H$a;

    .line 91
    .line 92
    new-instance p1, LV0/y;

    .line 93
    .line 94
    invoke-direct {p1, v3, v4}, LV0/y;-><init>(J)V

    .line 95
    .line 96
    .line 97
    new-instance v3, LV0/y;

    .line 98
    .line 99
    invoke-direct {v3, v8, v9}, LV0/y;-><init>(J)V

    .line 100
    .line 101
    .line 102
    move-object v8, p1

    .line 103
    move-wide v4, p2

    .line 104
    move-object v9, v3

    .line 105
    move v3, p0

    .line 106
    invoke-direct/range {v1 .. v9}, Lcom/apple/android/music/player2/H$a;-><init>(FFJJLV0/y;LV0/y;)V

    .line 107
    .line 108
    .line 109
    invoke-interface {v0}, Lz0/n;->J()V

    .line 110
    .line 111
    .line 112
    return-object v1
.end method
