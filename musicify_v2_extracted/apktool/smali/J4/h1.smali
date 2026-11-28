.class public final synthetic LJ4/h1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;


# instance fields
.field public final synthetic a:LJ4/o1$c;

.field public final synthetic b:LJ4/o1$c;

.field public final synthetic c:Ljava/lang/Integer;


# direct methods
.method public synthetic constructor <init>(LJ4/o1$c;LJ4/o1$c;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/h1;->a:LJ4/o1$c;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/h1;->b:LJ4/o1$c;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/h1;->c:Ljava/lang/Integer;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object v0, p0, LJ4/h1;->a:LJ4/o1$c;

    .line 4
    .line 5
    iget-object v0, v0, LJ4/o1$c;->a:LJ4/m4;

    .line 6
    .line 7
    iget-object v0, v0, LJ4/m4;->c:LJ4/u4;

    .line 8
    .line 9
    iget-object v0, v0, LJ4/u4;->a:Lz3/F$d;

    .line 10
    .line 11
    iget-object v1, p0, LJ4/h1;->b:LJ4/o1$c;

    .line 12
    .line 13
    iget-object v1, v1, LJ4/o1$c;->a:LJ4/m4;

    .line 14
    .line 15
    iget-object v1, v1, LJ4/m4;->c:LJ4/u4;

    .line 16
    .line 17
    iget-object v1, v1, LJ4/u4;->a:Lz3/F$d;

    .line 18
    .line 19
    iget-object p0, p0, LJ4/h1;->c:Ljava/lang/Integer;

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    invoke-interface {p1, v0, v1, p0}, Lz3/F$c;->onPositionDiscontinuity(Lz3/F$d;Lz3/F$d;I)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
