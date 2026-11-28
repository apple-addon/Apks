.class public final synthetic LJ4/T1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/G2$e;
.implements Lcom/airbnb/epoxy/i0;
.implements Lcom/airbnb/epoxy/f0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/T1;->b:Ljava/lang/Object;

    iput-object p2, p0, LJ4/T1;->c:Ljava/lang/Object;

    iput p3, p0, LJ4/T1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;ILJ4/A1$a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ4/T1;->b:Ljava/lang/Object;

    iput p2, p0, LJ4/T1;->a:I

    iput-object p3, p0, LJ4/T1;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)Z
    .locals 7

    .line 1
    move-object v3, p1

    .line 2
    check-cast v3, Lq7/e;

    .line 3
    .line 4
    move-object v4, p2

    .line 5
    check-cast v4, Lq7/d$a;

    .line 6
    .line 7
    iget-object p1, p0, LJ4/T1;->b:Ljava/lang/Object;

    .line 8
    .line 9
    move-object v1, p1

    .line 10
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 11
    .line 12
    iget-object p1, p0, LJ4/T1;->c:Ljava/lang/Object;

    .line 13
    .line 14
    move-object v2, p1

    .line 15
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 16
    .line 17
    iget v0, p0, LJ4/T1;->a:I

    .line 18
    .line 19
    move-object v5, p3

    .line 20
    move v6, p4

    .line 21
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->R(ILcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/e;Lq7/d$a;Landroid/view/View;I)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method

.method public c(LJ4/q2$d;I)V
    .locals 2

    .line 1
    iget v0, p0, LJ4/T1;->a:I

    .line 2
    .line 3
    iget-object v1, p0, LJ4/T1;->c:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, LJ4/A1$a;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/T1;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Ljava/lang/String;

    .line 10
    .line 11
    invoke-interface {p1, p2, v0, v1, p0}, LJ4/q2$d;->i(IILJ4/A1$a;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lc8/a;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 4
    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, LJ4/T1;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p1, LX8/m0;

    .line 10
    .line 11
    iget-object p1, p1, LX8/m0;->g:Lcom/apple/android/music/room/h;

    .line 12
    .line 13
    iget-object p2, p0, LJ4/T1;->c:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p2, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    iget p0, p0, LJ4/T1;->a:I

    .line 21
    .line 22
    invoke-static {p2, p0}, Lcom/apple/android/music/room/h;->a(Lcom/apple/android/music/mediaapi/models/EditorialElement;I)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
