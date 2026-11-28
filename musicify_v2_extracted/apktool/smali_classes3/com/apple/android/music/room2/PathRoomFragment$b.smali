.class public final Lcom/apple/android/music/room2/PathRoomFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/room2/PathRoomFragment;->PageContent(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/room2/PathRoomFragment;

.field public final synthetic b:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/room2/PathRoomFragment;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/room2/PathRoomFragment$b;->a:Lcom/apple/android/music/room2/PathRoomFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/room2/PathRoomFragment$b;->b:Lz0/t0;

    .line 7
    .line 8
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
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    const p1, 0x4ba8d207    # 2.212763E7f

    .line 27
    .line 28
    .line 29
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/android/music/room2/PathRoomFragment$b;->b:Lz0/t0;

    .line 33
    .line 34
    invoke-static {p1}, Lcom/apple/android/music/room2/PathRoomFragment;->access$PageContent$lambda$3(Lz0/D1;)Lcom/apple/android/music/room2/b;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    instance-of p2, p2, Lcom/apple/android/music/room2/b$c;

    .line 39
    .line 40
    iget-object v0, p0, Lcom/apple/android/music/room2/PathRoomFragment$b;->a:Lcom/apple/android/music/room2/PathRoomFragment;

    .line 41
    .line 42
    if-eqz p2, :cond_4

    .line 43
    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    const p2, 0x4ba8db8a    # 2.21325E7f

    .line 47
    .line 48
    .line 49
    invoke-interface {v4, p2}, Lz0/n;->P(I)V

    .line 50
    .line 51
    .line 52
    invoke-interface {v4, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    if-nez p2, :cond_2

    .line 61
    .line 62
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 63
    .line 64
    if-ne v1, p2, :cond_3

    .line 65
    .line 66
    :cond_2
    new-instance v1, Lcom/apple/android/music/room2/a;

    .line 67
    .line 68
    const/4 p2, 0x0

    .line 69
    invoke-direct {v1, v0, p2}, Lcom/apple/android/music/room2/a;-><init>(Lcom/apple/android/music/room2/PathRoomFragment;Lkotlin/coroutines/Continuation;)V

    .line 70
    .line 71
    .line 72
    invoke-interface {v4, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    check-cast v1, Loi/p;

    .line 76
    .line 77
    invoke-interface {v4}, Lz0/n;->J()V

    .line 78
    .line 79
    .line 80
    invoke-static {p0, v1, v4}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 81
    .line 82
    .line 83
    :cond_4
    invoke-interface {v4}, Lz0/n;->J()V

    .line 84
    .line 85
    .line 86
    invoke-static {p1}, Lcom/apple/android/music/room2/PathRoomFragment;->access$PageContent$lambda$3(Lz0/D1;)Lcom/apple/android/music/room2/b;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v0}, Lcom/apple/android/music/room2/PathRoomFragment;->isExpandedDisplayStyle()Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    invoke-virtual {v0}, LYb/i;->getMixedContentLockupFactory()LZb/g;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    const/4 v5, 0x0

    .line 99
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/room2/PathRoomFragment;->access$RoomContent(Lcom/apple/android/music/room2/PathRoomFragment;Lcom/apple/android/music/room2/b;ZLZb/g;Lz0/n;I)V

    .line 100
    .line 101
    .line 102
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 103
    .line 104
    return-object p0
.end method
