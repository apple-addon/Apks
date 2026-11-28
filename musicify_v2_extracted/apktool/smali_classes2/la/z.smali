.class public final synthetic Lla/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles2/ArtistViewModel;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/controller/b;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:Lla/m2;

.field public final synthetic e:Z

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic j:Lmh/w;

.field public final synthetic k:Lla/d;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lla/m2;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmh/w;Lla/d;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/z;->a:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lla/z;->b:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 7
    .line 8
    iput-object p3, p0, Lla/z;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    iput-object p4, p0, Lla/z;->d:Lla/m2;

    .line 11
    .line 12
    iput-boolean p5, p0, Lla/z;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lla/z;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lla/z;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p8, p0, Lla/z;->h:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p9, p0, Lla/z;->j:Lmh/w;

    .line 21
    .line 22
    iput-object p10, p0, Lla/z;->k:Lla/d;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v10, p1

    .line 2
    check-cast v10, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v11

    .line 14
    iget-object v3, p0, Lla/z;->d:Lla/m2;

    .line 15
    .line 16
    iget-object v8, p0, Lla/z;->j:Lmh/w;

    .line 17
    .line 18
    iget-object v9, p0, Lla/z;->k:Lla/d;

    .line 19
    .line 20
    iget-object v0, p0, Lla/z;->a:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 21
    .line 22
    iget-object v1, p0, Lla/z;->b:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 23
    .line 24
    iget-object v2, p0, Lla/z;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 25
    .line 26
    iget-boolean v4, p0, Lla/z;->e:Z

    .line 27
    .line 28
    iget-object v5, p0, Lla/z;->f:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v6, p0, Lla/z;->g:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v7, p0, Lla/z;->h:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static/range {v0 .. v11}, Lla/I;->c(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lla/m2;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmh/w;Lla/d;Lz0/n;I)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0
.end method
