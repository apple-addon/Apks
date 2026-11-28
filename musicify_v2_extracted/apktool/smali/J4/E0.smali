.class public final synthetic LJ4/E0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LPd/b$a;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/E0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LJ4/E0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public d()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/E0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LNd/l;

    .line 4
    .line 5
    iget-object v0, v0, LNd/l;->c:LOd/d;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/E0;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, LHd/l;

    .line 10
    .line 11
    invoke-interface {v0, p0}, LOd/d;->V(LHd/l;)Ljava/lang/Iterable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object v0, p0, LJ4/E0;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LJ4/m4;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/E0;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    iget-object v0, v0, LJ4/m4;->j:Lz3/M;

    .line 16
    .line 17
    invoke-interface {p1, v0, p0}, Lz3/F$c;->onTimelineChanged(Lz3/M;I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
