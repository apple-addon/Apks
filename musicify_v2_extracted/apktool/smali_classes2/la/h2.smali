.class public final Lla/h2;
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
    move-result-object v1

    .line 6
    sget-wide v2, LV0/y;->e:J

    .line 7
    .line 8
    invoke-static {v2, v3, v0}, LV0/y;->b(JF)J

    .line 9
    .line 10
    .line 11
    move-result-wide v4

    .line 12
    new-instance v6, LV0/y;

    .line 13
    .line 14
    invoke-direct {v6, v4, v5}, LV0/y;-><init>(J)V

    .line 15
    .line 16
    .line 17
    new-instance v4, Lkotlin/Pair;

    .line 18
    .line 19
    invoke-direct {v4, v1, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    const v1, 0x3ecccccd    # 0.4f

    .line 23
    .line 24
    .line 25
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-static {v2, v3, v0}, LV0/y;->b(JF)J

    .line 30
    .line 31
    .line 32
    move-result-wide v6

    .line 33
    new-instance v0, LV0/y;

    .line 34
    .line 35
    invoke-direct {v0, v6, v7}, LV0/y;-><init>(J)V

    .line 36
    .line 37
    .line 38
    new-instance v6, Lkotlin/Pair;

    .line 39
    .line 40
    invoke-direct {v6, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    const/high16 v0, 0x3f000000    # 0.5f

    .line 44
    .line 45
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const/high16 v5, 0x3d800000    # 0.0625f

    .line 50
    .line 51
    invoke-static {v2, v3, v5}, LV0/y;->b(JF)J

    .line 52
    .line 53
    .line 54
    move-result-wide v7

    .line 55
    new-instance v5, LV0/y;

    .line 56
    .line 57
    invoke-direct {v5, v7, v8}, LV0/y;-><init>(J)V

    .line 58
    .line 59
    .line 60
    new-instance v7, Lkotlin/Pair;

    .line 61
    .line 62
    invoke-direct {v7, v0, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    const/high16 v0, 0x3f400000    # 0.75f

    .line 66
    .line 67
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {v2, v3, v1}, LV0/y;->b(JF)J

    .line 72
    .line 73
    .line 74
    move-result-wide v8

    .line 75
    new-instance v1, LV0/y;

    .line 76
    .line 77
    invoke-direct {v1, v8, v9}, LV0/y;-><init>(J)V

    .line 78
    .line 79
    .line 80
    new-instance v5, Lkotlin/Pair;

    .line 81
    .line 82
    invoke-direct {v5, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    const/high16 v0, 0x3f800000    # 1.0f

    .line 86
    .line 87
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    const/high16 v1, 0x3f200000    # 0.625f

    .line 92
    .line 93
    invoke-static {v2, v3, v1}, LV0/y;->b(JF)J

    .line 94
    .line 95
    .line 96
    move-result-wide v1

    .line 97
    new-instance v3, LV0/y;

    .line 98
    .line 99
    invoke-direct {v3, v1, v2}, LV0/y;-><init>(J)V

    .line 100
    .line 101
    .line 102
    new-instance v1, Lkotlin/Pair;

    .line 103
    .line 104
    invoke-direct {v1, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    filled-new-array {v4, v6, v7, v5, v1}, [Lkotlin/Pair;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    sput-object v0, Lla/h2;->a:Ljava/util/List;

    .line 116
    .line 117
    sget-object v0, Lla/b;->a:Ljava/util/List;

    .line 118
    .line 119
    const v0, 0x4353ffff    # 211.99998f

    .line 120
    .line 121
    .line 122
    sput v0, Lla/h2;->b:F

    .line 123
    .line 124
    return-void
.end method
