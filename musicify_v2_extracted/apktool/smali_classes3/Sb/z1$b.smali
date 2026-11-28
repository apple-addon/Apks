.class public final LSb/z1$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LSb/z1;->a(LO0/i;ILjava/lang/String;Ljava/lang/String;ZLjava/util/List;Loi/l;Lz0/n;II)V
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
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LSa/Q;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:I

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;Lz0/t0;ILoi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LSa/Q;",
            ">;",
            "Lz0/t0<",
            "Ljava/lang/Integer;",
            ">;I",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/z1$b;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, LSb/z1$b;->b:Lz0/t0;

    .line 7
    .line 8
    iput p3, p0, LSb/z1$b;->c:I

    .line 9
    .line 10
    iput-object p4, p0, LSb/z1$b;->d:Loi/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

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
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 27
    .line 28
    invoke-static {p1}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-static {p2, v0, v1, v1}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-static {v0, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-interface {p1}, Lz0/n;->m()J

    .line 45
    .line 46
    .line 47
    move-result-wide v2

    .line 48
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 61
    .line 62
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 66
    .line 67
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    if-eqz v5, :cond_5

    .line 72
    .line 73
    invoke-interface {p1}, Lz0/n;->G()V

    .line 74
    .line 75
    .line 76
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    if-eqz v5, :cond_2

    .line 81
    .line 82
    invoke-interface {p1, v4}, Lz0/n;->H(Loi/a;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_2
    invoke-interface {p1}, Lz0/n;->r()V

    .line 87
    .line 88
    .line 89
    :goto_1
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 90
    .line 91
    invoke-static {v0, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 92
    .line 93
    .line 94
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 95
    .line 96
    invoke-static {v3, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 97
    .line 98
    .line 99
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 104
    .line 105
    invoke-static {p1, v0, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 106
    .line 107
    .line 108
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 109
    .line 110
    invoke-static {p1, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 111
    .line 112
    .line 113
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 114
    .line 115
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 116
    .line 117
    .line 118
    iget-object p2, p0, LSb/z1$b;->b:Lz0/t0;

    .line 119
    .line 120
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    check-cast v0, Ljava/lang/Number;

    .line 125
    .line 126
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    const v2, 0x15305be8

    .line 135
    .line 136
    .line 137
    invoke-interface {p1, v2}, Lz0/n;->P(I)V

    .line 138
    .line 139
    .line 140
    invoke-interface {p1, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    iget v3, p0, LSb/z1$b;->c:I

    .line 145
    .line 146
    invoke-interface {p1, v3}, Lz0/n;->e(I)Z

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    or-int/2addr v2, v4

    .line 151
    iget-object v4, p0, LSb/z1$b;->d:Loi/l;

    .line 152
    .line 153
    invoke-interface {p1, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v5

    .line 157
    or-int/2addr v2, v5

    .line 158
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    if-nez v2, :cond_3

    .line 163
    .line 164
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 165
    .line 166
    if-ne v5, v2, :cond_4

    .line 167
    .line 168
    :cond_3
    new-instance v5, LSb/A1;

    .line 169
    .line 170
    invoke-direct {v5, v3, v4, p2}, LSb/A1;-><init>(ILoi/l;Lz0/t0;)V

    .line 171
    .line 172
    .line 173
    invoke-interface {p1, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    :cond_4
    check-cast v5, Loi/l;

    .line 177
    .line 178
    invoke-interface {p1}, Lz0/n;->J()V

    .line 179
    .line 180
    .line 181
    iget-object p0, p0, LSb/z1$b;->a:Ljava/util/List;

    .line 182
    .line 183
    invoke-static {p0, v0, v5, p1, v1}, LSb/x2;->a(Ljava/util/List;Ljava/io/Serializable;Loi/l;Lz0/n;I)V

    .line 184
    .line 185
    .line 186
    invoke-interface {p1}, Lz0/n;->u()V

    .line 187
    .line 188
    .line 189
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 190
    .line 191
    return-object p0

    .line 192
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 193
    .line 194
    .line 195
    const/4 p0, 0x0

    .line 196
    throw p0
.end method
