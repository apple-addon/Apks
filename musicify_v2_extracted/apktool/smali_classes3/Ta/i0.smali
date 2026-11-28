.class public final LTa/i0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Ljava/lang/String;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LTa/i0;->a:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v1, p1

    .line 2
    check-cast v1, Ljava/lang/String;

    .line 3
    .line 4
    move-object v8, p2

    .line 5
    check-cast v8, Lz0/n;

    .line 6
    .line 7
    check-cast p3, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    const-string p2, "message"

    .line 14
    .line 15
    invoke-static {v1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    and-int/lit8 p2, p1, 0x6

    .line 19
    .line 20
    const/4 p3, 0x4

    .line 21
    if-nez p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v8, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    move p2, p3

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p2, 0x2

    .line 32
    :goto_0
    or-int/2addr p1, p2

    .line 33
    :cond_1
    and-int/lit8 p2, p1, 0x13

    .line 34
    .line 35
    const/16 v0, 0x12

    .line 36
    .line 37
    if-ne p2, v0, :cond_3

    .line 38
    .line 39
    invoke-interface {v8}, Lz0/n;->j()Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-nez p2, :cond_2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    invoke-interface {v8}, Lz0/n;->I()V

    .line 47
    .line 48
    .line 49
    goto :goto_5

    .line 50
    :cond_3
    :goto_1
    iget-boolean v5, p0, LTa/i0;->a:Z

    .line 51
    .line 52
    if-eqz v5, :cond_4

    .line 53
    .line 54
    sget-object p0, LUb/a;->REVEAL:LUb/a;

    .line 55
    .line 56
    :goto_2
    move-object v4, p0

    .line 57
    goto :goto_3

    .line 58
    :cond_4
    sget-object p0, LUb/a;->STATIC:LUb/a;

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :goto_3
    invoke-static {v8}, Ls7/G;->b(Lz0/n;)Lb0/L0;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    new-instance p2, Lkotlin/Pair;

    .line 66
    .line 67
    const-string v0, "inline_music_sparkle"

    .line 68
    .line 69
    invoke-direct {p2, v0, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-static {p2}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    const p0, 0x4b068b09    # 8817417.0f

    .line 77
    .line 78
    .line 79
    invoke-interface {v8, p0}, Lz0/n;->P(I)V

    .line 80
    .line 81
    .line 82
    and-int/lit8 p0, p1, 0xe

    .line 83
    .line 84
    if-ne p0, p3, :cond_5

    .line 85
    .line 86
    const/4 p0, 0x1

    .line 87
    goto :goto_4

    .line 88
    :cond_5
    const/4 p0, 0x0

    .line 89
    :goto_4
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    if-nez p0, :cond_6

    .line 94
    .line 95
    sget-object p0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 96
    .line 97
    if-ne p2, p0, :cond_7

    .line 98
    .line 99
    :cond_6
    new-instance p2, LSa/s;

    .line 100
    .line 101
    const/4 p0, 0x1

    .line 102
    invoke-direct {p2, v1, p0}, LSa/s;-><init>(Ljava/lang/Object;I)V

    .line 103
    .line 104
    .line 105
    invoke-interface {v8, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_7
    move-object v7, p2

    .line 109
    check-cast v7, Loi/a;

    .line 110
    .line 111
    invoke-interface {v8}, Lz0/n;->J()V

    .line 112
    .line 113
    .line 114
    shl-int/lit8 p0, p1, 0x3

    .line 115
    .line 116
    and-int/lit8 p0, p0, 0x70

    .line 117
    .line 118
    or-int/lit16 v9, p0, 0xc00

    .line 119
    .line 120
    const/4 v2, 0x5

    .line 121
    const/16 v10, 0x81

    .line 122
    .line 123
    const/4 v0, 0x0

    .line 124
    const/4 v3, 0x1

    .line 125
    invoke-static/range {v0 .. v10}, Ls7/G;->a(LO0/i;Ljava/lang/String;IILUb/a;ZLjava/util/Map;Loi/a;Lz0/n;II)V

    .line 126
    .line 127
    .line 128
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    .line 130
    return-object p0
.end method
