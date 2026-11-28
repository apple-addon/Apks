.class public LB/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LB/b$a;
    }
.end annotation


# static fields
.field public static final i:Ljava/lang/Object;

.field public static final j:Ljava/lang/Object;

.field public static final k:Ljava/lang/Object;

.field public static final l:Ljava/lang/Object;

.field public static final m:Ljava/lang/Object;


# instance fields
.field public final a:I

.field public b:I

.field public c:I

.field public d:F

.field public e:I

.field public f:F

.field public g:Ljava/lang/Object;

.field public h:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LB/b;->i:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance v0, Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LB/b;->j:Ljava/lang/Object;

    .line 14
    .line 15
    new-instance v0, Ljava/lang/Object;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, LB/b;->k:Ljava/lang/Object;

    .line 21
    .line 22
    new-instance v0, Ljava/lang/Object;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, LB/b;->l:Ljava/lang/Object;

    .line 28
    .line 29
    new-instance v0, Ljava/lang/Object;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, LB/b;->m:Ljava/lang/Object;

    .line 35
    .line 36
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x2

    .line 2
    iput v0, p0, LB/b;->a:I

    const/4 v0, 0x0

    .line 3
    iput v0, p0, LB/b;->b:I

    const v1, 0x7fffffff

    .line 4
    iput v1, p0, LB/b;->c:I

    const/high16 v1, 0x3f800000    # 1.0f

    .line 5
    iput v1, p0, LB/b;->d:F

    .line 6
    iput v0, p0, LB/b;->e:I

    .line 7
    iput v1, p0, LB/b;->f:F

    .line 8
    sget-object v1, LB/b;->j:Ljava/lang/Object;

    iput-object v1, p0, LB/b;->g:Ljava/lang/Object;

    .line 9
    iput-boolean v0, p0, LB/b;->h:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 2

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x2

    .line 11
    iput v0, p0, LB/b;->a:I

    const/4 v0, 0x0

    .line 12
    iput v0, p0, LB/b;->b:I

    const v1, 0x7fffffff

    .line 13
    iput v1, p0, LB/b;->c:I

    const/high16 v1, 0x3f800000    # 1.0f

    .line 14
    iput v1, p0, LB/b;->d:F

    .line 15
    iput v0, p0, LB/b;->e:I

    .line 16
    iput v1, p0, LB/b;->f:F

    .line 17
    iput-boolean v0, p0, LB/b;->h:Z

    .line 18
    iput-object p1, p0, LB/b;->g:Ljava/lang/Object;

    return-void
.end method

.method public static a(I)LB/b;
    .locals 2

    .line 1
    new-instance v0, LB/b;

    .line 2
    .line 3
    sget-object v1, LB/b;->i:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LB/b;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p0}, LB/b;->j(I)LB/b;

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static b(Ljava/lang/Object;)LB/b;
    .locals 2

    .line 1
    new-instance v0, LB/b;

    .line 2
    .line 3
    sget-object v1, LB/b;->i:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LB/b;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p0}, LB/b;->k(Ljava/lang/Object;)LB/b;

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static c()LB/b;
    .locals 2

    .line 1
    new-instance v0, LB/b;

    .line 2
    .line 3
    sget-object v1, LB/b;->l:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LB/b;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static d(Ljava/lang/Object;F)LB/b;
    .locals 2

    .line 1
    new-instance v0, LB/b;

    .line 2
    .line 3
    sget-object v1, LB/b;->m:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LB/b;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p0, p1}, LB/b;->r(Ljava/lang/Object;F)LB/b;

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static e()LB/b;
    .locals 2

    .line 1
    new-instance v0, LB/b;

    .line 2
    .line 3
    sget-object v1, LB/b;->k:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LB/b;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static f(I)LB/b;
    .locals 1

    .line 1
    new-instance v0, LB/b;

    .line 2
    .line 3
    invoke-direct {v0}, LB/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, LB/b;->v(I)LB/b;

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static g(Ljava/lang/Object;)LB/b;
    .locals 1

    .line 1
    new-instance v0, LB/b;

    .line 2
    .line 3
    invoke-direct {v0}, LB/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, LB/b;->w(Ljava/lang/Object;)LB/b;

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static h()LB/b;
    .locals 2

    .line 1
    new-instance v0, LB/b;

    .line 2
    .line 3
    sget-object v1, LB/b;->j:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LB/b;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method


# virtual methods
.method public i(LB/e;LD/e;I)V
    .locals 3

    .line 1
    const p1, 0x7fffffff

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-nez p3, :cond_7

    .line 8
    .line 9
    iget-boolean p3, p0, LB/b;->h:Z

    .line 10
    .line 11
    if-eqz p3, :cond_2

    .line 12
    .line 13
    sget-object p1, LD/e$b;->c:LD/e$b;

    .line 14
    .line 15
    invoke-virtual {p2, p1}, LD/e;->P0(LD/e$b;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, LB/b;->g:Ljava/lang/Object;

    .line 19
    .line 20
    sget-object p3, LB/b;->j:Ljava/lang/Object;

    .line 21
    .line 22
    if-ne p1, p3, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object p3, LB/b;->m:Ljava/lang/Object;

    .line 27
    .line 28
    if-ne p1, p3, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    :goto_0
    iget p1, p0, LB/b;->b:I

    .line 33
    .line 34
    iget p3, p0, LB/b;->c:I

    .line 35
    .line 36
    iget v1, p0, LB/b;->d:F

    .line 37
    .line 38
    invoke-virtual {p2, v0, p1, p3, v1}, LD/e;->Q0(IIIF)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_2

    .line 42
    .line 43
    :cond_2
    iget p3, p0, LB/b;->b:I

    .line 44
    .line 45
    if-lez p3, :cond_3

    .line 46
    .line 47
    invoke-virtual {p2, p3}, LD/e;->Z0(I)V

    .line 48
    .line 49
    .line 50
    :cond_3
    iget p3, p0, LB/b;->c:I

    .line 51
    .line 52
    if-ge p3, p1, :cond_4

    .line 53
    .line 54
    invoke-virtual {p2, p3}, LD/e;->X0(I)V

    .line 55
    .line 56
    .line 57
    :cond_4
    iget-object p1, p0, LB/b;->g:Ljava/lang/Object;

    .line 58
    .line 59
    sget-object p3, LB/b;->j:Ljava/lang/Object;

    .line 60
    .line 61
    if-ne p1, p3, :cond_5

    .line 62
    .line 63
    sget-object p1, LD/e$b;->b:LD/e$b;

    .line 64
    .line 65
    invoke-virtual {p2, p1}, LD/e;->P0(LD/e$b;)V

    .line 66
    .line 67
    .line 68
    goto/16 :goto_2

    .line 69
    .line 70
    :cond_5
    sget-object p3, LB/b;->l:Ljava/lang/Object;

    .line 71
    .line 72
    if-ne p1, p3, :cond_6

    .line 73
    .line 74
    sget-object p1, LD/e$b;->d:LD/e$b;

    .line 75
    .line 76
    invoke-virtual {p2, p1}, LD/e;->P0(LD/e$b;)V

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_6
    if-nez p1, :cond_f

    .line 81
    .line 82
    sget-object p1, LD/e$b;->a:LD/e$b;

    .line 83
    .line 84
    invoke-virtual {p2, p1}, LD/e;->P0(LD/e$b;)V

    .line 85
    .line 86
    .line 87
    iget p1, p0, LB/b;->e:I

    .line 88
    .line 89
    invoke-virtual {p2, p1}, LD/e;->m1(I)V

    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_7
    iget-boolean p3, p0, LB/b;->h:Z

    .line 94
    .line 95
    if-eqz p3, :cond_a

    .line 96
    .line 97
    sget-object p1, LD/e$b;->c:LD/e$b;

    .line 98
    .line 99
    invoke-virtual {p2, p1}, LD/e;->i1(LD/e$b;)V

    .line 100
    .line 101
    .line 102
    iget-object p1, p0, LB/b;->g:Ljava/lang/Object;

    .line 103
    .line 104
    sget-object p3, LB/b;->j:Ljava/lang/Object;

    .line 105
    .line 106
    if-ne p1, p3, :cond_8

    .line 107
    .line 108
    const/4 v0, 0x1

    .line 109
    goto :goto_1

    .line 110
    :cond_8
    sget-object p3, LB/b;->m:Ljava/lang/Object;

    .line 111
    .line 112
    if-ne p1, p3, :cond_9

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_9
    const/4 v0, 0x0

    .line 116
    :goto_1
    iget p1, p0, LB/b;->b:I

    .line 117
    .line 118
    iget p3, p0, LB/b;->c:I

    .line 119
    .line 120
    iget v1, p0, LB/b;->d:F

    .line 121
    .line 122
    invoke-virtual {p2, v0, p1, p3, v1}, LD/e;->j1(IIIF)V

    .line 123
    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_a
    iget p3, p0, LB/b;->b:I

    .line 127
    .line 128
    if-lez p3, :cond_b

    .line 129
    .line 130
    invoke-virtual {p2, p3}, LD/e;->Y0(I)V

    .line 131
    .line 132
    .line 133
    :cond_b
    iget p3, p0, LB/b;->c:I

    .line 134
    .line 135
    if-ge p3, p1, :cond_c

    .line 136
    .line 137
    invoke-virtual {p2, p3}, LD/e;->W0(I)V

    .line 138
    .line 139
    .line 140
    :cond_c
    iget-object p1, p0, LB/b;->g:Ljava/lang/Object;

    .line 141
    .line 142
    sget-object p3, LB/b;->j:Ljava/lang/Object;

    .line 143
    .line 144
    if-ne p1, p3, :cond_d

    .line 145
    .line 146
    sget-object p1, LD/e$b;->b:LD/e$b;

    .line 147
    .line 148
    invoke-virtual {p2, p1}, LD/e;->i1(LD/e$b;)V

    .line 149
    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_d
    sget-object p3, LB/b;->l:Ljava/lang/Object;

    .line 153
    .line 154
    if-ne p1, p3, :cond_e

    .line 155
    .line 156
    sget-object p1, LD/e$b;->d:LD/e$b;

    .line 157
    .line 158
    invoke-virtual {p2, p1}, LD/e;->i1(LD/e$b;)V

    .line 159
    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_e
    if-nez p1, :cond_f

    .line 163
    .line 164
    sget-object p1, LD/e$b;->a:LD/e$b;

    .line 165
    .line 166
    invoke-virtual {p2, p1}, LD/e;->i1(LD/e$b;)V

    .line 167
    .line 168
    .line 169
    iget p1, p0, LB/b;->e:I

    .line 170
    .line 171
    invoke-virtual {p2, p1}, LD/e;->K0(I)V

    .line 172
    .line 173
    .line 174
    :cond_f
    :goto_2
    return-void
.end method

.method public j(I)LB/b;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LB/b;->g:Ljava/lang/Object;

    .line 3
    .line 4
    iput p1, p0, LB/b;->e:I

    .line 5
    .line 6
    return-object p0
.end method

.method public k(Ljava/lang/Object;)LB/b;
    .locals 1

    .line 1
    iput-object p1, p0, LB/b;->g:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v0, p1, Ljava/lang/Integer;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iput p1, p0, LB/b;->e:I

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, LB/b;->g:Ljava/lang/Object;

    .line 17
    .line 18
    :cond_0
    return-object p0
.end method

.method public l()F
    .locals 1

    .line 1
    iget v0, p0, LB/b;->f:F

    .line 2
    .line 3
    return v0
.end method

.method public m()I
    .locals 1

    .line 1
    iget v0, p0, LB/b;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public n(I)LB/b;
    .locals 1

    .line 1
    iget v0, p0, LB/b;->c:I

    .line 2
    .line 3
    if-ltz v0, :cond_0

    .line 4
    .line 5
    iput p1, p0, LB/b;->c:I

    .line 6
    .line 7
    :cond_0
    return-object p0
.end method

.method public o(Ljava/lang/Object;)LB/b;
    .locals 1

    .line 1
    sget-object v0, LB/b;->j:Ljava/lang/Object;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, LB/b;->h:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iput-object v0, p0, LB/b;->g:Ljava/lang/Object;

    .line 10
    .line 11
    const p1, 0x7fffffff

    .line 12
    .line 13
    .line 14
    iput p1, p0, LB/b;->c:I

    .line 15
    .line 16
    :cond_0
    return-object p0
.end method

.method public p(I)LB/b;
    .locals 0

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iput p1, p0, LB/b;->b:I

    .line 4
    .line 5
    :cond_0
    return-object p0
.end method

.method public q(Ljava/lang/Object;)LB/b;
    .locals 1

    .line 1
    sget-object v0, LB/b;->j:Ljava/lang/Object;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    const/4 p1, -0x2

    .line 6
    iput p1, p0, LB/b;->b:I

    .line 7
    .line 8
    :cond_0
    return-object p0
.end method

.method public r(Ljava/lang/Object;F)LB/b;
    .locals 0

    .line 1
    iput p2, p0, LB/b;->d:F

    .line 2
    .line 3
    return-object p0
.end method

.method public s(F)LB/b;
    .locals 0

    .line 1
    return-object p0
.end method

.method public t(F)V
    .locals 0

    .line 1
    iput p1, p0, LB/b;->f:F

    .line 2
    .line 3
    return-void
.end method

.method public u(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LB/b;->h:Z

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LB/b;->g:Ljava/lang/Object;

    .line 6
    .line 7
    iput p1, p0, LB/b;->e:I

    .line 8
    .line 9
    return-void
.end method

.method public v(I)LB/b;
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, LB/b;->h:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public w(Ljava/lang/Object;)LB/b;
    .locals 0

    .line 1
    iput-object p1, p0, LB/b;->g:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, LB/b;->h:Z

    .line 5
    .line 6
    return-object p0
.end method
