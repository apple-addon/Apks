.class public final Lla/b;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/Float;",
            "LV0/y;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final b:F


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    sget-wide v1, LV0/y;->h:J

    .line 7
    .line 8
    new-instance v3, LV0/y;

    .line 9
    .line 10
    invoke-direct {v3, v1, v2}, LV0/y;-><init>(J)V

    .line 11
    .line 12
    .line 13
    new-instance v4, Lkotlin/Pair;

    .line 14
    .line 15
    invoke-direct {v4, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    const v0, 0x3ecccccd    # 0.4f

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    new-instance v5, LV0/y;

    .line 26
    .line 27
    invoke-direct {v5, v1, v2}, LV0/y;-><init>(J)V

    .line 28
    .line 29
    .line 30
    new-instance v1, Lkotlin/Pair;

    .line 31
    .line 32
    invoke-direct {v1, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    const/high16 v2, 0x3f000000    # 0.5f

    .line 36
    .line 37
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    sget-wide v5, LV0/y;->e:J

    .line 42
    .line 43
    const/high16 v3, 0x3d800000    # 0.0625f

    .line 44
    .line 45
    invoke-static {v5, v6, v3}, LV0/y;->b(JF)J

    .line 46
    .line 47
    .line 48
    move-result-wide v7

    .line 49
    new-instance v3, LV0/y;

    .line 50
    .line 51
    invoke-direct {v3, v7, v8}, LV0/y;-><init>(J)V

    .line 52
    .line 53
    .line 54
    new-instance v7, Lkotlin/Pair;

    .line 55
    .line 56
    invoke-direct {v7, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    const/high16 v2, 0x3f400000    # 0.75f

    .line 60
    .line 61
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-static {v5, v6, v0}, LV0/y;->b(JF)J

    .line 66
    .line 67
    .line 68
    move-result-wide v8

    .line 69
    new-instance v0, LV0/y;

    .line 70
    .line 71
    invoke-direct {v0, v8, v9}, LV0/y;-><init>(J)V

    .line 72
    .line 73
    .line 74
    new-instance v3, Lkotlin/Pair;

    .line 75
    .line 76
    invoke-direct {v3, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    const/high16 v0, 0x3f800000    # 1.0f

    .line 80
    .line 81
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    const/high16 v2, 0x3f200000    # 0.625f

    .line 86
    .line 87
    invoke-static {v5, v6, v2}, LV0/y;->b(JF)J

    .line 88
    .line 89
    .line 90
    move-result-wide v5

    .line 91
    new-instance v2, LV0/y;

    .line 92
    .line 93
    invoke-direct {v2, v5, v6}, LV0/y;-><init>(J)V

    .line 94
    .line 95
    .line 96
    new-instance v5, Lkotlin/Pair;

    .line 97
    .line 98
    invoke-direct {v5, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    filled-new-array {v4, v1, v7, v3, v5}, [Lkotlin/Pair;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    sput-object v0, Lla/b;->a:Ljava/util/List;

    .line 110
    .line 111
    const v0, 0x4353ffff    # 211.99998f

    .line 112
    .line 113
    .line 114
    sput v0, Lla/b;->b:F

    .line 115
    .line 116
    return-void
.end method
