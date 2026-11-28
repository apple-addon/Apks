.class public final Lcom/apple/android/music/player2/f0;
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
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:Lz0/s0;

.field public final synthetic e:Lz0/t0;

.field public final synthetic f:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:F

.field public final synthetic j:Lz0/D1;

.field public final synthetic k:Lz0/t0;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lz0/t0;Lz0/s0;Lz0/t0;Lcom/apple/android/music/player2/FullScreenVideoViewModel;Ljava/lang/String;FLz0/D1;Lz0/t0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player2/f0;->a:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player2/f0;->b:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player2/f0;->c:Lz0/t0;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/player2/f0;->d:Lz0/s0;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/player2/f0;->e:Lz0/t0;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/player2/f0;->f:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/apple/android/music/player2/f0;->g:Ljava/lang/String;

    .line 14
    .line 15
    iput p8, p0, Lcom/apple/android/music/player2/f0;->h:F

    .line 16
    .line 17
    iput-object p9, p0, Lcom/apple/android/music/player2/f0;->j:Lz0/D1;

    .line 18
    .line 19
    iput-object p10, p0, Lcom/apple/android/music/player2/f0;->k:Lz0/t0;

    .line 20
    .line 21
    const/4 p1, 0x2

    .line 22
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 23
    .line 24
    .line 25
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
    goto :goto_2

    .line 25
    :cond_1
    :goto_0
    const p2, 0x5197218d

    .line 26
    .line 27
    .line 28
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 29
    .line 30
    .line 31
    iget-object v4, p0, Lcom/apple/android/music/player2/f0;->c:Lz0/t0;

    .line 32
    .line 33
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    check-cast p2, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-eqz p2, :cond_2

    .line 44
    .line 45
    iget-object p2, p0, Lcom/apple/android/music/player2/f0;->d:Lz0/s0;

    .line 46
    .line 47
    invoke-interface {p2}, Lz0/s0;->m()J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    iget-object p2, p0, Lcom/apple/android/music/player2/f0;->e:Lz0/t0;

    .line 53
    .line 54
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    check-cast p2, Ljava/lang/Number;

    .line 59
    .line 60
    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    .line 61
    .line 62
    .line 63
    move-result-wide v0

    .line 64
    :goto_1
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 65
    .line 66
    iget-object v2, p0, Lcom/apple/android/music/player2/f0;->a:Ljava/lang/String;

    .line 67
    .line 68
    invoke-static {p2, v2}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const/4 v3, 0x0

    .line 73
    invoke-static {v2, v0, v1, p1, v3}, Lcom/apple/android/music/player2/i0;->a(LO0/i;JLz0/n;I)V

    .line 74
    .line 75
    .line 76
    iget-object v2, p0, Lcom/apple/android/music/player2/f0;->b:Ljava/lang/String;

    .line 77
    .line 78
    invoke-static {p2, v2}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-static {p2, v0, v1, p1, v3}, Lcom/apple/android/music/player2/r0;->a(LO0/i;JLz0/n;I)V

    .line 83
    .line 84
    .line 85
    sget-object p2, Lw0/W1;->c:Lz0/E1;

    .line 86
    .line 87
    new-instance v0, LO1/f;

    .line 88
    .line 89
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 90
    .line 91
    invoke-direct {v0, v1}, LO1/f;-><init>(F)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p2, v0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    sget-object v0, Lp1/o0;->n:Lz0/E1;

    .line 99
    .line 100
    sget-object v1, LO1/n;->Ltr:LO1/n;

    .line 101
    .line 102
    invoke-virtual {v0, v1}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    filled-new-array {p2, v0}, [Lz0/P0;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    new-instance v0, Lcom/apple/android/music/player2/c0;

    .line 111
    .line 112
    iget-object v1, p0, Lcom/apple/android/music/player2/f0;->f:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 113
    .line 114
    iget-object v7, p0, Lcom/apple/android/music/player2/f0;->j:Lz0/D1;

    .line 115
    .line 116
    iget-object v8, p0, Lcom/apple/android/music/player2/f0;->k:Lz0/t0;

    .line 117
    .line 118
    iget-object v2, p0, Lcom/apple/android/music/player2/f0;->g:Ljava/lang/String;

    .line 119
    .line 120
    iget v3, p0, Lcom/apple/android/music/player2/f0;->h:F

    .line 121
    .line 122
    iget-object v5, p0, Lcom/apple/android/music/player2/f0;->d:Lz0/s0;

    .line 123
    .line 124
    iget-object v6, p0, Lcom/apple/android/music/player2/f0;->e:Lz0/t0;

    .line 125
    .line 126
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/player2/c0;-><init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;Ljava/lang/String;FLz0/t0;Lz0/s0;Lz0/t0;Lz0/D1;Lz0/t0;)V

    .line 127
    .line 128
    .line 129
    const p0, -0x74d9e979

    .line 130
    .line 131
    .line 132
    const/4 v1, 0x1

    .line 133
    invoke-static {p0, v1, v0, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    const/16 v0, 0x38

    .line 138
    .line 139
    invoke-static {p2, p0, p1, v0}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 140
    .line 141
    .line 142
    invoke-interface {p1}, Lz0/n;->J()V

    .line 143
    .line 144
    .line 145
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 146
    .line 147
    return-object p0
.end method
