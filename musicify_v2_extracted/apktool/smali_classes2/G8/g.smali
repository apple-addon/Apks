.class public final synthetic LG8/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements LC3/w$a;
.implements LJ4/i4$f;
.implements LC3/o;
.implements LW0/i;
.implements LDh/h;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LG8/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LG8/g;->b:Ljava/lang/Object;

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
    iget v0, p0, LG8/g;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LJ4/n4;

    .line 7
    .line 8
    iget-object p0, p0, LG8/g;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LJ4/f;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LJ4/f;->h(Lz3/F;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast p1, Ljava/lang/Throwable;

    .line 17
    .line 18
    const-string v0, "it"

    .line 19
    .line 20
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v1, "addDownloadablePlaylist query operation resulted in ERROR "

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string p1, " "

    .line 38
    .line 39
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iget-object p0, p0, LG8/g;->b:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p0, LG8/x;

    .line 49
    .line 50
    invoke-virtual {p0, p1}, LG8/x;->k(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LG8/g;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lz3/w;

    .line 4
    .line 5
    invoke-static {p0}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p1, p2, p0}, LJ4/G2;->r(LJ4/q2$e;LUf/l0;)LZf/q;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public h(D)D
    .locals 1

    .line 1
    sget-object v0, LW0/e;->a:[F

    .line 2
    .line 3
    iget-object p0, p0, LG8/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LW0/p;

    .line 6
    .line 7
    invoke-static {p0, p1, p2}, LW0/e;->a(LW0/p;D)D

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LG8/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/m4;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/m4;->s:Lz3/o;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lz3/F$c;->onDeviceInfoChanged(Lz3/o;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public test(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/common/O;

    .line 2
    .line 3
    iget-object p0, p0, LG8/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/common/N;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object p0, p1, Lcom/apple/android/music/common/O;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/apple/android/music/common/O;->c:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 13
    .line 14
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    :goto_0
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    return p1
.end method
