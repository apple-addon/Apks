.class public final Lcb/l1$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcb/l1;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/a;Lz0/n;I)V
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
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/l1$a;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/l1$a;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/l1$a;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcb/l1$a;->d:Loi/a;

    .line 11
    .line 12
    iput-object p5, p0, Lcb/l1$a;->e:Loi/a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LS/A;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "$this$ModalBottomSheet"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_2

    .line 34
    .line 35
    :cond_1
    :goto_0
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 36
    .line 37
    const/high16 p2, 0x3f800000    # 1.0f

    .line 38
    .line 39
    invoke-static {p1, p2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    sget-object v0, Lp1/G0;->a:Lp1/G0$a;

    .line 44
    .line 45
    new-instance v1, LS/z1;

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    invoke-direct {v1, v2}, LS/z1;-><init>(I)V

    .line 49
    .line 50
    .line 51
    invoke-static {p3, v0, v1}, LS/A1;->a(LO0/i;Lp1/G0$a;Loi/l;)LO0/i;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    const v0, 0x7f0701cf

    .line 56
    .line 57
    .line 58
    invoke-static {v4, v0}, LE1/M;->f(Lz0/n;I)F

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    const v1, 0x7f0700e6

    .line 63
    .line 64
    .line 65
    invoke-static {v4, v1}, LE1/M;->f(Lz0/n;I)F

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    invoke-static {p3, v0, v1}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 70
    .line 71
    .line 72
    move-result-object p3

    .line 73
    sget-object v0, LO0/c$a;->n:LO0/e$a;

    .line 74
    .line 75
    sget-object v1, LS/e;->c:LS/e$l;

    .line 76
    .line 77
    const/16 v2, 0x30

    .line 78
    .line 79
    invoke-static {v1, v0, v4, v2}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-interface {v4}, Lz0/n;->m()J

    .line 84
    .line 85
    .line 86
    move-result-wide v1

    .line 87
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-static {p3, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 96
    .line 97
    .line 98
    move-result-object p3

    .line 99
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 100
    .line 101
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 105
    .line 106
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    if-eqz v5, :cond_3

    .line 111
    .line 112
    invoke-interface {v4}, Lz0/n;->G()V

    .line 113
    .line 114
    .line 115
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    if-eqz v5, :cond_2

    .line 120
    .line 121
    invoke-interface {v4, v3}, Lz0/n;->H(Loi/a;)V

    .line 122
    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_2
    invoke-interface {v4}, Lz0/n;->r()V

    .line 126
    .line 127
    .line 128
    :goto_1
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 129
    .line 130
    invoke-static {v0, v3, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 131
    .line 132
    .line 133
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 134
    .line 135
    invoke-static {v2, v0, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 136
    .line 137
    .line 138
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 143
    .line 144
    invoke-static {v4, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 145
    .line 146
    .line 147
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 148
    .line 149
    invoke-static {v4, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 150
    .line 151
    .line 152
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 153
    .line 154
    invoke-static {p3, v0, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 155
    .line 156
    .line 157
    const/4 p3, 0x0

    .line 158
    iget-object v0, p0, Lcb/l1$a;->a:Ljava/lang/String;

    .line 159
    .line 160
    iget-object v1, p0, Lcb/l1$a;->b:Ljava/lang/String;

    .line 161
    .line 162
    invoke-static {v0, v1, v4, p3}, Lcb/l1;->f(Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 163
    .line 164
    .line 165
    sget p3, Lcb/m1;->e:F

    .line 166
    .line 167
    invoke-static {p1, p3}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 168
    .line 169
    .line 170
    move-result-object p3

    .line 171
    invoke-static {p3, v4}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 172
    .line 173
    .line 174
    invoke-static {p1, p2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    iget-object v1, p0, Lcb/l1$a;->d:Loi/a;

    .line 179
    .line 180
    iget-object v2, p0, Lcb/l1$a;->e:Loi/a;

    .line 181
    .line 182
    iget-object v0, p0, Lcb/l1$a;->c:Ljava/lang/String;

    .line 183
    .line 184
    const/16 v5, 0xc00

    .line 185
    .line 186
    invoke-static/range {v0 .. v5}, Lcb/l1;->e(Ljava/lang/String;Loi/a;Loi/a;LO0/i;Lz0/n;I)V

    .line 187
    .line 188
    .line 189
    invoke-interface {v4}, Lz0/n;->u()V

    .line 190
    .line 191
    .line 192
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 193
    .line 194
    return-object p0

    .line 195
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 196
    .line 197
    .line 198
    const/4 p0, 0x0

    .line 199
    throw p0
.end method
