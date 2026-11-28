.class public final Lcom/apple/android/music/player2/g0;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lz0/t0;

.field public final synthetic e:Lz0/s0;

.field public final synthetic f:Lz0/t0;

.field public final synthetic g:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic j:F

.field public final synthetic k:Lz0/D1;

.field public final synthetic l:Lz0/t0;


# direct methods
.method public constructor <init>(Lz0/t0;Ljava/lang/String;Ljava/lang/String;Lz0/t0;Lz0/s0;Lz0/t0;Lcom/apple/android/music/player2/FullScreenVideoViewModel;Ljava/lang/String;FLz0/D1;Lz0/t0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player2/g0;->a:Lz0/t0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player2/g0;->b:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player2/g0;->c:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/player2/g0;->d:Lz0/t0;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/player2/g0;->e:Lz0/s0;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/player2/g0;->f:Lz0/t0;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/apple/android/music/player2/g0;->g:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 14
    .line 15
    iput-object p8, p0, Lcom/apple/android/music/player2/g0;->h:Ljava/lang/String;

    .line 16
    .line 17
    iput p9, p0, Lcom/apple/android/music/player2/g0;->j:F

    .line 18
    .line 19
    iput-object p10, p0, Lcom/apple/android/music/player2/g0;->k:Lz0/D1;

    .line 20
    .line 21
    iput-object p11, p0, Lcom/apple/android/music/player2/g0;->l:Lz0/t0;

    .line 22
    .line 23
    const/4 p1, 0x2

    .line 24
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 p2, p2, 0x3

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p2, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 22
    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/apple/android/music/player2/g0;->a:Lz0/t0;

    .line 27
    .line 28
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    invoke-interface {p2, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    const p2, 0x5197218d

    .line 34
    .line 35
    .line 36
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 37
    .line 38
    .line 39
    iget-object v4, p0, Lcom/apple/android/music/player2/g0;->d:Lz0/t0;

    .line 40
    .line 41
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    check-cast p2, Ljava/lang/Boolean;

    .line 46
    .line 47
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-eqz p2, :cond_2

    .line 52
    .line 53
    iget-object p2, p0, Lcom/apple/android/music/player2/g0;->e:Lz0/s0;

    .line 54
    .line 55
    invoke-interface {p2}, Lz0/s0;->m()J

    .line 56
    .line 57
    .line 58
    move-result-wide v0

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    iget-object p2, p0, Lcom/apple/android/music/player2/g0;->f:Lz0/t0;

    .line 61
    .line 62
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    check-cast p2, Ljava/lang/Number;

    .line 67
    .line 68
    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    .line 69
    .line 70
    .line 71
    move-result-wide v0

    .line 72
    :goto_1
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 73
    .line 74
    iget-object v2, p0, Lcom/apple/android/music/player2/g0;->b:Ljava/lang/String;

    .line 75
    .line 76
    invoke-static {p2, v2}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    const/4 v3, 0x0

    .line 81
    invoke-static {v2, v0, v1, p1, v3}, Lcom/apple/android/music/player2/i0;->a(LO0/i;JLz0/n;I)V

    .line 82
    .line 83
    .line 84
    iget-object v2, p0, Lcom/apple/android/music/player2/g0;->c:Ljava/lang/String;

    .line 85
    .line 86
    invoke-static {p2, v2}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-static {p2, v0, v1, p1, v3}, Lcom/apple/android/music/player2/r0;->a(LO0/i;JLz0/n;I)V

    .line 91
    .line 92
    .line 93
    sget-object p2, Lw0/W1;->c:Lz0/E1;

    .line 94
    .line 95
    new-instance v0, LO1/f;

    .line 96
    .line 97
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 98
    .line 99
    invoke-direct {v0, v1}, LO1/f;-><init>(F)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p2, v0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    sget-object v0, Lp1/o0;->n:Lz0/E1;

    .line 107
    .line 108
    sget-object v1, LO1/n;->Ltr:LO1/n;

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    filled-new-array {p2, v0}, [Lz0/P0;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    new-instance v0, Lcom/apple/android/music/player2/c0;

    .line 119
    .line 120
    iget-object v1, p0, Lcom/apple/android/music/player2/g0;->g:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 121
    .line 122
    iget-object v7, p0, Lcom/apple/android/music/player2/g0;->k:Lz0/D1;

    .line 123
    .line 124
    iget-object v8, p0, Lcom/apple/android/music/player2/g0;->l:Lz0/t0;

    .line 125
    .line 126
    iget-object v2, p0, Lcom/apple/android/music/player2/g0;->h:Ljava/lang/String;

    .line 127
    .line 128
    iget v3, p0, Lcom/apple/android/music/player2/g0;->j:F

    .line 129
    .line 130
    iget-object v5, p0, Lcom/apple/android/music/player2/g0;->e:Lz0/s0;

    .line 131
    .line 132
    iget-object v6, p0, Lcom/apple/android/music/player2/g0;->f:Lz0/t0;

    .line 133
    .line 134
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/player2/c0;-><init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;Ljava/lang/String;FLz0/t0;Lz0/s0;Lz0/t0;Lz0/D1;Lz0/t0;)V

    .line 135
    .line 136
    .line 137
    const p0, -0x74d9e979

    .line 138
    .line 139
    .line 140
    const/4 v1, 0x1

    .line 141
    invoke-static {p0, v1, v0, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    const/16 v0, 0x38

    .line 146
    .line 147
    invoke-static {p2, p0, p1, v0}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 148
    .line 149
    .line 150
    invoke-interface {p1}, Lz0/n;->J()V

    .line 151
    .line 152
    .line 153
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 154
    .line 155
    return-object p0
.end method
