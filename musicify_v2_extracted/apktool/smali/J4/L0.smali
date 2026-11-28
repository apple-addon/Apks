.class public final synthetic LJ4/L0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LW0/i;
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/L0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public h(D)D
    .locals 8

    .line 1
    iget-object p0, p0, LJ4/L0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LW0/o;

    .line 4
    .line 5
    iget-object v0, p0, LW0/o;->n:LW0/i;

    .line 6
    .line 7
    iget v1, p0, LW0/o;->e:F

    .line 8
    .line 9
    float-to-double v4, v1

    .line 10
    iget p0, p0, LW0/o;->f:F

    .line 11
    .line 12
    float-to-double v6, p0

    .line 13
    move-wide v2, p1

    .line 14
    invoke-static/range {v2 .. v7}, Lui/j;->f(DDD)D

    .line 15
    .line 16
    .line 17
    move-result-wide p0

    .line 18
    invoke-interface {v0, p0, p1}, LW0/i;->h(D)D

    .line 19
    .line 20
    .line 21
    move-result-wide p0

    .line 22
    return-wide p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/L0;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/m4;

    .line 6
    .line 7
    iget p0, p0, LJ4/m4;->p:I

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lz3/F$c;->onAudioSessionIdChanged(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/n1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/L0;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->a(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/n1;Lcom/airbnb/epoxy/l$a;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
