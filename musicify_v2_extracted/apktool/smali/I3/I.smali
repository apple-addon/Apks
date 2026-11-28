.class public final synthetic LI3/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LJ4/a3$g;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LI3/I;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iput p2, p0, LI3/I;->a:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public f(LJ4/q2$e;)V
    .locals 0

    .line 1
    iget-object p1, p0, LI3/I;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, LJ4/a3;

    .line 4
    .line 5
    iget-object p1, p1, LJ4/a3;->f:LJ4/G2;

    .line 6
    .line 7
    iget-object p1, p1, LJ4/G2;->t:LJ4/n4;

    .line 8
    .line 9
    iget p0, p0, LI3/I;->a:I

    .line 10
    .line 11
    invoke-static {p0}, LJ4/t;->u(I)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    invoke-virtual {p1, p0}, LJ4/n4;->setShuffleModeEnabled(Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object v0, p0, LI3/I;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lz3/w;

    .line 6
    .line 7
    iget p0, p0, LI3/I;->a:I

    .line 8
    .line 9
    invoke-interface {p1, v0, p0}, Lz3/F$c;->onMediaItemTransition(Lz3/w;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
