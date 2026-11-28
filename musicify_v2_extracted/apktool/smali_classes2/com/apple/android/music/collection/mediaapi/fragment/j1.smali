.class public final Lcom/apple/android/music/collection/mediaapi/fragment/j1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LH/m;",
        "Ljava/lang/String;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz0/D1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/D1<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Lz0/t0;


# direct methods
.method public constructor <init>(Lz0/t0;Lz0/t0;Lz0/D1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j1;->a:Lz0/D1;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j1;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j1;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, LH/m;

    .line 2
    .line 3
    move-object v1, p2

    .line 4
    check-cast v1, Ljava/lang/String;

    .line 5
    .line 6
    move-object v8, p3

    .line 7
    check-cast v8, Lz0/n;

    .line 8
    .line 9
    check-cast p4, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    const-string p3, "$this$AnimatedContent"

    .line 16
    .line 17
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    if-eqz v1, :cond_3

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    goto :goto_3

    .line 29
    :cond_0
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 30
    .line 31
    const/high16 p3, 0x3f800000    # 1.0f

    .line 32
    .line 33
    invoke-static {p1, p3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    sget p3, Lcom/apple/android/music/ui/modal/L;->j:F

    .line 38
    .line 39
    sget p4, Lcom/apple/android/music/ui/modal/L;->e:F

    .line 40
    .line 41
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 42
    .line 43
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j1;->a:Lz0/D1;

    .line 44
    .line 45
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Ljava/lang/Boolean;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    move v0, p4

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/4 v0, 0x0

    .line 60
    int-to-float v0, v0

    .line 61
    :goto_0
    invoke-static {p1, p3, p4, p3, v0}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j1;->b:Lz0/t0;

    .line 66
    .line 67
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Ljava/lang/Boolean;

    .line 72
    .line 73
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_2

    .line 78
    .line 79
    sget-object p1, LUb/a;->REVEAL:LUb/a;

    .line 80
    .line 81
    :goto_1
    move-object v4, p1

    .line 82
    goto :goto_2

    .line 83
    :cond_2
    sget-object p1, LUb/a;->STATIC:LUb/a;

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :goto_2
    invoke-static {v8}, Ls7/G;->b(Lz0/n;)Lb0/L0;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    new-instance p3, Lkotlin/Pair;

    .line 91
    .line 92
    const-string p4, "inline_music_sparkle"

    .line 93
    .line 94
    invoke-direct {p3, p4, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-static {p3}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    and-int/lit8 p1, p2, 0x70

    .line 102
    .line 103
    or-int/lit16 v9, p1, 0xc00

    .line 104
    .line 105
    const/4 v5, 0x0

    .line 106
    const/16 v10, 0x1a0

    .line 107
    .line 108
    const/4 v2, 0x5

    .line 109
    const/4 v3, 0x6

    .line 110
    const/4 v7, 0x0

    .line 111
    invoke-static/range {v0 .. v10}, Ls7/G;->a(LO0/i;Ljava/lang/String;IILUb/a;ZLjava/util/Map;Loi/a;Lz0/n;II)V

    .line 112
    .line 113
    .line 114
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j1;->c:Lz0/t0;

    .line 115
    .line 116
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    check-cast p0, Ljava/lang/String;

    .line 121
    .line 122
    :cond_3
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 123
    .line 124
    return-object p0
.end method
