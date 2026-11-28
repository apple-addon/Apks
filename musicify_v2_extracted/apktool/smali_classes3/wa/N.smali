.class public final synthetic Lwa/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/replayinapp/s$d;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Loi/l;

.field public final synthetic d:Loi/l;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/replayinapp/s$d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;Loi/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/N;->a:Lcom/apple/android/music/replayinapp/s$d;

    .line 5
    .line 6
    iput-object p2, p0, Lwa/N;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lwa/N;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, Lwa/N;->d:Loi/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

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
    move-result v5

    .line 14
    iget-object v2, p0, Lwa/N;->c:Loi/l;

    .line 15
    .line 16
    iget-object v3, p0, Lwa/N;->d:Loi/l;

    .line 17
    .line 18
    iget-object v0, p0, Lwa/N;->a:Lcom/apple/android/music/replayinapp/s$d;

    .line 19
    .line 20
    iget-object v1, p0, Lwa/N;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 21
    .line 22
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/replayinapp/e;->a(Lcom/apple/android/music/replayinapp/s$d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;Loi/l;Lz0/n;I)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method
