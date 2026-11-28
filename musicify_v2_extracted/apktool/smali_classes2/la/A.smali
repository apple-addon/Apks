.class public final synthetic Lla/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LN8/d;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Ljava/util/Map;


# direct methods
.method public synthetic constructor <init>(LN8/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/A;->a:LN8/d;

    .line 5
    .line 6
    iput-object p2, p0, Lla/A;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lla/A;->c:Ljava/util/Map;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const/4 p2, 0x1

    .line 9
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    iget-object v0, p0, Lla/A;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    iget-object v1, p0, Lla/A;->c:Ljava/util/Map;

    .line 16
    .line 17
    iget-object p0, p0, Lla/A;->a:LN8/d;

    .line 18
    .line 19
    invoke-static {p0, v0, v1, p1, p2}, Lla/I;->d(LN8/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lz0/n;I)V

    .line 20
    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0
.end method
