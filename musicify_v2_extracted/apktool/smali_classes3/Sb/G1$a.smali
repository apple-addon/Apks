.class public final LSb/G1$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/graphics/Bitmap;

.field public final synthetic b:I

.field public final synthetic c:LV0/y;

.field public final synthetic d:F

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Lm1/k;

.field public final synthetic j:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LY5/b$b$b;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/graphics/Bitmap;ILV0/y;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap;",
            "I",
            "LV0/y;",
            "F",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lm1/k;",
            "Loi/l<",
            "-",
            "LY5/b$b$b;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/G1$a;->a:Landroid/graphics/Bitmap;

    .line 5
    .line 6
    iput p2, p0, LSb/G1$a;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LSb/G1$a;->c:LV0/y;

    .line 9
    .line 10
    iput p4, p0, LSb/G1$a;->d:F

    .line 11
    .line 12
    iput-object p5, p0, LSb/G1$a;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, LSb/G1$a;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, LSb/G1$a;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p8, p0, LSb/G1$a;->h:Lm1/k;

    .line 19
    .line 20
    iput-object p9, p0, LSb/G1$a;->j:Loi/l;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/A;

    .line 6
    .line 7
    move-object/from16 v15, p2

    .line 8
    .line 9
    check-cast v15, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "$this$Card"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v2, 0x11

    .line 25
    .line 26
    const/16 v2, 0x10

    .line 27
    .line 28
    if-ne v1, v2, :cond_1

    .line 29
    .line 30
    invoke-interface {v15}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v15}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_3

    .line 41
    .line 42
    :cond_1
    :goto_0
    const/high16 v1, 0x3f800000    # 1.0f

    .line 43
    .line 44
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 45
    .line 46
    iget-object v3, v0, LSb/G1$a;->a:Landroid/graphics/Bitmap;

    .line 47
    .line 48
    const/4 v4, 0x0

    .line 49
    const/4 v5, -0x1

    .line 50
    iget v6, v0, LSb/G1$a;->b:I

    .line 51
    .line 52
    const/4 v7, 0x0

    .line 53
    if-eqz v3, :cond_4

    .line 54
    .line 55
    const v3, 0x61ecb807

    .line 56
    .line 57
    .line 58
    invoke-interface {v15, v3}, Lz0/n;->P(I)V

    .line 59
    .line 60
    .line 61
    invoke-static {v2, v1}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    const v1, -0x78b639b9

    .line 66
    .line 67
    .line 68
    invoke-interface {v15, v1}, Lz0/n;->P(I)V

    .line 69
    .line 70
    .line 71
    if-eqz v6, :cond_2

    .line 72
    .line 73
    if-eq v6, v5, :cond_2

    .line 74
    .line 75
    invoke-static {v6, v15, v4}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    goto :goto_1

    .line 80
    :cond_2
    move-object v1, v7

    .line 81
    :goto_1
    invoke-interface {v15}, Lz0/n;->J()V

    .line 82
    .line 83
    .line 84
    const v2, -0x78b61c79

    .line 85
    .line 86
    .line 87
    invoke-interface {v15, v2}, Lz0/n;->P(I)V

    .line 88
    .line 89
    .line 90
    if-eqz v6, :cond_3

    .line 91
    .line 92
    if-eq v6, v5, :cond_3

    .line 93
    .line 94
    invoke-static {v6, v15, v4}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    :cond_3
    move-object v5, v7

    .line 99
    invoke-interface {v15}, Lz0/n;->J()V

    .line 100
    .line 101
    .line 102
    const/4 v12, 0x0

    .line 103
    const v13, 0xffe0

    .line 104
    .line 105
    .line 106
    iget-object v2, v0, LSb/G1$a;->a:Landroid/graphics/Bitmap;

    .line 107
    .line 108
    const/4 v6, 0x0

    .line 109
    const/4 v7, 0x0

    .line 110
    const/4 v8, 0x0

    .line 111
    const/4 v9, 0x0

    .line 112
    const v11, 0x91b0

    .line 113
    .line 114
    .line 115
    move-object v4, v1

    .line 116
    move-object v10, v15

    .line 117
    invoke-static/range {v2 .. v13}, LY5/r;->a(Ljava/lang/Object;LO0/i;LZ0/c;LZ0/c;Loi/l;Lm1/k;LV0/B;ILz0/n;III)V

    .line 118
    .line 119
    .line 120
    invoke-interface {v15}, Lz0/n;->J()V

    .line 121
    .line 122
    .line 123
    goto :goto_3

    .line 124
    :cond_4
    const v3, 0x61f6bd85

    .line 125
    .line 126
    .line 127
    invoke-interface {v15, v3}, Lz0/n;->P(I)V

    .line 128
    .line 129
    .line 130
    invoke-static {v2, v1}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    iget-object v1, v0, LSb/G1$a;->c:LV0/y;

    .line 135
    .line 136
    if-eqz v1, :cond_5

    .line 137
    .line 138
    iget-wide v8, v1, LV0/y;->a:J

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_5
    sget-wide v8, LV0/y;->i:J

    .line 142
    .line 143
    :goto_2
    invoke-static {v8, v9}, LF3/m;->L(J)I

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    new-instance v8, Landroid/graphics/drawable/ColorDrawable;

    .line 148
    .line 149
    invoke-direct {v8, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 150
    .line 151
    .line 152
    const v1, -0x78b5c879

    .line 153
    .line 154
    .line 155
    invoke-interface {v15, v1}, Lz0/n;->P(I)V

    .line 156
    .line 157
    .line 158
    if-eqz v6, :cond_6

    .line 159
    .line 160
    if-eq v6, v5, :cond_6

    .line 161
    .line 162
    invoke-static {v6, v15, v4}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 163
    .line 164
    .line 165
    move-result-object v7

    .line 166
    :cond_6
    move-object v12, v7

    .line 167
    invoke-interface {v15}, Lz0/n;->J()V

    .line 168
    .line 169
    .line 170
    const/16 v17, 0x8

    .line 171
    .line 172
    const/16 v18, 0xb80

    .line 173
    .line 174
    iget v3, v0, LSb/G1$a;->d:F

    .line 175
    .line 176
    iget-object v4, v0, LSb/G1$a;->e:Ljava/lang/String;

    .line 177
    .line 178
    iget-object v5, v0, LSb/G1$a;->f:Ljava/lang/String;

    .line 179
    .line 180
    iget-object v6, v0, LSb/G1$a;->g:Ljava/lang/String;

    .line 181
    .line 182
    iget-object v7, v0, LSb/G1$a;->h:Lm1/k;

    .line 183
    .line 184
    const/4 v9, 0x0

    .line 185
    const/4 v10, 0x0

    .line 186
    const/4 v11, 0x0

    .line 187
    const/4 v13, 0x0

    .line 188
    iget-object v14, v0, LSb/G1$a;->j:Loi/l;

    .line 189
    .line 190
    const/16 v16, 0x6

    .line 191
    .line 192
    invoke-static/range {v2 .. v18}, LSb/F0;->a(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;Lz0/n;III)V

    .line 193
    .line 194
    .line 195
    invoke-interface {v15}, Lz0/n;->J()V

    .line 196
    .line 197
    .line 198
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 199
    .line 200
    return-object v0
.end method
