.class public final synthetic LAa/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/room2/PathRoomFragment;

.field public final synthetic b:Lcom/apple/android/music/room2/b$c;

.field public final synthetic c:Z

.field public final synthetic d:LZb/g;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/room2/PathRoomFragment;Lcom/apple/android/music/room2/b$c;ZLZb/g;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/c;->a:Lcom/apple/android/music/room2/PathRoomFragment;

    .line 5
    .line 6
    iput-object p2, p0, LAa/c;->b:Lcom/apple/android/music/room2/b$c;

    .line 7
    .line 8
    iput-boolean p3, p0, LAa/c;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, LAa/c;->d:LZb/g;

    .line 11
    .line 12
    iput p5, p0, LAa/c;->e:I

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
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v6

    .line 10
    iget-object v0, p0, LAa/c;->a:Lcom/apple/android/music/room2/PathRoomFragment;

    .line 11
    .line 12
    iget-object v3, p0, LAa/c;->d:LZb/g;

    .line 13
    .line 14
    iget v4, p0, LAa/c;->e:I

    .line 15
    .line 16
    iget-object v1, p0, LAa/c;->b:Lcom/apple/android/music/room2/b$c;

    .line 17
    .line 18
    iget-boolean v2, p0, LAa/c;->c:Z

    .line 19
    .line 20
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/room2/PathRoomFragment;->v1(Lcom/apple/android/music/room2/PathRoomFragment;Lcom/apple/android/music/room2/b$c;ZLZb/g;ILz0/n;I)Lkotlin/Unit;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method
