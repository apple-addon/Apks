.class public final synthetic LJ3/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LW0/i;
.implements Lcom/airbnb/epoxy/w$b;
.implements LVe/f;


# direct methods
.method public static a(Ljava/lang/String;)Lai/h;
    .locals 0

    .line 1
    invoke-static {p0}, Ll1/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p0, Lai/h;

    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 7
    .line 8
    .line 9
    return-object p0
.end method


# virtual methods
.method public b(III)I
    .locals 0

    .line 1
    invoke-static {p1, p2, p3}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->x(III)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public h(D)D
    .locals 0

    .line 1
    sget-object p0, LW0/e;->a:[F

    .line 2
    .line 3
    sget-object p0, LW0/e;->d:LW0/p;

    .line 4
    .line 5
    invoke-static {p0, p1, p2}, LW0/e;->c(LW0/p;D)D

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    return-wide p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ3/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onFailure(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->f(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
