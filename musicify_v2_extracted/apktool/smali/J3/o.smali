.class public final synthetic LJ3/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(LJ3/b$a;ILz3/F$d;Lz3/F$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p2, p0, LJ3/o;->a:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ3/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget p0, p0, LJ3/o;->a:I

    .line 7
    .line 8
    invoke-interface {p1, p0}, LJ3/b;->onPositionDiscontinuity(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
