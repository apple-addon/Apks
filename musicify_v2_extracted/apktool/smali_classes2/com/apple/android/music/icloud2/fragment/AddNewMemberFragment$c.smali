.class public final Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->s1(Lz0/n;I)V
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
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:LT0/A;

.field public final synthetic c:Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;


# direct methods
.method public constructor <init>(LT0/A;Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$c;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$c;->b:LT0/A;

    .line 7
    .line 8
    iput-object p2, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$c;->c:Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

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
    goto/16 :goto_4

    .line 25
    .line 26
    :cond_1
    :goto_0
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 27
    .line 28
    sget-object p2, LS/e;->c:LS/e$l;

    .line 29
    .line 30
    sget-object v1, LO0/c$a;->m:LO0/e$a;

    .line 31
    .line 32
    const/4 v6, 0x0

    .line 33
    invoke-static {p2, v1, p1, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-interface {p1}, Lz0/n;->m()J

    .line 38
    .line 39
    .line 40
    move-result-wide v1

    .line 41
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-static {v0, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 54
    .line 55
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 59
    .line 60
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    const/4 v7, 0x0

    .line 65
    if-eqz v5, :cond_5

    .line 66
    .line 67
    invoke-interface {p1}, Lz0/n;->G()V

    .line 68
    .line 69
    .line 70
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-eqz v5, :cond_2

    .line 75
    .line 76
    invoke-interface {p1, v4}, Lz0/n;->H(Loi/a;)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    invoke-interface {p1}, Lz0/n;->r()V

    .line 81
    .line 82
    .line 83
    :goto_1
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 84
    .line 85
    invoke-static {p2, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 86
    .line 87
    .line 88
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 89
    .line 90
    invoke-static {v2, p2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 91
    .line 92
    .line 93
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 98
    .line 99
    invoke-static {p1, p2, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 100
    .line 101
    .line 102
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 103
    .line 104
    invoke-static {p1, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 105
    .line 106
    .line 107
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 108
    .line 109
    invoke-static {v3, p2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 110
    .line 111
    .line 112
    sget p2, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->g:I

    .line 113
    .line 114
    iget-object p2, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$c;->a:Lz0/t0;

    .line 115
    .line 116
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    check-cast v1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;

    .line 121
    .line 122
    iget-object v1, v1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->g:Ljava/lang/Integer;

    .line 123
    .line 124
    if-eqz v1, :cond_3

    .line 125
    .line 126
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    if-lez v2, :cond_3

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_3
    move-object v1, v7

    .line 134
    :goto_2
    const v2, -0x10642dc6

    .line 135
    .line 136
    .line 137
    invoke-interface {p1, v2}, Lz0/n;->P(I)V

    .line 138
    .line 139
    .line 140
    if-nez v1, :cond_4

    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_4
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    const v3, 0x7f120029

    .line 156
    .line 157
    .line 158
    invoke-static {v3, v1, v2, p1}, LO1/q;->q(II[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-static {v6, v7, v1, p1}, La9/u;->a(ILO0/i$a;Ljava/lang/String;Lz0/n;)V

    .line 163
    .line 164
    .line 165
    :goto_3
    invoke-interface {p1}, Lz0/n;->J()V

    .line 166
    .line 167
    .line 168
    const v1, 0x7f07050d

    .line 169
    .line 170
    .line 171
    invoke-static {p1, v1}, LE1/M;->f(Lz0/n;I)F

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    const v1, 0x7f07050c

    .line 176
    .line 177
    .line 178
    invoke-static {p1, v1}, LE1/M;->f(Lz0/n;I)F

    .line 179
    .line 180
    .line 181
    move-result v4

    .line 182
    const/4 v3, 0x0

    .line 183
    const/4 v5, 0x5

    .line 184
    const/4 v1, 0x0

    .line 185
    invoke-static/range {v0 .. v5}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    new-instance v1, Lcom/apple/android/music/icloud2/fragment/b;

    .line 190
    .line 191
    iget-object v2, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$c;->b:LT0/A;

    .line 192
    .line 193
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$c;->c:Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 194
    .line 195
    invoke-direct {v1, v2, p0, p2}, Lcom/apple/android/music/icloud2/fragment/b;-><init>(LT0/A;Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;Lz0/t0;)V

    .line 196
    .line 197
    .line 198
    const p0, -0x3538065c    # -6552786.0f

    .line 199
    .line 200
    .line 201
    const/4 p2, 0x1

    .line 202
    invoke-static {p0, p2, v1, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    const/16 p2, 0x30

    .line 207
    .line 208
    invoke-static {v0, p0, p1, p2, v6}, La9/s;->a(LO0/i;LH0/h;Lz0/n;II)V

    .line 209
    .line 210
    .line 211
    invoke-interface {p1}, Lz0/n;->u()V

    .line 212
    .line 213
    .line 214
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 215
    .line 216
    return-object p0

    .line 217
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 218
    .line 219
    .line 220
    throw v7
.end method
