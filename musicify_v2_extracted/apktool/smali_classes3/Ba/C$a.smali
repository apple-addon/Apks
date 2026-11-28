.class public final LBa/C$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LBa/C;->a(Ljava/util/List;Loi/a;Lb1/d;Loi/a;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:Lcom/apple/android/music/common/NavTabsViewModel;

.field public final synthetic b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LBa/C$d;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lz0/t0;

.field public final synthetic e:Lb1/d;

.field public final synthetic f:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/NavTabsViewModel;Ljava/util/List;Loi/a;Lz0/t0;Lb1/d;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/C$a;->a:Lcom/apple/android/music/common/NavTabsViewModel;

    .line 5
    .line 6
    iput-object p2, p0, LBa/C$a;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, LBa/C$a;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, LBa/C$a;->d:Lz0/t0;

    .line 11
    .line 12
    iput-object p5, p0, LBa/C$a;->e:Lb1/d;

    .line 13
    .line 14
    iput-object p6, p0, LBa/C$a;->f:Loi/a;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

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
    invoke-interface {v7}, Lz0/n;->j()Z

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
    invoke-interface {v7}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_2

    .line 26
    .line 27
    :cond_1
    :goto_0
    const p1, 0x26e660a0

    .line 28
    .line 29
    .line 30
    invoke-interface {v7, p1}, Lz0/n;->P(I)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 38
    .line 39
    if-ne p1, p2, :cond_2

    .line 40
    .line 41
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 42
    .line 43
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-interface {v7, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    move-object v5, p1

    .line 51
    check-cast v5, Lz0/t0;

    .line 52
    .line 53
    invoke-interface {v7}, Lz0/n;->J()V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, LBa/C$a;->a:Lcom/apple/android/music/common/NavTabsViewModel;

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/apple/android/music/common/NavTabsViewModel;->getTopNavTabsCoordinates()Lm1/A;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Ljava/lang/Boolean;

    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    const v0, 0x26e68ece

    .line 73
    .line 74
    .line 75
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, LBa/C$a;->b:Ljava/util/List;

    .line 79
    .line 80
    invoke-interface {v7, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    iget-object v1, p0, LBa/C$a;->c:Loi/a;

    .line 85
    .line 86
    invoke-interface {v7, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    or-int/2addr v0, v1

    .line 91
    invoke-interface {v7, p1}, Lz0/n;->c(Z)Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    or-int/2addr p1, v0

    .line 96
    invoke-interface {v7, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    or-int/2addr p1, v0

    .line 101
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    iget-object v3, p0, LBa/C$a;->d:Lz0/t0;

    .line 106
    .line 107
    const/4 v6, 0x1

    .line 108
    if-nez p1, :cond_3

    .line 109
    .line 110
    if-ne v0, p2, :cond_5

    .line 111
    .line 112
    :cond_3
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    check-cast p1, Ljava/lang/Boolean;

    .line 117
    .line 118
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    iget-object v1, p0, LBa/C$a;->b:Ljava/util/List;

    .line 123
    .line 124
    iget-object v2, p0, LBa/C$a;->c:Loi/a;

    .line 125
    .line 126
    if-nez p1, :cond_4

    .line 127
    .line 128
    new-instance v0, LBa/y;

    .line 129
    .line 130
    invoke-direct/range {v0 .. v5}, LBa/y;-><init>(Ljava/util/List;Loi/a;Lz0/t0;Lm1/A;Lz0/t0;)V

    .line 131
    .line 132
    .line 133
    new-instance p1, LH0/h;

    .line 134
    .line 135
    const p2, -0x3625ed88    # -1786447.0f

    .line 136
    .line 137
    .line 138
    invoke-direct {p1, p2, v0, v6}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 139
    .line 140
    .line 141
    move-object v0, p1

    .line 142
    goto :goto_1

    .line 143
    :cond_4
    new-instance p1, LBa/B;

    .line 144
    .line 145
    invoke-direct {p1, v1, v2, v3}, LBa/B;-><init>(Ljava/util/List;Loi/a;Lz0/t0;)V

    .line 146
    .line 147
    .line 148
    new-instance p2, LH0/h;

    .line 149
    .line 150
    const v0, 0x5fe5fac1

    .line 151
    .line 152
    .line 153
    invoke-direct {p2, v0, p1, v6}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 154
    .line 155
    .line 156
    move-object v0, p2

    .line 157
    :goto_1
    invoke-interface {v7, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    :cond_5
    check-cast v0, Loi/q;

    .line 161
    .line 162
    invoke-interface {v7}, Lz0/n;->J()V

    .line 163
    .line 164
    .line 165
    sget p1, Lw0/k6;->a:F

    .line 166
    .line 167
    sget-wide p1, LV0/y;->h:J

    .line 168
    .line 169
    invoke-static {p1, p2, v7}, Lw0/k6;->a(JLz0/n;)Lw0/j6;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    move-object p2, v3

    .line 174
    move-object v3, v0

    .line 175
    sget-object v0, LBa/V;->d:LH0/h;

    .line 176
    .line 177
    new-instance v1, LBa/w;

    .line 178
    .line 179
    iget-object v2, p0, LBa/C$a;->e:Lb1/d;

    .line 180
    .line 181
    iget-object p0, p0, LBa/C$a;->f:Loi/a;

    .line 182
    .line 183
    invoke-direct {v1, v2, p0, p2}, LBa/w;-><init>(Lb1/d;Loi/a;Lz0/t0;)V

    .line 184
    .line 185
    .line 186
    const p0, -0x50846111

    .line 187
    .line 188
    .line 189
    invoke-static {p0, v6, v1, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    const/16 v8, 0x186

    .line 194
    .line 195
    const/16 v9, 0xb2

    .line 196
    .line 197
    const/4 v1, 0x0

    .line 198
    const/4 v4, 0x0

    .line 199
    const/4 v5, 0x0

    .line 200
    move-object v6, p1

    .line 201
    invoke-static/range {v0 .. v9}, Lw0/v;->b(LH0/h;LO0/i;LH0/h;Loi/q;FLS/z0;Lw0/j6;Lz0/n;II)V

    .line 202
    .line 203
    .line 204
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 205
    .line 206
    return-object p0
.end method
