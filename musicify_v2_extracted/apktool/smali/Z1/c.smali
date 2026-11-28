.class public final LZ1/c;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final h:Ljava/lang/String;

.field public static final i:Ljava/lang/String;

.field public static final j:Ljava/lang/String;

.field public static final k:Ljava/lang/String;

.field public static final l:Ljava/lang/String;

.field public static final m:Ljava/lang/String;


# instance fields
.field public a:I

.field public b:I

.field public c:F

.field public d:I

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "FIXED_DIMENSION"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LZ1/c;->h:Ljava/lang/String;

    .line 9
    .line 10
    new-instance v0, Ljava/lang/String;

    .line 11
    .line 12
    const-string v1, "WRAP_DIMENSION"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LZ1/c;->i:Ljava/lang/String;

    .line 18
    .line 19
    new-instance v0, Ljava/lang/String;

    .line 20
    .line 21
    const-string v1, "SPREAD_DIMENSION"

    .line 22
    .line 23
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, LZ1/c;->j:Ljava/lang/String;

    .line 27
    .line 28
    new-instance v0, Ljava/lang/String;

    .line 29
    .line 30
    const-string v1, "PARENT_DIMENSION"

    .line 31
    .line 32
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, LZ1/c;->k:Ljava/lang/String;

    .line 36
    .line 37
    new-instance v0, Ljava/lang/String;

    .line 38
    .line 39
    const-string v1, "PERCENT_DIMENSION"

    .line 40
    .line 41
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sput-object v0, LZ1/c;->l:Ljava/lang/String;

    .line 45
    .line 46
    new-instance v0, Ljava/lang/String;

    .line 47
    .line 48
    const-string v1, "RATIO_DIMENSION"

    .line 49
    .line 50
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sput-object v0, LZ1/c;->m:Ljava/lang/String;

    .line 54
    .line 55
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LZ1/c;->a:I

    .line 6
    .line 7
    const v1, 0x7fffffff

    .line 8
    .line 9
    .line 10
    iput v1, p0, LZ1/c;->b:I

    .line 11
    .line 12
    const/high16 v1, 0x3f800000    # 1.0f

    .line 13
    .line 14
    iput v1, p0, LZ1/c;->c:F

    .line 15
    .line 16
    iput v0, p0, LZ1/c;->d:I

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    iput-object v1, p0, LZ1/c;->e:Ljava/lang/String;

    .line 20
    .line 21
    iput-boolean v0, p0, LZ1/c;->g:Z

    .line 22
    .line 23
    iput-object p1, p0, LZ1/c;->f:Ljava/lang/String;

    .line 24
    .line 25
    return-void
.end method

.method public static b(I)LZ1/c;
    .locals 2

    .line 1
    new-instance v0, LZ1/c;

    .line 2
    .line 3
    sget-object v1, LZ1/c;->h:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LZ1/c;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput-object v1, v0, LZ1/c;->f:Ljava/lang/String;

    .line 10
    .line 11
    iput p0, v0, LZ1/c;->d:I

    .line 12
    .line 13
    return-object v0
.end method

.method public static c(Ljava/lang/String;)LZ1/c;
    .locals 3

    .line 1
    new-instance v0, LZ1/c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput v1, v0, LZ1/c;->a:I

    .line 8
    .line 9
    const v2, 0x7fffffff

    .line 10
    .line 11
    .line 12
    iput v2, v0, LZ1/c;->b:I

    .line 13
    .line 14
    const/high16 v2, 0x3f800000    # 1.0f

    .line 15
    .line 16
    iput v2, v0, LZ1/c;->c:F

    .line 17
    .line 18
    iput v1, v0, LZ1/c;->d:I

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    iput-object v1, v0, LZ1/c;->e:Ljava/lang/String;

    .line 22
    .line 23
    iput-object p0, v0, LZ1/c;->f:Ljava/lang/String;

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    iput-boolean p0, v0, LZ1/c;->g:Z

    .line 27
    .line 28
    return-object v0
.end method


# virtual methods
.method public final a(Lc2/e;I)V
    .locals 7

    .line 1
    iget-object v0, p0, LZ1/c;->e:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lc2/e;->O(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, LZ1/c;->k:Ljava/lang/String;

    .line 9
    .line 10
    sget-object v1, LZ1/c;->l:Ljava/lang/String;

    .line 11
    .line 12
    sget-object v2, LZ1/c;->i:Ljava/lang/String;

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    const/4 v4, 0x0

    .line 16
    const v5, 0x7fffffff

    .line 17
    .line 18
    .line 19
    const/4 v6, 0x2

    .line 20
    if-nez p2, :cond_9

    .line 21
    .line 22
    iget-boolean p2, p0, LZ1/c;->g:Z

    .line 23
    .line 24
    if-eqz p2, :cond_3

    .line 25
    .line 26
    sget-object p2, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Lc2/e;->S(Lc2/e$b;)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, LZ1/c;->f:Ljava/lang/String;

    .line 32
    .line 33
    if-ne p2, v2, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    if-ne p2, v1, :cond_2

    .line 37
    .line 38
    move v3, v6

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    move v3, v4

    .line 41
    :goto_0
    iget p2, p0, LZ1/c;->a:I

    .line 42
    .line 43
    iget v0, p0, LZ1/c;->b:I

    .line 44
    .line 45
    iget p0, p0, LZ1/c;->c:F

    .line 46
    .line 47
    invoke-virtual {p1, v3, p2, v0, p0}, Lc2/e;->T(IIIF)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_3
    iget p2, p0, LZ1/c;->a:I

    .line 52
    .line 53
    if-lez p2, :cond_5

    .line 54
    .line 55
    if-gez p2, :cond_4

    .line 56
    .line 57
    iput v4, p1, Lc2/e;->e0:I

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_4
    iput p2, p1, Lc2/e;->e0:I

    .line 61
    .line 62
    :cond_5
    :goto_1
    iget p2, p0, LZ1/c;->b:I

    .line 63
    .line 64
    if-ge p2, v5, :cond_6

    .line 65
    .line 66
    iget-object v1, p1, Lc2/e;->D:[I

    .line 67
    .line 68
    aput p2, v1, v4

    .line 69
    .line 70
    :cond_6
    iget-object p2, p0, LZ1/c;->f:Ljava/lang/String;

    .line 71
    .line 72
    if-ne p2, v2, :cond_7

    .line 73
    .line 74
    sget-object p0, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 75
    .line 76
    invoke-virtual {p1, p0}, Lc2/e;->S(Lc2/e$b;)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_7
    if-ne p2, v0, :cond_8

    .line 81
    .line 82
    sget-object p0, Lc2/e$b;->MATCH_PARENT:Lc2/e$b;

    .line 83
    .line 84
    invoke-virtual {p1, p0}, Lc2/e;->S(Lc2/e$b;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_8
    if-nez p2, :cond_12

    .line 89
    .line 90
    sget-object p2, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 91
    .line 92
    invoke-virtual {p1, p2}, Lc2/e;->S(Lc2/e$b;)V

    .line 93
    .line 94
    .line 95
    iget p0, p0, LZ1/c;->d:I

    .line 96
    .line 97
    invoke-virtual {p1, p0}, Lc2/e;->W(I)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_9
    iget-boolean p2, p0, LZ1/c;->g:Z

    .line 102
    .line 103
    if-eqz p2, :cond_c

    .line 104
    .line 105
    sget-object p2, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 106
    .line 107
    invoke-virtual {p1, p2}, Lc2/e;->U(Lc2/e$b;)V

    .line 108
    .line 109
    .line 110
    iget-object p2, p0, LZ1/c;->f:Ljava/lang/String;

    .line 111
    .line 112
    if-ne p2, v2, :cond_a

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_a
    if-ne p2, v1, :cond_b

    .line 116
    .line 117
    move v3, v6

    .line 118
    goto :goto_2

    .line 119
    :cond_b
    move v3, v4

    .line 120
    :goto_2
    iget p2, p0, LZ1/c;->a:I

    .line 121
    .line 122
    iget v0, p0, LZ1/c;->b:I

    .line 123
    .line 124
    iget p0, p0, LZ1/c;->c:F

    .line 125
    .line 126
    invoke-virtual {p1, v3, p2, v0, p0}, Lc2/e;->V(IIIF)V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_c
    iget p2, p0, LZ1/c;->a:I

    .line 131
    .line 132
    if-lez p2, :cond_e

    .line 133
    .line 134
    if-gez p2, :cond_d

    .line 135
    .line 136
    iput v4, p1, Lc2/e;->f0:I

    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_d
    iput p2, p1, Lc2/e;->f0:I

    .line 140
    .line 141
    :cond_e
    :goto_3
    iget p2, p0, LZ1/c;->b:I

    .line 142
    .line 143
    if-ge p2, v5, :cond_f

    .line 144
    .line 145
    iget-object v1, p1, Lc2/e;->D:[I

    .line 146
    .line 147
    aput p2, v1, v3

    .line 148
    .line 149
    :cond_f
    iget-object p2, p0, LZ1/c;->f:Ljava/lang/String;

    .line 150
    .line 151
    if-ne p2, v2, :cond_10

    .line 152
    .line 153
    sget-object p0, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 154
    .line 155
    invoke-virtual {p1, p0}, Lc2/e;->U(Lc2/e$b;)V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :cond_10
    if-ne p2, v0, :cond_11

    .line 160
    .line 161
    sget-object p0, Lc2/e$b;->MATCH_PARENT:Lc2/e$b;

    .line 162
    .line 163
    invoke-virtual {p1, p0}, Lc2/e;->U(Lc2/e$b;)V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :cond_11
    if-nez p2, :cond_12

    .line 168
    .line 169
    sget-object p2, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 170
    .line 171
    invoke-virtual {p1, p2}, Lc2/e;->U(Lc2/e$b;)V

    .line 172
    .line 173
    .line 174
    iget p0, p0, LZ1/c;->d:I

    .line 175
    .line 176
    invoke-virtual {p1, p0}, Lc2/e;->R(I)V

    .line 177
    .line 178
    .line 179
    :cond_12
    return-void
.end method
