.class public final synthetic LJ4/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/M;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/M;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LJ4/M;->c:Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/M;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LJ4/e1;

    .line 4
    .line 5
    invoke-virtual {v0}, LJ4/e1;->x0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object p0, p0, LJ4/M;->c:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lz3/w;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-virtual {p0, v1, v2}, Lz3/w;->d(IZ)Landroid/os/Bundle;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    iget-object v0, v0, LJ4/e1;->c:LJ4/z1;

    .line 19
    .line 20
    invoke-interface {p1, v0, p2, p0, v2}, LJ4/r;->f3(LJ4/q;ILandroid/os/Bundle;Z)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    iget v0, p0, LJ4/M;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/music/F0;

    .line 7
    .line 8
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 9
    .line 10
    iget-object v0, p0, LJ4/M;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 13
    .line 14
    iget-object p0, p0, LJ4/M;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {p0, v0, p1, p2, p3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->x(Ljava/lang/String;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/A0;

    .line 23
    .line 24
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 25
    .line 26
    iget-object v0, p0, LJ4/M;->b:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Lcom/apple/android/music/model/Playlist;

    .line 29
    .line 30
    iget-object p0, p0, LJ4/M;->c:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;

    .line 33
    .line 34
    invoke-static {v0, p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->c(Lcom/apple/android/music/model/Playlist;Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/A0;Lcom/airbnb/epoxy/l$a;I)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
