.class public final synthetic LJ3/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LJ4/e1$c;
.implements LJ4/G2$e;
.implements LJ4/i4$f;
.implements LDh/e;
.implements Lzh/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LJ3/b$a;Lz3/W;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    iput p1, p0, LJ3/n;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LJ3/n;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LJ3/n;->a:I

    iput-object p1, p0, LJ3/n;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/common/O;

    .line 2
    .line 3
    iget-object p0, p0, LJ3/n;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/common/N;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object p0, p1, Lcom/apple/android/music/common/O;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    iget-object p0, p1, Lcom/apple/android/music/common/O;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public c(LJ4/q2$d;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ3/n;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LUf/E;

    .line 4
    .line 5
    invoke-interface {p1, p2, p0}, LJ4/q2$d;->a(ILjava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public e(LJ4/r;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ3/n;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/e1;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/e1;->c:LJ4/z1;

    .line 6
    .line 7
    invoke-interface {p1, p0, p2}, LJ4/r;->U(LJ4/q;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LJ3/n;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/f;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/f;->j:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    check-cast p0, Lz3/G;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    iget-object p3, p1, LJ4/G2;->e:LJ4/q2$b;

    .line 17
    .line 18
    iget-object p1, p1, LJ4/G2;->k:LJ4/q2;

    .line 19
    .line 20
    invoke-interface {p3, p1, p2, p0}, LJ4/q2$b;->e(LJ4/q2;LJ4/q2$e;Lz3/G;)LZf/o;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LJ3/n;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz3/F$c;

    .line 7
    .line 8
    iget-object p0, p0, LJ3/n;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LJ4/m4;

    .line 11
    .line 12
    iget-object p0, p0, LJ4/m4;->r:LB3/c;

    .line 13
    .line 14
    invoke-interface {p1, p0}, Lz3/F$c;->onCues(LB3/c;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    check-cast p1, LJ3/b;

    .line 19
    .line 20
    iget-object p0, p0, LJ3/n;->b:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Lz3/W;

    .line 23
    .line 24
    invoke-interface {p1, p0}, LJ3/b;->onVideoSizeChanged(Lz3/W;)V

    .line 25
    .line 26
    .line 27
    iget p0, p0, Lz3/W;->a:I

    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public subscribe(Lzh/n;)V
    .locals 3

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object v0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lkb/j;

    .line 10
    .line 11
    iget-object p0, p0, LJ3/n;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Ljava/lang/String;

    .line 14
    .line 15
    check-cast p1, LMh/a$a;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v1, p1, p0, v2}, Lkb/j;-><init>(LMh/a$a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    const/4 p0, 0x3

    .line 22
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 23
    .line 24
    .line 25
    return-void
.end method
