.class public final Lzd/t;
.super Lxd/g;
.source "MusicApp"

# interfaces
.implements Lxd/h;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lxd/g<",
        "Ljava/util/Map<",
        "**>;>;",
        "Lxd/h;"
    }
.end annotation

.annotation runtime Lpd/a;
.end annotation


# static fields
.field public static final M:LAd/k;

.field public static final Q:Lhd/p$a;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final H:Z

.field public final L:Z

.field public final c:Lod/c;

.field public final d:Z

.field public final e:Lod/g;

.field public final f:Lod/g;

.field public final g:Lod/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Lod/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final j:Lvd/d;

.field public k:Lyd/l;

.field public final l:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final x:Ljava/lang/Object;

.field public final y:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, LAd/n;->j()LAd/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lzd/t;->M:LAd/k;

    .line 6
    .line 7
    sget-object v0, Lhd/p$a;->NON_EMPTY:Lhd/p$a;

    .line 8
    .line 9
    sput-object v0, Lzd/t;->Q:Lhd/p$a;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Ljava/util/Set;Lod/g;Lod/g;ZLvd/d;Lod/l;Lod/l;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Lod/g;",
            "Lod/g;",
            "Z",
            "Lvd/d;",
            "Lod/l<",
            "*>;",
            "Lod/l<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/util/Map;

    const/4 v1, 0x0

    invoke-direct {p0, v1, v0}, Lzd/U;-><init>(ILjava/lang/Class;)V

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    .line 2
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1

    :cond_0
    move-object p1, v0

    :cond_1
    iput-object p1, p0, Lzd/t;->l:Ljava/util/Set;

    .line 3
    iput-object p2, p0, Lzd/t;->e:Lod/g;

    .line 4
    iput-object p3, p0, Lzd/t;->f:Lod/g;

    .line 5
    iput-boolean p4, p0, Lzd/t;->d:Z

    .line 6
    iput-object p5, p0, Lzd/t;->j:Lvd/d;

    .line 7
    iput-object p6, p0, Lzd/t;->g:Lod/l;

    .line 8
    iput-object p7, p0, Lzd/t;->h:Lod/l;

    .line 9
    sget-object p1, Lyd/l$b;->a:Lyd/l$b;

    iput-object p1, p0, Lzd/t;->k:Lyd/l;

    .line 10
    iput-object v0, p0, Lzd/t;->c:Lod/c;

    .line 11
    iput-object v0, p0, Lzd/t;->x:Ljava/lang/Object;

    .line 12
    iput-boolean v1, p0, Lzd/t;->L:Z

    .line 13
    iput-object v0, p0, Lzd/t;->y:Ljava/lang/Object;

    .line 14
    iput-boolean v1, p0, Lzd/t;->H:Z

    return-void
.end method

.method public constructor <init>(Lzd/t;Ljava/lang/Object;Z)V
    .locals 2

    .line 15
    const-class v0, Ljava/util/Map;

    const/4 v1, 0x0

    invoke-direct {p0, v1, v0}, Lzd/U;-><init>(ILjava/lang/Class;)V

    .line 16
    iget-object v0, p1, Lzd/t;->l:Ljava/util/Set;

    iput-object v0, p0, Lzd/t;->l:Ljava/util/Set;

    .line 17
    iget-object v0, p1, Lzd/t;->e:Lod/g;

    iput-object v0, p0, Lzd/t;->e:Lod/g;

    .line 18
    iget-object v0, p1, Lzd/t;->f:Lod/g;

    iput-object v0, p0, Lzd/t;->f:Lod/g;

    .line 19
    iget-boolean v0, p1, Lzd/t;->d:Z

    iput-boolean v0, p0, Lzd/t;->d:Z

    .line 20
    iget-object v0, p1, Lzd/t;->j:Lvd/d;

    iput-object v0, p0, Lzd/t;->j:Lvd/d;

    .line 21
    iget-object v0, p1, Lzd/t;->g:Lod/l;

    iput-object v0, p0, Lzd/t;->g:Lod/l;

    .line 22
    iget-object v0, p1, Lzd/t;->h:Lod/l;

    iput-object v0, p0, Lzd/t;->h:Lod/l;

    .line 23
    sget-object v0, Lyd/l$b;->a:Lyd/l$b;

    iput-object v0, p0, Lzd/t;->k:Lyd/l;

    .line 24
    iget-object v0, p1, Lzd/t;->c:Lod/c;

    iput-object v0, p0, Lzd/t;->c:Lod/c;

    .line 25
    iput-object p2, p0, Lzd/t;->x:Ljava/lang/Object;

    .line 26
    iput-boolean p3, p0, Lzd/t;->L:Z

    .line 27
    iget-object p2, p1, Lzd/t;->y:Ljava/lang/Object;

    iput-object p2, p0, Lzd/t;->y:Ljava/lang/Object;

    .line 28
    iget-boolean p1, p1, Lzd/t;->H:Z

    iput-boolean p1, p0, Lzd/t;->H:Z

    return-void
.end method

.method public constructor <init>(Lzd/t;Lod/c;Lod/l;Lod/l;Ljava/util/Set;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzd/t;",
            "Lod/c;",
            "Lod/l<",
            "*>;",
            "Lod/l<",
            "*>;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 29
    const-class v0, Ljava/util/Map;

    const/4 v1, 0x0

    invoke-direct {p0, v1, v0}, Lzd/U;-><init>(ILjava/lang/Class;)V

    if-eqz p5, :cond_0

    .line 30
    invoke-interface {p5}, Ljava/util/Set;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 p5, 0x0

    :cond_1
    iput-object p5, p0, Lzd/t;->l:Ljava/util/Set;

    .line 31
    iget-object p5, p1, Lzd/t;->e:Lod/g;

    iput-object p5, p0, Lzd/t;->e:Lod/g;

    .line 32
    iget-object p5, p1, Lzd/t;->f:Lod/g;

    iput-object p5, p0, Lzd/t;->f:Lod/g;

    .line 33
    iget-boolean p5, p1, Lzd/t;->d:Z

    iput-boolean p5, p0, Lzd/t;->d:Z

    .line 34
    iget-object p5, p1, Lzd/t;->j:Lvd/d;

    iput-object p5, p0, Lzd/t;->j:Lvd/d;

    .line 35
    iput-object p3, p0, Lzd/t;->g:Lod/l;

    .line 36
    iput-object p4, p0, Lzd/t;->h:Lod/l;

    .line 37
    sget-object p3, Lyd/l$b;->a:Lyd/l$b;

    iput-object p3, p0, Lzd/t;->k:Lyd/l;

    .line 38
    iput-object p2, p0, Lzd/t;->c:Lod/c;

    .line 39
    iget-object p2, p1, Lzd/t;->x:Ljava/lang/Object;

    iput-object p2, p0, Lzd/t;->x:Ljava/lang/Object;

    .line 40
    iget-boolean p2, p1, Lzd/t;->L:Z

    iput-boolean p2, p0, Lzd/t;->L:Z

    .line 41
    iget-object p2, p1, Lzd/t;->y:Ljava/lang/Object;

    iput-object p2, p0, Lzd/t;->y:Ljava/lang/Object;

    .line 42
    iget-boolean p1, p1, Lzd/t;->H:Z

    iput-boolean p1, p0, Lzd/t;->H:Z

    return-void
.end method

.method public constructor <init>(Lzd/t;Lvd/d;Ljava/lang/Object;Z)V
    .locals 2

    .line 43
    const-class v0, Ljava/util/Map;

    const/4 v1, 0x0

    invoke-direct {p0, v1, v0}, Lzd/U;-><init>(ILjava/lang/Class;)V

    .line 44
    iget-object v0, p1, Lzd/t;->l:Ljava/util/Set;

    iput-object v0, p0, Lzd/t;->l:Ljava/util/Set;

    .line 45
    iget-object v0, p1, Lzd/t;->e:Lod/g;

    iput-object v0, p0, Lzd/t;->e:Lod/g;

    .line 46
    iget-object v0, p1, Lzd/t;->f:Lod/g;

    iput-object v0, p0, Lzd/t;->f:Lod/g;

    .line 47
    iget-boolean v0, p1, Lzd/t;->d:Z

    iput-boolean v0, p0, Lzd/t;->d:Z

    .line 48
    iput-object p2, p0, Lzd/t;->j:Lvd/d;

    .line 49
    iget-object p2, p1, Lzd/t;->g:Lod/l;

    iput-object p2, p0, Lzd/t;->g:Lod/l;

    .line 50
    iget-object p2, p1, Lzd/t;->h:Lod/l;

    iput-object p2, p0, Lzd/t;->h:Lod/l;

    .line 51
    iget-object p2, p1, Lzd/t;->k:Lyd/l;

    iput-object p2, p0, Lzd/t;->k:Lyd/l;

    .line 52
    iget-object p2, p1, Lzd/t;->c:Lod/c;

    iput-object p2, p0, Lzd/t;->c:Lod/c;

    .line 53
    iget-object p2, p1, Lzd/t;->x:Ljava/lang/Object;

    iput-object p2, p0, Lzd/t;->x:Ljava/lang/Object;

    .line 54
    iget-boolean p1, p1, Lzd/t;->L:Z

    iput-boolean p1, p0, Lzd/t;->L:Z

    .line 55
    iput-object p3, p0, Lzd/t;->y:Ljava/lang/Object;

    .line 56
    iput-boolean p4, p0, Lzd/t;->H:Z

    return-void
.end method

.method public static r(Ljava/util/Set;Lod/g;ZLvd/d;Lod/l;Lod/l;Ljava/lang/Object;)Lzd/t;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Lod/g;",
            "Z",
            "Lvd/d;",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            ")",
            "Lzd/t;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lzd/t;->M:LAd/k;

    .line 4
    .line 5
    move-object v3, p1

    .line 6
    move-object v4, v3

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Lod/g;->o1()Lod/g;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p1}, Lod/g;->l1()Lod/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    move-object v4, p1

    .line 17
    move-object v3, v0

    .line 18
    :goto_0
    const/4 p1, 0x0

    .line 19
    if-nez p2, :cond_3

    .line 20
    .line 21
    if-eqz v4, :cond_1

    .line 22
    .line 23
    iget-object p2, v4, Lod/g;->b:Ljava/lang/Class;

    .line 24
    .line 25
    invoke-virtual {p2}, Ljava/lang/Class;->getModifiers()I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    invoke-static {p2}, Ljava/lang/reflect/Modifier;->isFinal(I)Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_1

    .line 34
    .line 35
    const/4 p2, 0x1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move p2, p1

    .line 38
    :cond_2
    :goto_1
    move v5, p2

    .line 39
    goto :goto_2

    .line 40
    :cond_3
    iget-object v0, v4, Lod/g;->b:Ljava/lang/Class;

    .line 41
    .line 42
    const-class v1, Ljava/lang/Object;

    .line 43
    .line 44
    if-ne v0, v1, :cond_2

    .line 45
    .line 46
    move v5, p1

    .line 47
    :goto_2
    new-instance v1, Lzd/t;

    .line 48
    .line 49
    move-object v2, p0

    .line 50
    move-object v6, p3

    .line 51
    move-object v7, p4

    .line 52
    move-object v8, p5

    .line 53
    invoke-direct/range {v1 .. v8}, Lzd/t;-><init>(Ljava/util/Set;Lod/g;Lod/g;ZLvd/d;Lod/l;Lod/l;)V

    .line 54
    .line 55
    .line 56
    if-eqz p6, :cond_4

    .line 57
    .line 58
    const-class p0, Lzd/t;

    .line 59
    .line 60
    const-string p2, "withFilterId"

    .line 61
    .line 62
    invoke-static {p0, v1, p2}, LBd/g;->r(Ljava/lang/Class;Lzd/U;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    new-instance p0, Lzd/t;

    .line 66
    .line 67
    invoke-direct {p0, v1, p6, p1}, Lzd/t;-><init>(Lzd/t;Ljava/lang/Object;Z)V

    .line 68
    .line 69
    .line 70
    return-object p0

    .line 71
    :cond_4
    return-object v1
.end method


# virtual methods
.method public final a(Lod/w;Lod/c;)Lod/l;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lod/w;",
            "Lod/c;",
            ")",
            "Lod/l<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    iget-object v7, v0, Lod/w;->a:Lod/u;

    .line 6
    .line 7
    invoke-virtual {v7}, Lqd/f;->c()Lod/a;

    .line 8
    .line 9
    .line 10
    move-result-object v8

    .line 11
    const/4 v9, 0x0

    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    move-object v1, v9

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-interface {v3}, Lod/c;->a()Lud/g;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    :goto_0
    if-eqz v1, :cond_3

    .line 21
    .line 22
    invoke-virtual {v8, v1}, Lod/a;->l(Lde/f;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0, v1, v2}, Lod/w;->x(Lde/f;Ljava/lang/Object;)Lod/l;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-object v2, v9

    .line 34
    :goto_1
    invoke-virtual {v8, v1}, Lod/a;->c(Lde/f;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    if-eqz v4, :cond_2

    .line 39
    .line 40
    invoke-virtual {v0, v1, v4}, Lod/w;->x(Lde/f;Ljava/lang/Object;)Lod/l;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    move-object v4, v9

    .line 46
    goto :goto_2

    .line 47
    :cond_3
    move-object v2, v9

    .line 48
    move-object v4, v2

    .line 49
    :goto_2
    if-nez v4, :cond_4

    .line 50
    .line 51
    iget-object v4, p0, Lzd/t;->h:Lod/l;

    .line 52
    .line 53
    :cond_4
    invoke-static {v0, v3, v4}, Lzd/U;->j(Lod/w;Lod/c;Lod/l;)Lod/l;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    iget-object v10, p0, Lzd/t;->f:Lod/g;

    .line 58
    .line 59
    if-nez v4, :cond_5

    .line 60
    .line 61
    iget-boolean v5, p0, Lzd/t;->d:Z

    .line 62
    .line 63
    if-eqz v5, :cond_5

    .line 64
    .line 65
    invoke-virtual {v10}, Lod/g;->y1()Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    if-nez v5, :cond_5

    .line 70
    .line 71
    invoke-virtual {v0, v10, v3}, Lod/w;->n(Lod/g;Lod/c;)Lod/l;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    :cond_5
    move-object v5, v4

    .line 76
    if-nez v2, :cond_6

    .line 77
    .line 78
    iget-object v2, p0, Lzd/t;->g:Lod/l;

    .line 79
    .line 80
    :cond_6
    if-nez v2, :cond_7

    .line 81
    .line 82
    iget-object v2, p0, Lzd/t;->e:Lod/g;

    .line 83
    .line 84
    invoke-virtual {v0, v2, v3}, Lod/w;->i(Lod/g;Lod/c;)Lod/l;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    :goto_3
    move-object v4, v2

    .line 89
    goto :goto_4

    .line 90
    :cond_7
    invoke-virtual {v0, v2, v3}, Lod/w;->r(Lod/l;Lod/c;)Lod/l;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    goto :goto_3

    .line 95
    :goto_4
    const/4 v11, 0x0

    .line 96
    const/4 v12, 0x1

    .line 97
    if-eqz v1, :cond_8

    .line 98
    .line 99
    move v2, v12

    .line 100
    goto :goto_5

    .line 101
    :cond_8
    move v2, v11

    .line 102
    :goto_5
    iget-object v6, p0, Lzd/t;->l:Ljava/util/Set;

    .line 103
    .line 104
    if-eqz v2, :cond_c

    .line 105
    .line 106
    invoke-virtual {v8, v1}, Lod/a;->x(Lde/f;)Lhd/n$a;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    if-eqz v2, :cond_b

    .line 111
    .line 112
    iget-boolean v13, v2, Lhd/n$a;->c:Z

    .line 113
    .line 114
    if-eqz v13, :cond_9

    .line 115
    .line 116
    sget-object v2, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_9
    iget-object v2, v2, Lhd/n$a;->a:Ljava/util/Set;

    .line 120
    .line 121
    :goto_6
    if-eqz v2, :cond_b

    .line 122
    .line 123
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 124
    .line 125
    .line 126
    move-result v13

    .line 127
    if-nez v13, :cond_b

    .line 128
    .line 129
    if-nez v6, :cond_a

    .line 130
    .line 131
    new-instance v6, Ljava/util/HashSet;

    .line 132
    .line 133
    invoke-direct {v6}, Ljava/util/HashSet;-><init>()V

    .line 134
    .line 135
    .line 136
    goto :goto_7

    .line 137
    :cond_a
    new-instance v13, Ljava/util/HashSet;

    .line 138
    .line 139
    invoke-direct {v13, v6}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 140
    .line 141
    .line 142
    move-object v6, v13

    .line 143
    :goto_7
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 148
    .line 149
    .line 150
    move-result v13

    .line 151
    if-eqz v13, :cond_b

    .line 152
    .line 153
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v13

    .line 157
    check-cast v13, Ljava/lang/String;

    .line 158
    .line 159
    invoke-interface {v6, v13}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    goto :goto_8

    .line 163
    :cond_b
    invoke-virtual {v8, v1}, Lod/a;->G(Lde/f;)Ljava/lang/Boolean;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 168
    .line 169
    invoke-virtual {v2, v1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    goto :goto_9

    .line 174
    :cond_c
    move v1, v11

    .line 175
    :goto_9
    const-class v2, Ljava/util/Map;

    .line 176
    .line 177
    invoke-static {v0, v3, v2}, Lzd/U;->k(Lod/w;Lod/c;Ljava/lang/Class;)Lhd/i$d;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    if-eqz v2, :cond_d

    .line 182
    .line 183
    sget-object v13, Lhd/i$a;->WRITE_SORTED_MAP_ENTRIES:Lhd/i$a;

    .line 184
    .line 185
    invoke-virtual {v2, v13}, Lhd/i$d;->b(Lhd/i$a;)Ljava/lang/Boolean;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    if-eqz v2, :cond_d

    .line 190
    .line 191
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    :cond_d
    move v13, v1

    .line 196
    const-class v14, Lzd/t;

    .line 197
    .line 198
    const-string v1, "withResolved"

    .line 199
    .line 200
    invoke-static {v14, p0, v1}, LBd/g;->r(Ljava/lang/Class;Lzd/U;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    new-instance v1, Lzd/t;

    .line 204
    .line 205
    move-object v2, p0

    .line 206
    invoke-direct/range {v1 .. v6}, Lzd/t;-><init>(Lzd/t;Lod/c;Lod/l;Lod/l;Ljava/util/Set;)V

    .line 207
    .line 208
    .line 209
    iget-boolean v4, v1, Lzd/t;->L:Z

    .line 210
    .line 211
    if-eq v13, v4, :cond_e

    .line 212
    .line 213
    new-instance v4, Lzd/t;

    .line 214
    .line 215
    iget-object p0, p0, Lzd/t;->x:Ljava/lang/Object;

    .line 216
    .line 217
    invoke-direct {v4, v1, p0, v13}, Lzd/t;-><init>(Lzd/t;Ljava/lang/Object;Z)V

    .line 218
    .line 219
    .line 220
    move-object v1, v4

    .line 221
    :cond_e
    if-eqz v3, :cond_17

    .line 222
    .line 223
    invoke-interface {v3}, Lod/c;->a()Lud/g;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    if-eqz p0, :cond_10

    .line 228
    .line 229
    invoke-virtual {v8, p0}, Lod/a;->g(Lde/f;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    if-eqz p0, :cond_10

    .line 234
    .line 235
    iget-object v2, v1, Lzd/t;->x:Ljava/lang/Object;

    .line 236
    .line 237
    if-ne v2, p0, :cond_f

    .line 238
    .line 239
    goto :goto_a

    .line 240
    :cond_f
    const-string v2, "withFilterId"

    .line 241
    .line 242
    invoke-static {v14, v1, v2}, LBd/g;->r(Ljava/lang/Class;Lzd/U;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    new-instance v2, Lzd/t;

    .line 246
    .line 247
    iget-boolean v4, v1, Lzd/t;->L:Z

    .line 248
    .line 249
    invoke-direct {v2, v1, p0, v4}, Lzd/t;-><init>(Lzd/t;Ljava/lang/Object;Z)V

    .line 250
    .line 251
    .line 252
    move-object v1, v2

    .line 253
    :cond_10
    :goto_a
    invoke-interface {v3, v7, v9}, Lod/c;->c(Lqd/f;Ljava/lang/Class;)Lhd/p$b;

    .line 254
    .line 255
    .line 256
    move-result-object p0

    .line 257
    if-eqz p0, :cond_17

    .line 258
    .line 259
    sget-object v2, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 260
    .line 261
    iget-object v3, p0, Lhd/p$b;->b:Lhd/p$a;

    .line 262
    .line 263
    if-eq v3, v2, :cond_17

    .line 264
    .line 265
    sget-object v2, Lzd/t$a;->a:[I

    .line 266
    .line 267
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 268
    .line 269
    .line 270
    move-result v3

    .line 271
    aget v2, v2, v3

    .line 272
    .line 273
    if-eq v2, v12, :cond_16

    .line 274
    .line 275
    const/4 v3, 0x2

    .line 276
    sget-object v4, Lzd/t;->Q:Lhd/p$a;

    .line 277
    .line 278
    if-eq v2, v3, :cond_15

    .line 279
    .line 280
    const/4 v3, 0x3

    .line 281
    if-eq v2, v3, :cond_14

    .line 282
    .line 283
    const/4 v3, 0x4

    .line 284
    if-eq v2, v3, :cond_12

    .line 285
    .line 286
    const/4 p0, 0x5

    .line 287
    if-eq v2, p0, :cond_11

    .line 288
    .line 289
    goto :goto_d

    .line 290
    :cond_11
    :goto_b
    move v11, v12

    .line 291
    goto :goto_d

    .line 292
    :cond_12
    iget-object p0, p0, Lhd/p$b;->d:Ljava/lang/Class;

    .line 293
    .line 294
    invoke-virtual {v0, p0}, Lod/w;->s(Ljava/lang/Class;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v9

    .line 298
    if-nez v9, :cond_13

    .line 299
    .line 300
    goto :goto_b

    .line 301
    :cond_13
    invoke-virtual {v0, v9}, Lod/w;->t(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v11

    .line 305
    goto :goto_d

    .line 306
    :cond_14
    :goto_c
    move-object v9, v4

    .line 307
    goto :goto_b

    .line 308
    :cond_15
    invoke-virtual {v10}, Lde/f;->Y0()Z

    .line 309
    .line 310
    .line 311
    move-result p0

    .line 312
    if-eqz p0, :cond_11

    .line 313
    .line 314
    goto :goto_c

    .line 315
    :cond_16
    invoke-static {v10}, LBd/e;->a(Lod/g;)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v9

    .line 319
    if-eqz v9, :cond_11

    .line 320
    .line 321
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 322
    .line 323
    .line 324
    move-result-object p0

    .line 325
    invoke-virtual {p0}, Ljava/lang/Class;->isArray()Z

    .line 326
    .line 327
    .line 328
    move-result p0

    .line 329
    if-eqz p0, :cond_11

    .line 330
    .line 331
    invoke-static {v9}, LBd/c;->j(Ljava/lang/Object;)LBd/b;

    .line 332
    .line 333
    .line 334
    move-result-object v9

    .line 335
    goto :goto_b

    .line 336
    :goto_d
    invoke-virtual {v1, v9, v11}, Lzd/t;->w(Ljava/lang/Object;Z)Lzd/t;

    .line 337
    .line 338
    .line 339
    move-result-object p0

    .line 340
    return-object p0

    .line 341
    :cond_17
    return-object v1
.end method

.method public final d(Ljava/lang/Object;Lod/w;)Z
    .locals 8

    .line 1
    check-cast p1, Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto/16 :goto_4

    .line 11
    .line 12
    :cond_0
    iget-boolean v0, p0, Lzd/t;->H:Z

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    iget-object v3, p0, Lzd/t;->y:Ljava/lang/Object;

    .line 16
    .line 17
    if-nez v3, :cond_1

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    goto/16 :goto_3

    .line 22
    .line 23
    :cond_1
    sget-object v4, Lzd/t;->Q:Lhd/p$a;

    .line 24
    .line 25
    if-ne v4, v3, :cond_2

    .line 26
    .line 27
    move v4, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_2
    move v4, v2

    .line 30
    :goto_0
    iget-object v5, p0, Lzd/t;->h:Lod/l;

    .line 31
    .line 32
    if-eqz v5, :cond_6

    .line 33
    .line 34
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    :cond_3
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    if-eqz v6, :cond_b

    .line 47
    .line 48
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    if-nez v6, :cond_4

    .line 53
    .line 54
    if-eqz v0, :cond_a

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_4
    if-eqz v4, :cond_5

    .line 58
    .line 59
    invoke-virtual {v5, v6, p2}, Lod/l;->d(Ljava/lang/Object;Lod/w;)Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    if-nez v6, :cond_3

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_5
    if-eqz v3, :cond_a

    .line 67
    .line 68
    invoke-virtual {v3, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    if-nez v6, :cond_3

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_6
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    :cond_7
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_b

    .line 88
    .line 89
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    if-nez v6, :cond_8

    .line 94
    .line 95
    if-eqz v0, :cond_a

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_8
    :try_start_0
    invoke-virtual {p0, v6, p2}, Lzd/t;->p(Ljava/lang/Object;Lod/w;)Lod/l;

    .line 99
    .line 100
    .line 101
    move-result-object v7
    :try_end_0
    .catch Lod/i; {:try_start_0 .. :try_end_0} :catch_0

    .line 102
    if-eqz v4, :cond_9

    .line 103
    .line 104
    invoke-virtual {v7, v6, p2}, Lod/l;->d(Ljava/lang/Object;Lod/w;)Z

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    if-nez v6, :cond_7

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_9
    if-eqz v3, :cond_a

    .line 112
    .line 113
    invoke-virtual {v3, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v6

    .line 117
    if-nez v6, :cond_7

    .line 118
    .line 119
    :catch_0
    :cond_a
    :goto_3
    return v2

    .line 120
    :cond_b
    :goto_4
    return v1
.end method

.method public final f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/Map;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/f;->l0(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_6

    .line 11
    .line 12
    iget-boolean v0, p0, Lzd/t;->L:Z

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    sget-object v0, Lod/v;->ORDER_MAP_ENTRIES_BY_KEYS:Lod/v;

    .line 17
    .line 18
    iget-object v1, p3, Lod/w;->a:Lod/u;

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Lod/u;->j(Lod/v;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lzd/t;->q(Ljava/util/Map;Lcom/fasterxml/jackson/core/f;Lod/w;)Ljava/util/SortedMap;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :cond_1
    iget-object v0, p0, Lzd/t;->x:Ljava/lang/Object;

    .line 31
    .line 32
    if-nez v0, :cond_5

    .line 33
    .line 34
    iget-object v0, p0, Lzd/t;->y:Ljava/lang/Object;

    .line 35
    .line 36
    if-nez v0, :cond_4

    .line 37
    .line 38
    iget-boolean v1, p0, Lzd/t;->H:Z

    .line 39
    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    iget-object v0, p0, Lzd/t;->h:Lod/l;

    .line 44
    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    invoke-virtual {p0, p1, p2, p3, v0}, Lzd/t;->t(Ljava/util/Map;Lcom/fasterxml/jackson/core/f;Lod/w;Lod/l;)V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    invoke-virtual {p0, p1, p2, p3}, Lzd/t;->s(Ljava/util/Map;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_4
    :goto_0
    invoke-virtual {p0, p1, p2, p3, v0}, Lzd/t;->u(Ljava/util/Map;Lcom/fasterxml/jackson/core/f;Lod/w;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_5
    invoke-virtual {p0, v0, p3}, Lzd/U;->l(Ljava/lang/Object;Lod/w;)V

    .line 60
    .line 61
    .line 62
    const/4 p0, 0x0

    .line 63
    throw p0

    .line 64
    :cond_6
    :goto_1
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/f;->m()V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public final g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/Map;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/f;->h(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/fasterxml/jackson/core/k;->START_OBJECT:Lcom/fasterxml/jackson/core/k;

    .line 7
    .line 8
    invoke-virtual {p4, p1, v0}, Lvd/d;->d(Ljava/lang/Object;Lcom/fasterxml/jackson/core/k;)Lmd/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p4, p2, v0}, Lvd/d;->e(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_6

    .line 21
    .line 22
    iget-boolean v1, p0, Lzd/t;->L:Z

    .line 23
    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    sget-object v1, Lod/v;->ORDER_MAP_ENTRIES_BY_KEYS:Lod/v;

    .line 27
    .line 28
    iget-object v2, p3, Lod/w;->a:Lod/u;

    .line 29
    .line 30
    invoke-virtual {v2, v1}, Lod/u;->j(Lod/v;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lzd/t;->q(Ljava/util/Map;Lcom/fasterxml/jackson/core/f;Lod/w;)Ljava/util/SortedMap;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    :cond_1
    iget-object v1, p0, Lzd/t;->x:Ljava/lang/Object;

    .line 41
    .line 42
    if-nez v1, :cond_5

    .line 43
    .line 44
    iget-object v1, p0, Lzd/t;->y:Ljava/lang/Object;

    .line 45
    .line 46
    if-nez v1, :cond_4

    .line 47
    .line 48
    iget-boolean v2, p0, Lzd/t;->H:Z

    .line 49
    .line 50
    if-eqz v2, :cond_2

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    iget-object v1, p0, Lzd/t;->h:Lod/l;

    .line 54
    .line 55
    if-eqz v1, :cond_3

    .line 56
    .line 57
    invoke-virtual {p0, p1, p2, p3, v1}, Lzd/t;->t(Ljava/util/Map;Lcom/fasterxml/jackson/core/f;Lod/w;Lod/l;)V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    invoke-virtual {p0, p1, p2, p3}, Lzd/t;->s(Ljava/util/Map;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_4
    :goto_0
    invoke-virtual {p0, p1, p2, p3, v1}, Lzd/t;->u(Ljava/util/Map;Lcom/fasterxml/jackson/core/f;Lod/w;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_5
    invoke-virtual {p0, v1, p3}, Lzd/U;->l(Ljava/lang/Object;Lod/w;)V

    .line 70
    .line 71
    .line 72
    const/4 p0, 0x0

    .line 73
    throw p0

    .line 74
    :cond_6
    :goto_1
    invoke-virtual {p4, p2, v0}, Lvd/d;->f(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final o(Lvd/d;)Lxd/g;
    .locals 3

    .line 1
    iget-object v0, p0, Lzd/t;->j:Lvd/d;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-class v0, Lzd/t;

    .line 7
    .line 8
    const-string v1, "_withValueTypeSerializer"

    .line 9
    .line 10
    invoke-static {v0, p0, v1}, LBd/g;->r(Ljava/lang/Class;Lzd/U;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance v0, Lzd/t;

    .line 14
    .line 15
    iget-object v1, p0, Lzd/t;->y:Ljava/lang/Object;

    .line 16
    .line 17
    iget-boolean v2, p0, Lzd/t;->H:Z

    .line 18
    .line 19
    invoke-direct {v0, p0, p1, v1, v2}, Lzd/t;-><init>(Lzd/t;Lvd/d;Ljava/lang/Object;Z)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public final p(Ljava/lang/Object;Lod/w;)Lod/l;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lzd/t;->k:Lyd/l;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lyd/l;->c(Ljava/lang/Class;)Lod/l;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v0, p0, Lzd/t;->f:Lod/g;

    .line 15
    .line 16
    invoke-virtual {v0}, Lod/g;->t1()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget-object v2, p0, Lzd/t;->c:Lod/c;

    .line 21
    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    iget-object v1, p0, Lzd/t;->k:Lyd/l;

    .line 25
    .line 26
    invoke-virtual {p2, p1, v0}, Lod/d;->a(Ljava/lang/Class;Lod/g;)Lod/g;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {v1, p1, p2, v2}, Lyd/l;->a(Lod/g;Lod/w;Lod/c;)Lyd/l$d;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object p2, p1, Lyd/l$d;->b:Lyd/l;

    .line 35
    .line 36
    if-eq v1, p2, :cond_1

    .line 37
    .line 38
    iput-object p2, p0, Lzd/t;->k:Lyd/l;

    .line 39
    .line 40
    :cond_1
    iget-object p0, p1, Lyd/l$d;->a:Lod/l;

    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_2
    iget-object v0, p0, Lzd/t;->k:Lyd/l;

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p2, p1, v2}, Lod/w;->m(Ljava/lang/Class;Lod/c;)Lod/l;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {v0, p1, p2}, Lyd/l;->b(Ljava/lang/Class;Lod/l;)Lyd/l;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-eq v0, p1, :cond_3

    .line 57
    .line 58
    iput-object p1, p0, Lzd/t;->k:Lyd/l;

    .line 59
    .line 60
    :cond_3
    return-object p2
.end method

.method public final q(Ljava/util/Map;Lcom/fasterxml/jackson/core/f;Lod/w;)Ljava/util/SortedMap;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    instance-of v0, p1, Ljava/util/SortedMap;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/util/SortedMap;

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    instance-of v0, p1, Ljava/util/HashMap;

    .line 9
    .line 10
    if-eqz v0, :cond_7

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_7

    .line 18
    .line 19
    new-instance v1, Ljava/util/TreeMap;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/util/TreeMap;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_6

    .line 37
    .line 38
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Ljava/util/Map$Entry;

    .line 43
    .line 44
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    if-nez v3, :cond_5

    .line 49
    .line 50
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    iget-object v3, p3, Lod/w;->g:Lyd/c;

    .line 55
    .line 56
    if-nez v2, :cond_1

    .line 57
    .line 58
    iget-boolean v4, p0, Lzd/t;->H:Z

    .line 59
    .line 60
    if-eqz v4, :cond_4

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    iget-object v4, p0, Lzd/t;->h:Lod/l;

    .line 64
    .line 65
    if-nez v4, :cond_2

    .line 66
    .line 67
    invoke-virtual {p0, v2, p3}, Lzd/t;->p(Ljava/lang/Object;Lod/w;)Lod/l;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    :cond_2
    sget-object v5, Lzd/t;->Q:Lhd/p$a;

    .line 72
    .line 73
    iget-object v6, p0, Lzd/t;->y:Ljava/lang/Object;

    .line 74
    .line 75
    if-ne v6, v5, :cond_3

    .line 76
    .line 77
    invoke-virtual {v4, v2, p3}, Lod/l;->d(Ljava/lang/Object;Lod/w;)Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-eqz v4, :cond_4

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    if-eqz v6, :cond_4

    .line 85
    .line 86
    invoke-virtual {v6, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-eqz v4, :cond_4

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    :try_start_0
    invoke-virtual {v3, v0, p2, p3}, Lyd/c;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 94
    .line 95
    .line 96
    throw v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 97
    :catch_0
    move-exception p0

    .line 98
    const-string p1, ""

    .line 99
    .line 100
    invoke-static {p3, p0, v2, p1}, Lzd/U;->n(Lod/w;Ljava/lang/Exception;Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw v0

    .line 104
    :cond_5
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v1, v3, v2}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_6
    return-object v1

    .line 113
    :cond_7
    new-instance p0, Ljava/util/TreeMap;

    .line 114
    .line 115
    invoke-direct {p0, p1}, Ljava/util/TreeMap;-><init>(Ljava/util/Map;)V

    .line 116
    .line 117
    .line 118
    return-object p0
.end method

.method public final s(Ljava/util/Map;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;",
            "Lcom/fasterxml/jackson/core/f;",
            "Lod/w;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lzd/t;->j:Lvd/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, p1, p2, p3, v1}, Lzd/t;->v(Ljava/util/Map;Lcom/fasterxml/jackson/core/f;Lod/w;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lzd/t;->g:Lod/l;

    .line 11
    .line 12
    :try_start_0
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 20
    move-object v3, v1

    .line 21
    :goto_0
    :try_start_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-eqz v4, :cond_5

    .line 26
    .line 27
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    check-cast v4, Ljava/util/Map$Entry;

    .line 32
    .line 33
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 41
    if-eqz v3, :cond_4

    .line 42
    .line 43
    iget-object v4, p0, Lzd/t;->l:Ljava/util/Set;

    .line 44
    .line 45
    if-eqz v4, :cond_1

    .line 46
    .line 47
    :try_start_2
    invoke-interface {v4, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catch_0
    move-exception p0

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    invoke-virtual {v0, v3, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 57
    .line 58
    .line 59
    if-nez v5, :cond_2

    .line 60
    .line 61
    invoke-virtual {p3, p2}, Lod/w;->h(Lcom/fasterxml/jackson/core/f;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    iget-object v4, p0, Lzd/t;->h:Lod/l;

    .line 66
    .line 67
    if-nez v4, :cond_3

    .line 68
    .line 69
    invoke-virtual {p0, v5, p3}, Lzd/t;->p(Ljava/lang/Object;Lod/w;)Lod/l;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    :cond_3
    invoke-virtual {v4, v5, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_4
    iget-object p0, p3, Lod/w;->g:Lyd/c;

    .line 78
    .line 79
    invoke-virtual {p0, v1, p2, p3}, Lyd/c;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 80
    .line 81
    .line 82
    throw v1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 83
    :cond_5
    return-void

    .line 84
    :catch_1
    move-exception p0

    .line 85
    move-object v3, v1

    .line 86
    :goto_1
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-static {p3, p0, p1, p2}, Lzd/U;->n(Lod/w;Ljava/lang/Exception;Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    throw v1
.end method

.method public final t(Ljava/util/Map;Lcom/fasterxml/jackson/core/f;Lod/w;Lod/l;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;",
            "Lcom/fasterxml/jackson/core/f;",
            "Lod/w;",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_4

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/util/Map$Entry;

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget-object v3, p0, Lzd/t;->l:Ljava/util/Set;

    .line 26
    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    invoke-interface {v3, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v3, 0x0

    .line 37
    if-eqz v2, :cond_3

    .line 38
    .line 39
    iget-object v4, p0, Lzd/t;->g:Lod/l;

    .line 40
    .line 41
    invoke-virtual {v4, v2, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 42
    .line 43
    .line 44
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-nez v1, :cond_1

    .line 49
    .line 50
    invoke-virtual {p3, p2}, Lod/w;->h(Lcom/fasterxml/jackson/core/f;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    iget-object v4, p0, Lzd/t;->j:Lvd/d;

    .line 55
    .line 56
    if-nez v4, :cond_2

    .line 57
    .line 58
    :try_start_0
    invoke-virtual {p4, v1, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catch_0
    move-exception p0

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    invoke-virtual {p4, v1, p2, p3, v4}, Lod/l;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :goto_1
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-static {p3, p0, p1, p2}, Lzd/U;->n(Lod/w;Ljava/lang/Exception;Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw v3

    .line 76
    :cond_3
    iget-object p0, p3, Lod/w;->g:Lyd/c;

    .line 77
    .line 78
    invoke-virtual {p0, v3, p2, p3}, Lyd/c;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 79
    .line 80
    .line 81
    throw v3

    .line 82
    :cond_4
    return-void
.end method

.method public final u(Ljava/util/Map;Lcom/fasterxml/jackson/core/f;Lod/w;Ljava/lang/Object;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;",
            "Lcom/fasterxml/jackson/core/f;",
            "Lod/w;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lzd/t;->j:Lvd/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, Lzd/t;->v(Ljava/util/Map;Lcom/fasterxml/jackson/core/f;Lod/w;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    sget-object v0, Lzd/t;->Q:Lhd/p$a;

    .line 10
    .line 11
    if-ne v0, p4, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 v0, 0x0

    .line 16
    :goto_0
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_9

    .line 29
    .line 30
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Ljava/util/Map$Entry;

    .line 35
    .line 36
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    if-nez v3, :cond_2

    .line 41
    .line 42
    iget-object v4, p3, Lod/w;->g:Lyd/c;

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    iget-object v4, p0, Lzd/t;->l:Ljava/util/Set;

    .line 46
    .line 47
    if-eqz v4, :cond_3

    .line 48
    .line 49
    invoke-interface {v4, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-eqz v4, :cond_3

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    iget-object v4, p0, Lzd/t;->g:Lod/l;

    .line 57
    .line 58
    :goto_2
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    if-nez v2, :cond_5

    .line 63
    .line 64
    iget-boolean v5, p0, Lzd/t;->H:Z

    .line 65
    .line 66
    if-eqz v5, :cond_4

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_4
    iget-object v5, p3, Lod/w;->f:Lzd/u;

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_5
    iget-object v5, p0, Lzd/t;->h:Lod/l;

    .line 73
    .line 74
    if-nez v5, :cond_6

    .line 75
    .line 76
    invoke-virtual {p0, v2, p3}, Lzd/t;->p(Ljava/lang/Object;Lod/w;)Lod/l;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    :cond_6
    if-eqz v0, :cond_7

    .line 81
    .line 82
    invoke-virtual {v5, v2, p3}, Lod/l;->d(Ljava/lang/Object;Lod/w;)Z

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    if-eqz v6, :cond_8

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_7
    if-eqz p4, :cond_8

    .line 90
    .line 91
    invoke-virtual {p4, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    if-eqz v6, :cond_8

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_8
    :goto_3
    :try_start_0
    invoke-virtual {v4, v3, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v5, v2, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :catch_0
    move-exception p0

    .line 106
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    invoke-static {p3, p0, p1, p2}, Lzd/U;->n(Lod/w;Ljava/lang/Exception;Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    const/4 p0, 0x0

    .line 114
    throw p0

    .line 115
    :cond_9
    return-void
.end method

.method public final v(Ljava/util/Map;Lcom/fasterxml/jackson/core/f;Lod/w;Ljava/lang/Object;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;",
            "Lcom/fasterxml/jackson/core/f;",
            "Lod/w;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lzd/t;->Q:Lhd/p$a;

    .line 2
    .line 3
    if-ne v0, p4, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_8

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Ljava/util/Map$Entry;

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    if-nez v3, :cond_1

    .line 33
    .line 34
    iget-object v4, p3, Lod/w;->g:Lyd/c;

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_1
    iget-object v4, p0, Lzd/t;->l:Ljava/util/Set;

    .line 38
    .line 39
    if-eqz v4, :cond_2

    .line 40
    .line 41
    invoke-interface {v4, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_2

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    iget-object v4, p0, Lzd/t;->g:Lod/l;

    .line 49
    .line 50
    :goto_2
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    if-nez v2, :cond_4

    .line 55
    .line 56
    iget-boolean v5, p0, Lzd/t;->H:Z

    .line 57
    .line 58
    if-eqz v5, :cond_3

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    iget-object v5, p3, Lod/w;->f:Lzd/u;

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    iget-object v5, p0, Lzd/t;->h:Lod/l;

    .line 65
    .line 66
    if-nez v5, :cond_5

    .line 67
    .line 68
    invoke-virtual {p0, v2, p3}, Lzd/t;->p(Ljava/lang/Object;Lod/w;)Lod/l;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    :cond_5
    if-eqz v0, :cond_6

    .line 73
    .line 74
    invoke-virtual {v5, v2, p3}, Lod/l;->d(Ljava/lang/Object;Lod/w;)Z

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    if-eqz v6, :cond_7

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_6
    if-eqz p4, :cond_7

    .line 82
    .line 83
    invoke-virtual {p4, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_7

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_7
    :goto_3
    invoke-virtual {v4, v3, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 91
    .line 92
    .line 93
    :try_start_0
    iget-object v4, p0, Lzd/t;->j:Lvd/d;

    .line 94
    .line 95
    invoke-virtual {v5, v2, p2, p3, v4}, Lod/l;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :catch_0
    move-exception p0

    .line 100
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    invoke-static {p3, p0, p1, p2}, Lzd/U;->n(Lod/w;Ljava/lang/Exception;Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    const/4 p0, 0x0

    .line 108
    throw p0

    .line 109
    :cond_8
    return-void
.end method

.method public final w(Ljava/lang/Object;Z)Lzd/t;
    .locals 2

    .line 1
    iget-object v0, p0, Lzd/t;->y:Ljava/lang/Object;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lzd/t;->H:Z

    .line 6
    .line 7
    if-ne p2, v0, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const-class v0, Lzd/t;

    .line 11
    .line 12
    const-string v1, "withContentInclusion"

    .line 13
    .line 14
    invoke-static {v0, p0, v1}, LBd/g;->r(Ljava/lang/Class;Lzd/U;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Lzd/t;

    .line 18
    .line 19
    iget-object v1, p0, Lzd/t;->j:Lvd/d;

    .line 20
    .line 21
    invoke-direct {v0, p0, v1, p1, p2}, Lzd/t;-><init>(Lzd/t;Lvd/d;Ljava/lang/Object;Z)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method
