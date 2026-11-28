.class public final LCi/b;
.super LHi/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LCi/b$a;
    }
.end annotation


# static fields
.field public static final x:Ldj/b;

.field public static final y:Ldj/b;


# instance fields
.field public final e:Ltj/c;

.field public final f:LBi/c;

.field public final g:LCi/f;

.field public final h:I

.field public final j:LCi/b$a;

.field public final k:LCi/d;

.field public final l:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LEi/g0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ldj/b;

    .line 2
    .line 3
    sget-object v1, LBi/s;->l:Ldj/c;

    .line 4
    .line 5
    const-string v2, "Function"

    .line 6
    .line 7
    invoke-static {v2}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v0, v1, v2}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 12
    .line 13
    .line 14
    sput-object v0, LCi/b;->x:Ldj/b;

    .line 15
    .line 16
    new-instance v0, Ldj/b;

    .line 17
    .line 18
    sget-object v1, LBi/s;->i:Ldj/c;

    .line 19
    .line 20
    const-string v2, "KFunction"

    .line 21
    .line 22
    invoke-static {v2}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-direct {v0, v1, v2}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LCi/b;->y:Ldj/b;

    .line 30
    .line 31
    return-void
.end method

.method public constructor <init>(Ltj/c;LBi/c;LCi/f;I)V
    .locals 3

    .line 1
    const-string v0, "containingDeclaration"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, p4}, LCi/f;->a(I)Ldj/f;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-direct {p0, p1, v0}, LHi/d;-><init>(Ltj/c;Ldj/f;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LCi/b;->e:Ltj/c;

    .line 14
    .line 15
    iput-object p2, p0, LCi/b;->f:LBi/c;

    .line 16
    .line 17
    iput-object p3, p0, LCi/b;->g:LCi/f;

    .line 18
    .line 19
    iput p4, p0, LCi/b;->h:I

    .line 20
    .line 21
    new-instance p2, LCi/b$a;

    .line 22
    .line 23
    invoke-direct {p2, p0}, LCi/b$a;-><init>(LCi/b;)V

    .line 24
    .line 25
    .line 26
    iput-object p2, p0, LCi/b;->j:LCi/b$a;

    .line 27
    .line 28
    new-instance p2, LCi/d;

    .line 29
    .line 30
    invoke-direct {p2, p1, p0}, Lnj/g;-><init>(Ltj/c;LHi/d;)V

    .line 31
    .line 32
    .line 33
    iput-object p2, p0, LCi/b;->k:LCi/d;

    .line 34
    .line 35
    new-instance p1, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance p2, Lui/f;

    .line 41
    .line 42
    const/4 p3, 0x1

    .line 43
    invoke-direct {p2, p3, p4, p3}, Lui/d;-><init>(III)V

    .line 44
    .line 45
    .line 46
    new-instance p3, Ljava/util/ArrayList;

    .line 47
    .line 48
    const/16 p4, 0xa

    .line 49
    .line 50
    invoke-static {p2, p4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 51
    .line 52
    .line 53
    move-result p4

    .line 54
    invoke-direct {p3, p4}, Ljava/util/ArrayList;-><init>(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2}, Lui/d;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    :goto_0
    move-object p4, p2

    .line 62
    check-cast p4, Lui/e;

    .line 63
    .line 64
    iget-boolean p4, p4, Lui/e;->c:Z

    .line 65
    .line 66
    if-eqz p4, :cond_0

    .line 67
    .line 68
    move-object p4, p2

    .line 69
    check-cast p4, Lbi/D;

    .line 70
    .line 71
    invoke-virtual {p4}, Lbi/D;->a()I

    .line 72
    .line 73
    .line 74
    move-result p4

    .line 75
    sget-object v0, Luj/p0;->IN_VARIANCE:Luj/p0;

    .line 76
    .line 77
    new-instance v1, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    const-string v2, "P"

    .line 80
    .line 81
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p4

    .line 91
    invoke-static {p4}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 92
    .line 93
    .line 94
    move-result-object p4

    .line 95
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    iget-object v2, p0, LCi/b;->e:Ltj/c;

    .line 100
    .line 101
    invoke-static {p0, v0, p4, v1, v2}, LHi/c0;->Q0(LHi/d;Luj/p0;Ldj/f;ILtj/c;)LHi/c0;

    .line 102
    .line 103
    .line 104
    move-result-object p4

    .line 105
    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    sget-object p4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    .line 110
    invoke-virtual {p3, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_0
    sget-object p2, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 115
    .line 116
    const-string p3, "R"

    .line 117
    .line 118
    invoke-static {p3}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 119
    .line 120
    .line 121
    move-result-object p3

    .line 122
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 123
    .line 124
    .line 125
    move-result p4

    .line 126
    iget-object v0, p0, LCi/b;->e:Ltj/c;

    .line 127
    .line 128
    invoke-static {p0, p2, p3, p4, v0}, LHi/c0;->Q0(LHi/d;Luj/p0;Ldj/f;ILtj/c;)LHi/c0;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    invoke-static {p1}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    iput-object p1, p0, LCi/b;->l:Ljava/util/List;

    .line 140
    .line 141
    sget-object p1, LCi/c;->Companion:LCi/c$a;

    .line 142
    .line 143
    iget-object p0, p0, LCi/b;->g:LCi/f;

    .line 144
    .line 145
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    const-string p1, "functionTypeKind"

    .line 149
    .line 150
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    sget-object p1, LCi/f$a;->c:LCi/f$a;

    .line 154
    .line 155
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result p1

    .line 159
    if-eqz p1, :cond_1

    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_1
    sget-object p1, LCi/f$d;->c:LCi/f$d;

    .line 163
    .line 164
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result p1

    .line 168
    if-eqz p1, :cond_2

    .line 169
    .line 170
    goto :goto_1

    .line 171
    :cond_2
    sget-object p1, LCi/f$b;->c:LCi/f$b;

    .line 172
    .line 173
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result p1

    .line 177
    if-eqz p1, :cond_3

    .line 178
    .line 179
    goto :goto_1

    .line 180
    :cond_3
    sget-object p1, LCi/f$c;->c:LCi/f$c;

    .line 181
    .line 182
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    :goto_1
    return-void
.end method


# virtual methods
.method public final A()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final bridge synthetic F()LEi/d;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final G0()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final T()LEi/l0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LEi/l0<",
            "Luj/H;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final X()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final Z()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final c0()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final d()LEi/k;
    .locals 0

    .line 1
    iget-object p0, p0, LCi/b;->f:LBi/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final bridge synthetic f()Ljava/util/Collection;
    .locals 0

    .line 1
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAnnotations()LFi/g;
    .locals 0

    .line 1
    sget-object p0, LFi/g$a;->a:LFi/g$a$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getKind()LEi/f;
    .locals 0

    .line 1
    sget-object p0, LEi/f;->INTERFACE:LEi/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getVisibility()LEi/r;
    .locals 1

    .line 1
    sget-object p0, LEi/q;->e:LEi/q$h;

    .line 2
    .line 3
    const-string v0, "PUBLIC"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final h()LEi/b0;
    .locals 0

    .line 1
    sget-object p0, LEi/b0;->a:LEi/b0$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h0()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final i()Luj/Y;
    .locals 0

    .line 1
    iget-object p0, p0, LCi/b;->j:LCi/b$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isExternal()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final isInline()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final j0()Lnj/l;
    .locals 0

    .line 1
    sget-object p0, Lnj/l$b;->b:Lnj/l$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final bridge synthetic k0()LEi/e;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final n()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LEi/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LCi/b;->l:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p()LEi/B;
    .locals 0

    .line 1
    sget-object p0, LEi/B;->ABSTRACT:LEi/B;

    .line 2
    .line 3
    return-object p0
.end method

.method public final q()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final t(Lvj/g;)Lnj/l;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LCi/b;->k:LCi/d;

    .line 7
    .line 8
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, LHi/d;->getName()Ldj/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ldj/f;->e()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "asString(...)"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public final bridge synthetic z()Ljava/util/Collection;
    .locals 0

    .line 1
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 2
    .line 3
    return-object p0
.end method
