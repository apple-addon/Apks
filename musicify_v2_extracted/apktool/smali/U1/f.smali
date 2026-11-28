.class public final LU1/f;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU1/f$a;
    }
.end annotation


# static fields
.field public static final synthetic j:[Lvi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lvi/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:LY1/f;

.field public final c:LU1/g;

.field public final d:LU1/t;

.field public final e:LU1/i;

.field public final f:LU1/t;

.field public final g:LU1/i;

.field public final h:LU1/f$a;

.field public final i:LU1/f$a;


# direct methods
.method static constructor <clinit>()V
    .locals 19

    .line 1
    new-instance v0, Lkotlin/jvm/internal/r;

    .line 2
    .line 3
    const-class v1, LU1/f;

    .line 4
    .line 5
    const-string v2, "width"

    .line 6
    .line 7
    const-string v3, "getWidth()Landroidx/constraintlayout/compose/Dimension;"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lkotlin/jvm/internal/r;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 14
    .line 15
    invoke-virtual {v2, v0}, Lkotlin/jvm/internal/H;->e(Lkotlin/jvm/internal/q;)Lvi/j;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v3, "height"

    .line 20
    .line 21
    const-string v5, "getHeight()Landroidx/constraintlayout/compose/Dimension;"

    .line 22
    .line 23
    invoke-static {v1, v3, v5, v4, v2}, LG4/I;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/j;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const-string v5, "visibility"

    .line 28
    .line 29
    const-string v6, "getVisibility()Landroidx/constraintlayout/compose/Visibility;"

    .line 30
    .line 31
    invoke-static {v1, v5, v6, v4, v2}, LG4/I;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/j;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    const-string v6, "scaleX"

    .line 36
    .line 37
    const-string v7, "getScaleX()F"

    .line 38
    .line 39
    invoke-static {v1, v6, v7, v4, v2}, LG4/I;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/j;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    const-string v7, "scaleY"

    .line 44
    .line 45
    const-string v8, "getScaleY()F"

    .line 46
    .line 47
    invoke-static {v1, v7, v8, v4, v2}, LG4/I;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/j;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    const-string v8, "rotationX"

    .line 52
    .line 53
    const-string v9, "getRotationX()F"

    .line 54
    .line 55
    invoke-static {v1, v8, v9, v4, v2}, LG4/I;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/j;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    const-string v9, "rotationY"

    .line 60
    .line 61
    const-string v10, "getRotationY()F"

    .line 62
    .line 63
    invoke-static {v1, v9, v10, v4, v2}, LG4/I;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/j;

    .line 64
    .line 65
    .line 66
    move-result-object v9

    .line 67
    const-string v10, "rotationZ"

    .line 68
    .line 69
    const-string v11, "getRotationZ()F"

    .line 70
    .line 71
    invoke-static {v1, v10, v11, v4, v2}, LG4/I;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/j;

    .line 72
    .line 73
    .line 74
    move-result-object v10

    .line 75
    const-string v11, "translationX"

    .line 76
    .line 77
    const-string v12, "getTranslationX-D9Ej5fM()F"

    .line 78
    .line 79
    invoke-static {v1, v11, v12, v4, v2}, LG4/I;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/j;

    .line 80
    .line 81
    .line 82
    move-result-object v11

    .line 83
    const-string v12, "translationY"

    .line 84
    .line 85
    const-string v13, "getTranslationY-D9Ej5fM()F"

    .line 86
    .line 87
    invoke-static {v1, v12, v13, v4, v2}, LG4/I;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/j;

    .line 88
    .line 89
    .line 90
    move-result-object v12

    .line 91
    const-string v13, "translationZ"

    .line 92
    .line 93
    const-string v14, "getTranslationZ-D9Ej5fM()F"

    .line 94
    .line 95
    invoke-static {v1, v13, v14, v4, v2}, LG4/I;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/j;

    .line 96
    .line 97
    .line 98
    move-result-object v13

    .line 99
    const-string v14, "pivotX"

    .line 100
    .line 101
    const-string v15, "getPivotX()F"

    .line 102
    .line 103
    invoke-static {v1, v14, v15, v4, v2}, LG4/I;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/j;

    .line 104
    .line 105
    .line 106
    move-result-object v14

    .line 107
    const-string v15, "pivotY"

    .line 108
    .line 109
    move-object/from16 v16, v0

    .line 110
    .line 111
    const-string v0, "getPivotY()F"

    .line 112
    .line 113
    invoke-static {v1, v15, v0, v4, v2}, LG4/I;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/j;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    const-string v15, "horizontalChainWeight"

    .line 118
    .line 119
    move-object/from16 v17, v0

    .line 120
    .line 121
    const-string v0, "getHorizontalChainWeight()F"

    .line 122
    .line 123
    invoke-static {v1, v15, v0, v4, v2}, LG4/I;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/j;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    const-string v15, "verticalChainWeight"

    .line 128
    .line 129
    move-object/from16 v18, v0

    .line 130
    .line 131
    const-string v0, "getVerticalChainWeight()F"

    .line 132
    .line 133
    invoke-static {v1, v15, v0, v4, v2}, LG4/I;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/j;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    const/16 v1, 0xf

    .line 138
    .line 139
    new-array v1, v1, [Lvi/l;

    .line 140
    .line 141
    aput-object v16, v1, v4

    .line 142
    .line 143
    const/4 v2, 0x1

    .line 144
    aput-object v3, v1, v2

    .line 145
    .line 146
    const/4 v2, 0x2

    .line 147
    aput-object v5, v1, v2

    .line 148
    .line 149
    const/4 v2, 0x3

    .line 150
    aput-object v6, v1, v2

    .line 151
    .line 152
    const/4 v2, 0x4

    .line 153
    aput-object v7, v1, v2

    .line 154
    .line 155
    const/4 v2, 0x5

    .line 156
    aput-object v8, v1, v2

    .line 157
    .line 158
    const/4 v2, 0x6

    .line 159
    aput-object v9, v1, v2

    .line 160
    .line 161
    const/4 v2, 0x7

    .line 162
    aput-object v10, v1, v2

    .line 163
    .line 164
    const/16 v2, 0x8

    .line 165
    .line 166
    aput-object v11, v1, v2

    .line 167
    .line 168
    const/16 v2, 0x9

    .line 169
    .line 170
    aput-object v12, v1, v2

    .line 171
    .line 172
    const/16 v2, 0xa

    .line 173
    .line 174
    aput-object v13, v1, v2

    .line 175
    .line 176
    const/16 v2, 0xb

    .line 177
    .line 178
    aput-object v14, v1, v2

    .line 179
    .line 180
    const/16 v2, 0xc

    .line 181
    .line 182
    aput-object v17, v1, v2

    .line 183
    .line 184
    const/16 v2, 0xd

    .line 185
    .line 186
    aput-object v18, v1, v2

    .line 187
    .line 188
    const/16 v2, 0xe

    .line 189
    .line 190
    aput-object v0, v1, v2

    .line 191
    .line 192
    sput-object v1, LU1/f;->j:[Lvi/l;

    .line 193
    .line 194
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;LY1/f;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU1/f;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, LU1/f;->b:LY1/f;

    .line 7
    .line 8
    new-instance p1, LU1/g;

    .line 9
    .line 10
    const-string v0, "parent"

    .line 11
    .line 12
    invoke-direct {p1, v0}, LU1/g;-><init>(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LU1/f;->c:LU1/g;

    .line 16
    .line 17
    new-instance p1, LU1/t;

    .line 18
    .line 19
    const/4 v0, -0x2

    .line 20
    invoke-direct {p1, p2, v0}, LU1/b;-><init>(LY1/f;I)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LU1/f;->d:LU1/t;

    .line 24
    .line 25
    new-instance p1, LU1/t;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    invoke-direct {p1, p2, v0}, LU1/b;-><init>(LY1/f;I)V

    .line 29
    .line 30
    .line 31
    new-instance p1, LU1/i;

    .line 32
    .line 33
    invoke-direct {p1, p2, v0}, LU1/a;-><init>(LY1/f;I)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, LU1/f;->e:LU1/i;

    .line 37
    .line 38
    new-instance p1, LU1/t;

    .line 39
    .line 40
    const/4 v0, -0x1

    .line 41
    invoke-direct {p1, p2, v0}, LU1/b;-><init>(LY1/f;I)V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, LU1/f;->f:LU1/t;

    .line 45
    .line 46
    new-instance p1, LU1/t;

    .line 47
    .line 48
    const/4 v0, 0x1

    .line 49
    invoke-direct {p1, p2, v0}, LU1/b;-><init>(LY1/f;I)V

    .line 50
    .line 51
    .line 52
    new-instance p1, LU1/i;

    .line 53
    .line 54
    invoke-direct {p1, p2, v0}, LU1/a;-><init>(LY1/f;I)V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, LU1/f;->g:LU1/i;

    .line 58
    .line 59
    new-instance p1, LU1/f$a;

    .line 60
    .line 61
    new-instance p2, LU1/w;

    .line 62
    .line 63
    const-string v0, "wrap"

    .line 64
    .line 65
    invoke-direct {p2, v0}, LU1/w;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-direct {p1, p0, p2}, LU1/f$a;-><init>(LU1/f;LU1/w;)V

    .line 69
    .line 70
    .line 71
    iput-object p1, p0, LU1/f;->h:LU1/f$a;

    .line 72
    .line 73
    new-instance p1, LU1/f$a;

    .line 74
    .line 75
    new-instance p2, LU1/w;

    .line 76
    .line 77
    invoke-direct {p2, v0}, LU1/w;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-direct {p1, p0, p2}, LU1/f$a;-><init>(LU1/f;LU1/w;)V

    .line 81
    .line 82
    .line 83
    iput-object p1, p0, LU1/f;->i:LU1/f$a;

    .line 84
    .line 85
    return-void
.end method

.method public static a(LU1/f;LU1/g;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v1, p1, LU1/g;->e:LU1/j$a;

    .line 5
    .line 6
    const/4 v4, 0x0

    .line 7
    const/16 v6, 0x3c

    .line 8
    .line 9
    iget-object v2, p1, LU1/g;->g:LU1/j$a;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    const/high16 v5, 0x3f000000    # 0.5f

    .line 13
    .line 14
    move-object v0, p0

    .line 15
    invoke-static/range {v0 .. v6}, LU1/f;->b(LU1/f;LU1/j$a;LU1/j$a;FFFI)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static b(LU1/f;LU1/j$a;LU1/j$a;FFFI)V
    .locals 2

    .line 1
    and-int/lit8 v0, p6, 0x4

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    int-to-float p3, v1

    .line 7
    :cond_0
    and-int/lit8 v0, p6, 0x8

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    int-to-float p4, v1

    .line 12
    :cond_1
    int-to-float v0, v1

    .line 13
    int-to-float v1, v1

    .line 14
    and-int/lit8 p6, p6, 0x40

    .line 15
    .line 16
    if-eqz p6, :cond_2

    .line 17
    .line 18
    const/high16 p5, 0x3f000000    # 0.5f

    .line 19
    .line 20
    :cond_2
    iget-object p6, p0, LU1/f;->e:LU1/i;

    .line 21
    .line 22
    invoke-virtual {p6, p1, p3, v0}, LU1/a;->a(LU1/j$a;FF)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, LU1/f;->g:LU1/i;

    .line 26
    .line 27
    invoke-virtual {p1, p2, p4, v1}, LU1/a;->a(LU1/j$a;FF)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, LU1/f;->b:LY1/f;

    .line 31
    .line 32
    const-string p1, "vBias"

    .line 33
    .line 34
    invoke-virtual {p0, p1, p5}, LY1/b;->Q(Ljava/lang/String;F)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public static c(LU1/f;LU1/j$b;LU1/j$b;FFI)V
    .locals 3

    .line 1
    and-int/lit8 v0, p5, 0x4

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    int-to-float p3, v1

    .line 7
    :cond_0
    and-int/lit8 v0, p5, 0x8

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    int-to-float p4, v1

    .line 12
    :cond_1
    int-to-float v0, v1

    .line 13
    int-to-float v1, v1

    .line 14
    and-int/lit8 p5, p5, 0x40

    .line 15
    .line 16
    if-eqz p5, :cond_2

    .line 17
    .line 18
    const/high16 p5, 0x3f000000    # 0.5f

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_2
    const/4 p5, 0x0

    .line 22
    :goto_0
    iget-object v2, p0, LU1/f;->d:LU1/t;

    .line 23
    .line 24
    invoke-virtual {v2, p1, p3, v0}, LU1/b;->b(LU1/j$b;FF)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LU1/f;->f:LU1/t;

    .line 28
    .line 29
    invoke-virtual {p1, p2, p4, v1}, LU1/b;->b(LU1/j$b;FF)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, LU1/f;->b:LY1/f;

    .line 33
    .line 34
    const-string p1, "hRtlBias"

    .line 35
    .line 36
    invoke-virtual {p0, p1, p5}, LY1/b;->Q(Ljava/lang/String;F)V

    .line 37
    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final d(LU1/w;)V
    .locals 2

    .line 1
    sget-object v0, LU1/f;->j:[Lvi/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    iget-object p0, p0, LU1/f;->h:LU1/f$a;

    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, Lri/a;->d(Ljava/lang/Object;Lvi/l;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
