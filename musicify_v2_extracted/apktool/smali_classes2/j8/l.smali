.class public final synthetic Lj8/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/concerts/ConcertHubRoomFragment;

.field public final synthetic b:Lcom/apple/android/music/concerts/x;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/concerts/ConcertHubRoomFragment;Lcom/apple/android/music/concerts/x;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lj8/l;->a:Lcom/apple/android/music/concerts/ConcertHubRoomFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lj8/l;->b:Lcom/apple/android/music/concerts/x;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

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
    sget p2, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->e:I

    .line 9
    .line 10
    const/4 p2, 0x1

    .line 11
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    iget-object v0, p0, Lj8/l;->a:Lcom/apple/android/music/concerts/ConcertHubRoomFragment;

    .line 16
    .line 17
    iget-object p0, p0, Lj8/l;->b:Lcom/apple/android/music/concerts/x;

    .line 18
    .line 19
    invoke-virtual {v0, p0, p1, p2}, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->t1(Lcom/apple/android/music/concerts/x;Lz0/n;I)V

    .line 20
    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0
.end method
