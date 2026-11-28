.class public final synthetic LJ4/N3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/o;
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/N3;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LJ4/N3;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, LJ4/n4;

    .line 2
    .line 3
    iget-object v0, p0, LJ4/N3;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LJ4/i4;

    .line 6
    .line 7
    iget-object v1, v0, LJ4/i4;->g:Ljava/lang/ref/WeakReference;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, LJ4/G2;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, LJ4/N3;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Landroid/view/Surface;

    .line 21
    .line 22
    if-nez p0, :cond_0

    .line 23
    .line 24
    const/4 p0, 0x0

    .line 25
    invoke-virtual {p1, p0}, LJ4/n4;->f0(LJ4/i4$g;)V

    .line 26
    .line 27
    .line 28
    iput-object p0, v0, LJ4/i4;->m:LJ4/i4$g;

    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    new-instance v1, LJ4/i4$g;

    .line 32
    .line 33
    invoke-direct {v1, p0}, LJ4/i4$g;-><init>(Landroid/view/Surface;)V

    .line 34
    .line 35
    .line 36
    iput-object v1, v0, LJ4/i4;->m:LJ4/i4$g;

    .line 37
    .line 38
    invoke-virtual {p1, v1}, LJ4/n4;->f0(LJ4/i4$g;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/l0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object v0, p0, LJ4/N3;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    iget-object p0, p0, LJ4/N3;->a:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lcom/apple/android/music/common/S0;

    .line 12
    .line 13
    invoke-static {p0, v0, p1, p2, p3}, Lcom/apple/android/music/applecurator/AppleCuratorEpoxyController;->c(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/l0;Lcom/airbnb/epoxy/l$a;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
