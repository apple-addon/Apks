.class public abstract Lyi/a0;
.super Lyi/p;
.source "MusicApp"

# interfaces
.implements Lvi/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lyi/a0$a;,
        Lyi/a0$b;,
        Lyi/a0$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Lyi/p<",
        "TV;>;",
        "Lvi/l<",
        "TV;>;"
    }
.end annotation


# static fields
.field public static final y:Ljava/lang/Object;


# instance fields
.field public final g:Lyi/E;

.field public final h:Ljava/lang/String;

.field public final j:Ljava/lang/String;

.field public final k:Ljava/lang/Object;

.field public final l:Ljava/lang/Object;

.field public final x:Lyi/j0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyi/j0$a<",
            "LEi/U;",
            ">;"
        }
    .end annotation
.end field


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
    sput-object v0, Lyi/a0;->y:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lyi/E;LHi/T;)V
    .locals 7

    const-string v0, "container"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "descriptor"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    invoke-virtual {p2}, LHi/s;->getName()Ldj/f;

    move-result-object v0

    invoke-virtual {v0}, Ldj/f;->e()Ljava/lang/String;

    move-result-object v3

    const-string v0, "asString(...)"

    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-static {p2}, Lyi/n0;->b(LEi/U;)Lyi/l;

    move-result-object v0

    invoke-virtual {v0}, Lyi/l;->a()Ljava/lang/String;

    move-result-object v4

    .line 11
    sget-object v6, Lkotlin/jvm/internal/c;->NO_RECEIVER:Ljava/lang/Object;

    move-object v1, p0

    move-object v2, p1

    move-object v5, p2

    .line 12
    invoke-direct/range {v1 .. v6}, Lyi/a0;-><init>(Lyi/E;Ljava/lang/String;Ljava/lang/String;LHi/T;Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Lyi/E;Ljava/lang/String;Ljava/lang/String;LHi/T;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lyi/p;-><init>()V

    .line 2
    iput-object p1, p0, Lyi/a0;->g:Lyi/E;

    .line 3
    iput-object p2, p0, Lyi/a0;->h:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lyi/a0;->j:Ljava/lang/String;

    .line 5
    iput-object p5, p0, Lyi/a0;->k:Ljava/lang/Object;

    .line 6
    sget-object p1, Lai/m;->PUBLICATION:Lai/m;

    new-instance p2, Lnj/r;

    const/4 p3, 0x2

    invoke-direct {p2, p0, p3}, Lnj/r;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1, p2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    move-result-object p1

    iput-object p1, p0, Lyi/a0;->l:Ljava/lang/Object;

    .line 7
    new-instance p1, LDi/o;

    const/4 p2, 0x2

    invoke-direct {p1, p0, p2}, LDi/o;-><init>(Ljava/lang/Object;I)V

    invoke-static {p4, p1}, Lyi/j0;->a(LEi/b;Loi/a;)Lyi/j0$a;

    move-result-object p1

    iput-object p1, p0, Lyi/a0;->x:Lyi/j0$a;

    return-void
.end method

.method public constructor <init>(Lyi/E;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 7

    const-string v0, "container"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "signature"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v6, p4

    .line 8
    invoke-direct/range {v1 .. v6}, Lyi/a0;-><init>(Lyi/E;Ljava/lang/String;Ljava/lang/String;LHi/T;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    invoke-static {p1}, Lyi/p0;->c(Ljava/lang/Object;)Lyi/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v1, p0, Lyi/a0;->g:Lyi/E;

    .line 10
    .line 11
    iget-object v2, p1, Lyi/a0;->g:Lyi/E;

    .line 12
    .line 13
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, Lyi/a0;->h:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v2, p1, Lyi/a0;->h:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    iget-object v1, p0, Lyi/a0;->j:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v2, p1, Lyi/a0;->j:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    iget-object p0, p0, Lyi/a0;->k:Ljava/lang/Object;

    .line 40
    .line 41
    iget-object p1, p1, Lyi/a0;->k:Ljava/lang/Object;

    .line 42
    .line 43
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-eqz p0, :cond_1

    .line 48
    .line 49
    const/4 p0, 0x1

    .line 50
    return p0

    .line 51
    :cond_1
    return v0
.end method

.method public final getName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lyi/a0;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lyi/a0;->g:Lyi/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Lyi/a0;->h:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LJ3/C;->a(IILjava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object p0, p0, Lyi/a0;->j:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    add-int/2addr p0, v0

    .line 23
    return p0
.end method

.method public final isConst()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lyi/a0;->x()LEi/U;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LEi/o0;->isConst()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final isLateinit()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lyi/a0;->x()LEi/U;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LEi/o0;->x0()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final isSuspend()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final n()Lzi/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzi/h<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lyi/a0;->y()Lyi/a0$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lyi/a0$b;->n()Lzi/h;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final o()Lyi/E;
    .locals 0

    .line 1
    iget-object p0, p0, Lyi/a0;->g:Lyi/E;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p()Lzi/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzi/h<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lyi/a0;->y()Lyi/a0$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public final bridge synthetic r()LEi/b;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lyi/a0;->x()LEi/U;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lyi/m0;->a:Lfj/q;

    .line 2
    .line 3
    invoke-virtual {p0}, Lyi/a0;->x()LEi/U;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lyi/m0;->c(LEi/U;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final u()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lyi/a0;->k:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v0, Lkotlin/jvm/internal/c;->NO_RECEIVER:Ljava/lang/Object;

    .line 4
    .line 5
    if-eq p0, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final v()Ljava/lang/reflect/Member;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0}, Lyi/a0;->x()LEi/U;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-interface {v1}, LEi/U;->C()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    return-object v2

    .line 14
    :cond_0
    sget-object v1, Lyi/n0;->a:Ldj/b;

    .line 15
    .line 16
    invoke-virtual {p0}, Lyi/a0;->x()LEi/U;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v1}, Lyi/n0;->b(LEi/U;)Lyi/l;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    instance-of v3, v1, Lyi/l$c;

    .line 25
    .line 26
    if-eqz v3, :cond_2

    .line 27
    .line 28
    check-cast v1, Lyi/l$c;

    .line 29
    .line 30
    iget-object v3, v1, Lyi/l$c;->c:Lbj/a$c;

    .line 31
    .line 32
    iget v4, v3, Lbj/a$c;->b:I

    .line 33
    .line 34
    const/16 v5, 0x10

    .line 35
    .line 36
    and-int/2addr v4, v5

    .line 37
    if-ne v4, v5, :cond_2

    .line 38
    .line 39
    iget-object v3, v3, Lbj/a$c;->g:Lbj/a$b;

    .line 40
    .line 41
    iget v4, v3, Lbj/a$b;->b:I

    .line 42
    .line 43
    and-int/lit8 v5, v4, 0x1

    .line 44
    .line 45
    if-ne v5, v0, :cond_1

    .line 46
    .line 47
    const/4 v0, 0x2

    .line 48
    and-int/2addr v4, v0

    .line 49
    if-ne v4, v0, :cond_1

    .line 50
    .line 51
    iget v0, v3, Lbj/a$b;->c:I

    .line 52
    .line 53
    iget-object v1, v1, Lyi/l$c;->d:Laj/c;

    .line 54
    .line 55
    invoke-interface {v1, v0}, Laj/c;->c(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget v2, v3, Lbj/a$b;->d:I

    .line 60
    .line 61
    invoke-interface {v1, v2}, Laj/c;->c(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    iget-object p0, p0, Lyi/a0;->g:Lyi/E;

    .line 66
    .line 67
    invoke-virtual {p0, v0, v1}, Lyi/E;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :cond_1
    return-object v2

    .line 73
    :cond_2
    iget-object p0, p0, Lyi/a0;->l:Ljava/lang/Object;

    .line 74
    .line 75
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    check-cast p0, Ljava/lang/reflect/Field;

    .line 80
    .line 81
    return-object p0
.end method

.method public final w(Ljava/lang/reflect/Member;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const-string v0, "delegate field/method "

    .line 2
    .line 3
    const-string v1, "delegate method "

    .line 4
    .line 5
    const-string v2, "\'"

    .line 6
    .line 7
    :try_start_0
    sget-object v3, Lyi/a0;->y:Ljava/lang/Object;

    .line 8
    .line 9
    if-eq p2, v3, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0}, Lyi/a0;->x()LEi/U;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-interface {v4}, LEi/a;->O()LEi/X;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    if-eqz v4, :cond_f

    .line 21
    .line 22
    :goto_0
    invoke-virtual {p0}, Lyi/a0;->u()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lyi/a0;->x()LEi/U;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    iget-object v4, p0, Lyi/a0;->k:Ljava/lang/Object;

    .line 33
    .line 34
    invoke-static {v4, v2}, LFd/d;->c(Ljava/lang/Object;LEi/b;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move-object v2, p2

    .line 40
    :goto_1
    const/4 v4, 0x0

    .line 41
    if-eq v2, v3, :cond_2

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    move-object v2, v4

    .line 45
    :goto_2
    invoke-virtual {p0}, Lyi/a0;->u()Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_3

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_3
    move-object p2, v4

    .line 53
    :goto_3
    if-eq p2, v3, :cond_4

    .line 54
    .line 55
    goto :goto_4

    .line 56
    :cond_4
    move-object p2, v4

    .line 57
    :goto_4
    instance-of v3, p1, Ljava/lang/reflect/AccessibleObject;

    .line 58
    .line 59
    if-eqz v3, :cond_5

    .line 60
    .line 61
    move-object v3, p1

    .line 62
    check-cast v3, Ljava/lang/reflect/AccessibleObject;

    .line 63
    .line 64
    goto :goto_5

    .line 65
    :cond_5
    move-object v3, v4

    .line 66
    :goto_5
    if-eqz v3, :cond_6

    .line 67
    .line 68
    invoke-static {p0}, Lxi/a;->a(Lyi/a0;)Z

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    invoke-virtual {v3, p0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 73
    .line 74
    .line 75
    :cond_6
    if-nez p1, :cond_7

    .line 76
    .line 77
    return-object v4

    .line 78
    :cond_7
    instance-of p0, p1, Ljava/lang/reflect/Field;

    .line 79
    .line 80
    if-eqz p0, :cond_8

    .line 81
    .line 82
    check-cast p1, Ljava/lang/reflect/Field;

    .line 83
    .line 84
    invoke-virtual {p1, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    return-object p0

    .line 89
    :cond_8
    instance-of p0, p1, Ljava/lang/reflect/Method;

    .line 90
    .line 91
    if-eqz p0, :cond_e

    .line 92
    .line 93
    move-object p0, p1

    .line 94
    check-cast p0, Ljava/lang/reflect/Method;

    .line 95
    .line 96
    invoke-virtual {p0}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    array-length p0, p0
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 101
    const/4 v0, 0x0

    .line 102
    if-eqz p0, :cond_d

    .line 103
    .line 104
    const-string v3, "get(...)"

    .line 105
    .line 106
    const/4 v5, 0x1

    .line 107
    if-eq p0, v5, :cond_b

    .line 108
    .line 109
    const/4 v0, 0x2

    .line 110
    if-ne p0, v0, :cond_a

    .line 111
    .line 112
    :try_start_1
    move-object p0, p1

    .line 113
    check-cast p0, Ljava/lang/reflect/Method;

    .line 114
    .line 115
    if-nez p2, :cond_9

    .line 116
    .line 117
    check-cast p1, Ljava/lang/reflect/Method;

    .line 118
    .line 119
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    aget-object p1, p1, v5

    .line 124
    .line 125
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-static {p1}, Lyi/p0;->e(Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    :cond_9
    filled-new-array {v2, p2}, [Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {p0, v4, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    return-object p0

    .line 141
    :cond_a
    new-instance p0, Ljava/lang/AssertionError;

    .line 142
    .line 143
    new-instance p2, Ljava/lang/StringBuilder;

    .line 144
    .line 145
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    const-string p1, " should take 0, 1, or 2 parameters"

    .line 152
    .line 153
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-direct {p0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    throw p0

    .line 164
    :cond_b
    move-object p0, p1

    .line 165
    check-cast p0, Ljava/lang/reflect/Method;

    .line 166
    .line 167
    if-nez v2, :cond_c

    .line 168
    .line 169
    check-cast p1, Ljava/lang/reflect/Method;

    .line 170
    .line 171
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    aget-object p1, p1, v0

    .line 176
    .line 177
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-static {p1}, Lyi/p0;->e(Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    :cond_c
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    invoke-virtual {p0, v4, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    return-object p0

    .line 193
    :cond_d
    check-cast p1, Ljava/lang/reflect/Method;

    .line 194
    .line 195
    new-array p0, v0, [Ljava/lang/Object;

    .line 196
    .line 197
    invoke-virtual {p1, v4, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    return-object p0

    .line 202
    :cond_e
    new-instance p0, Ljava/lang/AssertionError;

    .line 203
    .line 204
    new-instance p2, Ljava/lang/StringBuilder;

    .line 205
    .line 206
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    const-string p1, " neither field nor method"

    .line 213
    .line 214
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    invoke-direct {p0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    throw p0

    .line 225
    :cond_f
    new-instance p1, Ljava/lang/RuntimeException;

    .line 226
    .line 227
    new-instance p2, Ljava/lang/StringBuilder;

    .line 228
    .line 229
    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    const-string p0, "\' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead"

    .line 236
    .line 237
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    throw p1
    :try_end_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_0

    .line 248
    :catch_0
    move-exception p0

    .line 249
    new-instance p1, Lwi/b;

    .line 250
    .line 251
    const-string p2, "Cannot obtain the delegate of a non-accessible property. Use \"isAccessible = true\" to make the property accessible"

    .line 252
    .line 253
    invoke-direct {p1, p2, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 254
    .line 255
    .line 256
    throw p1
.end method

.method public final x()LEi/U;
    .locals 1

    .line 1
    iget-object p0, p0, Lyi/a0;->x:Lyi/j0$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lyi/j0$a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "invoke(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast p0, LEi/U;

    .line 13
    .line 14
    return-object p0
.end method

.method public abstract y()Lyi/a0$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lyi/a0$b<",
            "TV;>;"
        }
    .end annotation
.end method
