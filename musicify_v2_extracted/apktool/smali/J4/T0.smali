.class public final synthetic LJ4/T0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;
.implements Lcom/airbnb/epoxy/i0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/T0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LJ4/T0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LJ4/T0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public e(LJ4/r;I)V
    .locals 8

    .line 1
    iget-object v0, p0, LJ4/T0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LJ4/e1;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LJ4/T0;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, LJ4/r4;

    .line 11
    .line 12
    invoke-virtual {v1}, LJ4/r4;->b()Landroid/os/Bundle;

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    iget-object v3, v0, LJ4/e1;->c:LJ4/z1;

    .line 17
    .line 18
    iget-object p0, p0, LJ4/T0;->c:Ljava/lang/Object;

    .line 19
    .line 20
    move-object v6, p0

    .line 21
    check-cast v6, Landroid/os/Bundle;

    .line 22
    .line 23
    const/4 v7, 0x0

    .line 24
    move-object v2, p1

    .line 25
    move v4, p2

    .line 26
    invoke-interface/range {v2 .. v7}, LJ4/r;->K1(LJ4/q;ILandroid/os/Bundle;Landroid/os/Bundle;Z)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 6

    .line 1
    move-object v3, p1

    .line 2
    check-cast v3, Lcom/apple/android/music/v1;

    .line 3
    .line 4
    move-object v4, p2

    .line 5
    check-cast v4, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object p1, p0, LJ4/T0;->a:Ljava/lang/Object;

    .line 8
    .line 9
    move-object v0, p1

    .line 10
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    iget-object p1, p0, LJ4/T0;->b:Ljava/lang/Object;

    .line 13
    .line 14
    move-object v1, p1

    .line 15
    check-cast v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 16
    .line 17
    iget-object p0, p0, LJ4/T0;->c:Ljava/lang/Object;

    .line 18
    .line 19
    move-object v2, p0

    .line 20
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 21
    .line 22
    move v5, p3

    .line 23
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->o(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
