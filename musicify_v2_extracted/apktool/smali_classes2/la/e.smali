.class public final synthetic Lla/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles2/ArtistViewModel;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/controller/b;

.field public final synthetic c:Lla/t1;

.field public final synthetic d:Lla/d;

.field public final synthetic e:LO0/i$a;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/collection/mediaapi/controller/b;Lla/t1;Lla/d;LO0/i$a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/e;->a:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lla/e;->b:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 7
    .line 8
    iput-object p3, p0, Lla/e;->c:Lla/t1;

    .line 9
    .line 10
    iput-object p4, p0, Lla/e;->d:Lla/d;

    .line 11
    .line 12
    iput-object p5, p0, Lla/e;->e:LO0/i$a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const/16 p1, 0xc01

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v6

    .line 15
    iget-object v3, p0, Lla/e;->d:Lla/d;

    .line 16
    .line 17
    iget-object v4, p0, Lla/e;->e:LO0/i$a;

    .line 18
    .line 19
    iget-object v0, p0, Lla/e;->a:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 20
    .line 21
    iget-object v1, p0, Lla/e;->b:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 22
    .line 23
    iget-object v2, p0, Lla/e;->c:Lla/t1;

    .line 24
    .line 25
    invoke-static/range {v0 .. v6}, Lla/I;->a(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/collection/mediaapi/controller/b;Lla/t1;Lla/d;LO0/i$a;Lz0/n;I)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
