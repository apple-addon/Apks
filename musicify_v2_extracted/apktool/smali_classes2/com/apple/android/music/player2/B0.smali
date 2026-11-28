.class public final Lcom/apple/android/music/player2/B0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lcom/apple/android/music/player2/H$a;

.field public final synthetic d:J


# direct methods
.method public constructor <init>(ZLI/c;Lcom/apple/android/music/player2/H$a;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;",
            "Lcom/apple/android/music/player2/H$a;",
            "J)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/player2/B0;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player2/B0;->b:LI/c;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player2/B0;->c:Lcom/apple/android/music/player2/H$a;

    .line 9
    .line 10
    iput-wide p4, p0, Lcom/apple/android/music/player2/B0;->d:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_3

    .line 26
    .line 27
    :cond_1
    :goto_0
    iget-boolean p1, p0, Lcom/apple/android/music/player2/B0;->a:Z

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    const p2, 0x7f08064f

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    const p2, 0x7f080653

    .line 36
    .line 37
    .line 38
    :goto_1
    const/4 v0, 0x6

    .line 39
    invoke-static {p2, v5, v0}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 44
    .line 45
    const v1, 0x16421bff

    .line 46
    .line 47
    .line 48
    invoke-interface {v5, v1}, Lz0/n;->P(I)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 56
    .line 57
    if-ne v1, v2, :cond_3

    .line 58
    .line 59
    new-instance v1, Lcom/apple/android/music/player2/A0;

    .line 60
    .line 61
    const/4 v3, 0x0

    .line 62
    invoke-direct {v1, v3}, Lcom/apple/android/music/player2/A0;-><init>(I)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v5, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_3
    check-cast v1, Loi/l;

    .line 69
    .line 70
    invoke-interface {v5}, Lz0/n;->J()V

    .line 71
    .line 72
    .line 73
    const/4 v3, 0x0

    .line 74
    invoke-static {p2, v3, v1}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    const v3, 0x1642238f

    .line 79
    .line 80
    .line 81
    invoke-interface {v5, v3}, Lz0/n;->P(I)V

    .line 82
    .line 83
    .line 84
    iget-object v3, p0, Lcom/apple/android/music/player2/B0;->b:LI/c;

    .line 85
    .line 86
    invoke-interface {v5, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    if-nez v4, :cond_4

    .line 95
    .line 96
    if-ne v6, v2, :cond_5

    .line 97
    .line 98
    :cond_4
    new-instance v6, LU5/G;

    .line 99
    .line 100
    const/4 v2, 0x5

    .line 101
    invoke-direct {v6, v3, v2}, LU5/G;-><init>(Ljava/lang/Object;I)V

    .line 102
    .line 103
    .line 104
    invoke-interface {v5, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_5
    check-cast v6, Loi/l;

    .line 108
    .line 109
    invoke-interface {v5}, Lz0/n;->J()V

    .line 110
    .line 111
    .line 112
    invoke-static {v1, v6}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    iget-object v2, p0, Lcom/apple/android/music/player2/B0;->c:Lcom/apple/android/music/player2/H$a;

    .line 117
    .line 118
    iget v8, v2, Lcom/apple/android/music/player2/H$a;->b:F

    .line 119
    .line 120
    invoke-static {v1, v8}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    const/16 v6, 0x30

    .line 125
    .line 126
    const/4 v7, 0x0

    .line 127
    const/4 v1, 0x0

    .line 128
    iget-wide v3, p0, Lcom/apple/android/music/player2/B0;->d:J

    .line 129
    .line 130
    invoke-static/range {v0 .. v7}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 131
    .line 132
    .line 133
    const v0, 0x7f080654

    .line 134
    .line 135
    .line 136
    const/16 v1, 0x36

    .line 137
    .line 138
    invoke-static {v0, v5, v1}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    if-eqz p1, :cond_6

    .line 143
    .line 144
    const p1, 0x7f14025a

    .line 145
    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_6
    const p1, 0x7f14025e

    .line 149
    .line 150
    .line 151
    :goto_2
    invoke-static {v5, p1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    invoke-static {p2, v8}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    iget-wide v3, p0, Lcom/apple/android/music/player2/B0;->d:J

    .line 160
    .line 161
    const/4 v6, 0x0

    .line 162
    const/4 v7, 0x0

    .line 163
    invoke-static/range {v0 .. v7}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 164
    .line 165
    .line 166
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 167
    .line 168
    return-object p0
.end method
