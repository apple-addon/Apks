.class public final LYi/g;
.super Lej/h;
.source "MusicApp"

# interfaces
.implements Lej/q;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LYi/g$b;,
        LYi/g$c;
    }
.end annotation


# static fields
.field public static final x:LYi/g;

.field public static final y:LYi/g$a;


# instance fields
.field public final a:Lej/c;

.field public b:I

.field public c:I

.field public d:I

.field public e:LYi/g$c;

.field public f:LYi/p;

.field public g:I

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LYi/g;",
            ">;"
        }
    .end annotation
.end field

.field public j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LYi/g;",
            ">;"
        }
    .end annotation
.end field

.field public k:B

.field public l:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LYi/g$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LYi/g;->y:LYi/g$a;

    .line 7
    .line 8
    new-instance v0, LYi/g;

    .line 9
    .line 10
    invoke-direct {v0}, LYi/g;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LYi/g;->x:LYi/g;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    iput v1, v0, LYi/g;->c:I

    .line 17
    .line 18
    iput v1, v0, LYi/g;->d:I

    .line 19
    .line 20
    sget-object v2, LYi/g$c;->TRUE:LYi/g$c;

    .line 21
    .line 22
    iput-object v2, v0, LYi/g;->e:LYi/g$c;

    .line 23
    .line 24
    sget-object v2, LYi/p;->V:LYi/p;

    .line 25
    .line 26
    iput-object v2, v0, LYi/g;->f:LYi/p;

    .line 27
    .line 28
    iput v1, v0, LYi/g;->g:I

    .line 29
    .line 30
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 31
    .line 32
    iput-object v1, v0, LYi/g;->h:Ljava/util/List;

    .line 33
    .line 34
    iput-object v1, v0, LYi/g;->j:Ljava/util/List;

    .line 35
    .line 36
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 6
    invoke-direct {p0}, Lej/h;-><init>()V

    const/4 v0, -0x1

    .line 7
    iput-byte v0, p0, LYi/g;->k:B

    .line 8
    iput v0, p0, LYi/g;->l:I

    .line 9
    sget-object v0, Lej/c;->a:Lej/o;

    iput-object v0, p0, LYi/g;->a:Lej/c;

    return-void
.end method

.method public constructor <init>(LYi/g$b;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lej/a;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, LYi/g;->k:B

    .line 3
    iput v0, p0, LYi/g;->l:I

    .line 4
    iget-object p1, p1, Lej/h$b;->a:Lej/c;

    .line 5
    iput-object p1, p0, LYi/g;->a:Lej/c;

    return-void
.end method

.method public constructor <init>(Lej/d;Lej/f;)V
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lej/j;
        }
    .end annotation

    .line 10
    invoke-direct {p0}, Lej/h;-><init>()V

    const/4 v0, -0x1

    .line 11
    iput-byte v0, p0, LYi/g;->k:B

    .line 12
    iput v0, p0, LYi/g;->l:I

    const/4 v0, 0x0

    .line 13
    iput v0, p0, LYi/g;->c:I

    .line 14
    iput v0, p0, LYi/g;->d:I

    .line 15
    sget-object v1, LYi/g$c;->TRUE:LYi/g$c;

    iput-object v1, p0, LYi/g;->e:LYi/g$c;

    .line 16
    sget-object v1, LYi/p;->V:LYi/p;

    .line 17
    iput-object v1, p0, LYi/g;->f:LYi/p;

    .line 18
    iput v0, p0, LYi/g;->g:I

    .line 19
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, p0, LYi/g;->h:Ljava/util/List;

    .line 20
    iput-object v1, p0, LYi/g;->j:Ljava/util/List;

    .line 21
    new-instance v1, Lej/c$b;

    invoke-direct {v1}, Lej/c$b;-><init>()V

    const/4 v2, 0x1

    .line 22
    invoke-static {v1, v2}, Lej/e;->j(Ljava/io/OutputStream;I)Lej/e;

    move-result-object v3

    move v4, v0

    :cond_0
    :goto_0
    const/16 v5, 0x40

    const/16 v6, 0x20

    if-nez v0, :cond_13

    .line 23
    :try_start_0
    invoke-virtual {p1}, Lej/d;->n()I

    move-result v7
    :try_end_0
    .catch Lej/j; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v7, :cond_1

    const/16 v8, 0x8

    if-eq v7, v8, :cond_10

    const/4 v9, 0x2

    const/16 v10, 0x10

    if-eq v7, v10, :cond_f

    const/16 v11, 0x18

    const/4 v12, 0x0

    if-eq v7, v11, :cond_a

    const/16 v9, 0x22

    if-eq v7, v9, :cond_7

    const/16 v8, 0x28

    if-eq v7, v8, :cond_6

    .line 24
    sget-object v8, LYi/g;->y:LYi/g$a;

    const/16 v9, 0x32

    if-eq v7, v9, :cond_4

    const/16 v9, 0x3a

    if-eq v7, v9, :cond_2

    .line 25
    :try_start_1
    invoke-virtual {p1, v7, v3}, Lej/d;->q(ILej/e;)Z

    move-result v5

    if-nez v5, :cond_0

    :cond_1
    move v0, v2

    goto :goto_0

    :cond_2
    and-int/lit8 v7, v4, 0x40

    if-eq v7, v5, :cond_3

    .line 26
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    iput-object v7, p0, LYi/g;->j:Ljava/util/List;

    or-int/lit8 v4, v4, 0x40

    goto :goto_1

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    :catch_0
    move-exception p1

    goto/16 :goto_3

    :catch_1
    move-exception p1

    goto/16 :goto_4

    .line 27
    :cond_3
    :goto_1
    iget-object v7, p0, LYi/g;->j:Ljava/util/List;

    invoke-virtual {p1, v8, p2}, Lej/d;->g(Lej/r;Lej/f;)Lej/p;

    move-result-object v8

    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_4
    and-int/lit8 v7, v4, 0x20

    if-eq v7, v6, :cond_5

    .line 28
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    iput-object v7, p0, LYi/g;->h:Ljava/util/List;

    or-int/lit8 v4, v4, 0x20

    .line 29
    :cond_5
    iget-object v7, p0, LYi/g;->h:Ljava/util/List;

    invoke-virtual {p1, v8, p2}, Lej/d;->g(Lej/r;Lej/f;)Lej/p;

    move-result-object v8

    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 30
    :cond_6
    iget v7, p0, LYi/g;->b:I

    or-int/2addr v7, v10

    iput v7, p0, LYi/g;->b:I

    .line 31
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v7

    .line 32
    iput v7, p0, LYi/g;->g:I

    goto :goto_0

    .line 33
    :cond_7
    iget v7, p0, LYi/g;->b:I

    and-int/2addr v7, v8

    if-ne v7, v8, :cond_8

    .line 34
    iget-object v7, p0, LYi/g;->f:LYi/p;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    invoke-static {v7}, LYi/p;->l(LYi/p;)LYi/p$c;

    move-result-object v12

    .line 36
    :cond_8
    sget-object v7, LYi/p;->W:LYi/p$a;

    invoke-virtual {p1, v7, p2}, Lej/d;->g(Lej/r;Lej/f;)Lej/p;

    move-result-object v7

    check-cast v7, LYi/p;

    iput-object v7, p0, LYi/g;->f:LYi/p;

    if-eqz v12, :cond_9

    .line 37
    invoke-virtual {v12, v7}, LYi/p$c;->h(LYi/p;)LYi/p$c;

    .line 38
    invoke-virtual {v12}, LYi/p$c;->g()LYi/p;

    move-result-object v7

    iput-object v7, p0, LYi/g;->f:LYi/p;

    .line 39
    :cond_9
    iget v7, p0, LYi/g;->b:I

    or-int/2addr v7, v8

    iput v7, p0, LYi/g;->b:I

    goto/16 :goto_0

    .line 40
    :cond_a
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v8

    if-eqz v8, :cond_d

    if-eq v8, v2, :cond_c

    if-eq v8, v9, :cond_b

    goto :goto_2

    .line 41
    :cond_b
    sget-object v12, LYi/g$c;->NULL:LYi/g$c;

    goto :goto_2

    .line 42
    :cond_c
    sget-object v12, LYi/g$c;->FALSE:LYi/g$c;

    goto :goto_2

    .line 43
    :cond_d
    sget-object v12, LYi/g$c;->TRUE:LYi/g$c;

    :goto_2
    if-nez v12, :cond_e

    .line 44
    invoke-virtual {v3, v7}, Lej/e;->v(I)V

    .line 45
    invoke-virtual {v3, v8}, Lej/e;->v(I)V

    goto/16 :goto_0

    .line 46
    :cond_e
    iget v7, p0, LYi/g;->b:I

    or-int/lit8 v7, v7, 0x4

    iput v7, p0, LYi/g;->b:I

    .line 47
    iput-object v12, p0, LYi/g;->e:LYi/g$c;

    goto/16 :goto_0

    .line 48
    :cond_f
    iget v7, p0, LYi/g;->b:I

    or-int/2addr v7, v9

    iput v7, p0, LYi/g;->b:I

    .line 49
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v7

    .line 50
    iput v7, p0, LYi/g;->d:I

    goto/16 :goto_0

    .line 51
    :cond_10
    iget v7, p0, LYi/g;->b:I

    or-int/2addr v7, v2

    iput v7, p0, LYi/g;->b:I

    .line 52
    invoke-virtual {p1}, Lej/d;->k()I

    move-result v7

    .line 53
    iput v7, p0, LYi/g;->c:I
    :try_end_1
    .catch Lej/j; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto/16 :goto_0

    .line 54
    :goto_3
    :try_start_2
    new-instance p2, Lej/j;

    .line 55
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lej/j;-><init>(Ljava/lang/String;)V

    .line 56
    iput-object p0, p2, Lej/j;->a:Lej/p;

    .line 57
    throw p2

    .line 58
    :goto_4
    iput-object p0, p1, Lej/j;->a:Lej/p;

    .line 59
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_5
    and-int/lit8 p2, v4, 0x20

    if-ne p2, v6, :cond_11

    .line 60
    iget-object p2, p0, LYi/g;->h:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, LYi/g;->h:Ljava/util/List;

    :cond_11
    and-int/lit8 p2, v4, 0x40

    if-ne p2, v5, :cond_12

    .line 61
    iget-object p2, p0, LYi/g;->j:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, LYi/g;->j:Ljava/util/List;

    .line 62
    :cond_12
    :try_start_3
    invoke-virtual {v3}, Lej/e;->i()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 63
    :catch_2
    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p2

    iput-object p2, p0, LYi/g;->a:Lej/c;

    goto :goto_6

    :catchall_1
    move-exception p1

    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p2

    iput-object p2, p0, LYi/g;->a:Lej/c;

    .line 64
    throw p1

    .line 65
    :goto_6
    throw p1

    :cond_13
    and-int/lit8 p1, v4, 0x20

    if-ne p1, v6, :cond_14

    .line 66
    iget-object p1, p0, LYi/g;->h:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LYi/g;->h:Ljava/util/List;

    :cond_14
    and-int/lit8 p1, v4, 0x40

    if-ne p1, v5, :cond_15

    .line 67
    iget-object p1, p0, LYi/g;->j:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LYi/g;->j:Ljava/util/List;

    .line 68
    :cond_15
    :try_start_4
    invoke-virtual {v3}, Lej/e;->i()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 69
    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p1

    iput-object p1, p0, LYi/g;->a:Lej/c;

    return-void

    :catchall_2
    move-exception p1

    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p2

    iput-object p2, p0, LYi/g;->a:Lej/c;

    .line 70
    throw p1

    .line 71
    :catch_3
    invoke-virtual {v1}, Lej/c$b;->c()Lej/c;

    move-result-object p1

    iput-object p1, p0, LYi/g;->a:Lej/c;

    return-void
.end method


# virtual methods
.method public final a(Lej/e;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LYi/g;->getSerializedSize()I

    .line 2
    .line 3
    .line 4
    iget v0, p0, LYi/g;->b:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget v0, p0, LYi/g;->c:I

    .line 11
    .line 12
    invoke-virtual {p1, v1, v0}, Lej/e;->m(II)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget v0, p0, LYi/g;->b:I

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    and-int/2addr v0, v1

    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    iget v0, p0, LYi/g;->d:I

    .line 22
    .line 23
    invoke-virtual {p1, v1, v0}, Lej/e;->m(II)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget v0, p0, LYi/g;->b:I

    .line 27
    .line 28
    const/4 v1, 0x4

    .line 29
    and-int/2addr v0, v1

    .line 30
    if-ne v0, v1, :cond_2

    .line 31
    .line 32
    iget-object v0, p0, LYi/g;->e:LYi/g$c;

    .line 33
    .line 34
    invoke-virtual {v0}, LYi/g$c;->getNumber()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v2, 0x3

    .line 39
    invoke-virtual {p1, v2, v0}, Lej/e;->l(II)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget v0, p0, LYi/g;->b:I

    .line 43
    .line 44
    const/16 v2, 0x8

    .line 45
    .line 46
    and-int/2addr v0, v2

    .line 47
    if-ne v0, v2, :cond_3

    .line 48
    .line 49
    iget-object v0, p0, LYi/g;->f:LYi/p;

    .line 50
    .line 51
    invoke-virtual {p1, v1, v0}, Lej/e;->o(ILej/p;)V

    .line 52
    .line 53
    .line 54
    :cond_3
    iget v0, p0, LYi/g;->b:I

    .line 55
    .line 56
    const/16 v1, 0x10

    .line 57
    .line 58
    and-int/2addr v0, v1

    .line 59
    if-ne v0, v1, :cond_4

    .line 60
    .line 61
    const/4 v0, 0x5

    .line 62
    iget v1, p0, LYi/g;->g:I

    .line 63
    .line 64
    invoke-virtual {p1, v0, v1}, Lej/e;->m(II)V

    .line 65
    .line 66
    .line 67
    :cond_4
    const/4 v0, 0x0

    .line 68
    move v1, v0

    .line 69
    :goto_0
    iget-object v2, p0, LYi/g;->h:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-ge v1, v2, :cond_5

    .line 76
    .line 77
    iget-object v2, p0, LYi/g;->h:Ljava/util/List;

    .line 78
    .line 79
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    check-cast v2, Lej/p;

    .line 84
    .line 85
    const/4 v3, 0x6

    .line 86
    invoke-virtual {p1, v3, v2}, Lej/e;->o(ILej/p;)V

    .line 87
    .line 88
    .line 89
    add-int/lit8 v1, v1, 0x1

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_5
    :goto_1
    iget-object v1, p0, LYi/g;->j:Ljava/util/List;

    .line 93
    .line 94
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-ge v0, v1, :cond_6

    .line 99
    .line 100
    iget-object v1, p0, LYi/g;->j:Ljava/util/List;

    .line 101
    .line 102
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    check-cast v1, Lej/p;

    .line 107
    .line 108
    const/4 v2, 0x7

    .line 109
    invoke-virtual {p1, v2, v1}, Lej/e;->o(ILej/p;)V

    .line 110
    .line 111
    .line 112
    add-int/lit8 v0, v0, 0x1

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_6
    iget-object p0, p0, LYi/g;->a:Lej/c;

    .line 116
    .line 117
    invoke-virtual {p1, p0}, Lej/e;->r(Lej/c;)V

    .line 118
    .line 119
    .line 120
    return-void
.end method

.method public final getSerializedSize()I
    .locals 5

    .line 1
    iget v0, p0, LYi/g;->l:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    iget v0, p0, LYi/g;->b:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    iget v0, p0, LYi/g;->c:I

    .line 15
    .line 16
    invoke-static {v1, v0}, Lej/e;->b(II)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    move v0, v2

    .line 22
    :goto_0
    iget v1, p0, LYi/g;->b:I

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    and-int/2addr v1, v3

    .line 26
    if-ne v1, v3, :cond_2

    .line 27
    .line 28
    iget v1, p0, LYi/g;->d:I

    .line 29
    .line 30
    invoke-static {v3, v1}, Lej/e;->b(II)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    add-int/2addr v0, v1

    .line 35
    :cond_2
    iget v1, p0, LYi/g;->b:I

    .line 36
    .line 37
    const/4 v3, 0x4

    .line 38
    and-int/2addr v1, v3

    .line 39
    if-ne v1, v3, :cond_3

    .line 40
    .line 41
    iget-object v1, p0, LYi/g;->e:LYi/g$c;

    .line 42
    .line 43
    invoke-virtual {v1}, LYi/g$c;->getNumber()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    const/4 v4, 0x3

    .line 48
    invoke-static {v4, v1}, Lej/e;->a(II)I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    add-int/2addr v0, v1

    .line 53
    :cond_3
    iget v1, p0, LYi/g;->b:I

    .line 54
    .line 55
    const/16 v4, 0x8

    .line 56
    .line 57
    and-int/2addr v1, v4

    .line 58
    if-ne v1, v4, :cond_4

    .line 59
    .line 60
    iget-object v1, p0, LYi/g;->f:LYi/p;

    .line 61
    .line 62
    invoke-static {v3, v1}, Lej/e;->d(ILej/p;)I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    add-int/2addr v0, v1

    .line 67
    :cond_4
    iget v1, p0, LYi/g;->b:I

    .line 68
    .line 69
    const/16 v3, 0x10

    .line 70
    .line 71
    and-int/2addr v1, v3

    .line 72
    if-ne v1, v3, :cond_5

    .line 73
    .line 74
    const/4 v1, 0x5

    .line 75
    iget v3, p0, LYi/g;->g:I

    .line 76
    .line 77
    invoke-static {v1, v3}, Lej/e;->b(II)I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    add-int/2addr v0, v1

    .line 82
    :cond_5
    move v1, v2

    .line 83
    :goto_1
    iget-object v3, p0, LYi/g;->h:Ljava/util/List;

    .line 84
    .line 85
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-ge v1, v3, :cond_6

    .line 90
    .line 91
    iget-object v3, p0, LYi/g;->h:Ljava/util/List;

    .line 92
    .line 93
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    check-cast v3, Lej/p;

    .line 98
    .line 99
    const/4 v4, 0x6

    .line 100
    invoke-static {v4, v3}, Lej/e;->d(ILej/p;)I

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    add-int/2addr v0, v3

    .line 105
    add-int/lit8 v1, v1, 0x1

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_6
    :goto_2
    iget-object v1, p0, LYi/g;->j:Ljava/util/List;

    .line 109
    .line 110
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-ge v2, v1, :cond_7

    .line 115
    .line 116
    iget-object v1, p0, LYi/g;->j:Ljava/util/List;

    .line 117
    .line 118
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    check-cast v1, Lej/p;

    .line 123
    .line 124
    const/4 v3, 0x7

    .line 125
    invoke-static {v3, v1}, Lej/e;->d(ILej/p;)I

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    add-int/2addr v0, v1

    .line 130
    add-int/lit8 v2, v2, 0x1

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_7
    iget-object v1, p0, LYi/g;->a:Lej/c;

    .line 134
    .line 135
    invoke-virtual {v1}, Lej/c;->size()I

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    add-int/2addr v1, v0

    .line 140
    iput v1, p0, LYi/g;->l:I

    .line 141
    .line 142
    return v1
.end method

.method public final isInitialized()Z
    .locals 4

    .line 1
    iget-byte v0, p0, LYi/g;->k:B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v2, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    iget v0, p0, LYi/g;->b:I

    .line 12
    .line 13
    const/16 v3, 0x8

    .line 14
    .line 15
    and-int/2addr v0, v3

    .line 16
    if-ne v0, v3, :cond_2

    .line 17
    .line 18
    iget-object v0, p0, LYi/g;->f:LYi/p;

    .line 19
    .line 20
    invoke-virtual {v0}, LYi/p;->isInitialized()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_2

    .line 25
    .line 26
    iput-byte v2, p0, LYi/g;->k:B

    .line 27
    .line 28
    return v2

    .line 29
    :cond_2
    move v0, v2

    .line 30
    :goto_0
    iget-object v3, p0, LYi/g;->h:Ljava/util/List;

    .line 31
    .line 32
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-ge v0, v3, :cond_4

    .line 37
    .line 38
    iget-object v3, p0, LYi/g;->h:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, LYi/g;

    .line 45
    .line 46
    invoke-virtual {v3}, LYi/g;->isInitialized()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-nez v3, :cond_3

    .line 51
    .line 52
    iput-byte v2, p0, LYi/g;->k:B

    .line 53
    .line 54
    return v2

    .line 55
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_4
    move v0, v2

    .line 59
    :goto_1
    iget-object v3, p0, LYi/g;->j:Ljava/util/List;

    .line 60
    .line 61
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-ge v0, v3, :cond_6

    .line 66
    .line 67
    iget-object v3, p0, LYi/g;->j:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    check-cast v3, LYi/g;

    .line 74
    .line 75
    invoke-virtual {v3}, LYi/g;->isInitialized()Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    if-nez v3, :cond_5

    .line 80
    .line 81
    iput-byte v2, p0, LYi/g;->k:B

    .line 82
    .line 83
    return v2

    .line 84
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_6
    iput-byte v1, p0, LYi/g;->k:B

    .line 88
    .line 89
    return v1
.end method

.method public final newBuilderForType()Lej/p$a;
    .locals 0

    .line 1
    new-instance p0, LYi/g$b;

    .line 2
    .line 3
    invoke-direct {p0}, LYi/g$b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final toBuilder()Lej/p$a;
    .locals 1

    .line 1
    new-instance v0, LYi/g$b;

    .line 2
    .line 3
    invoke-direct {v0}, LYi/g$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, LYi/g$b;->g(LYi/g;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method
