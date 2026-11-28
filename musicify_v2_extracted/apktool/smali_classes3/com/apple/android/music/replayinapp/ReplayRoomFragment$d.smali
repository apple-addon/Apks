.class public final Lcom/apple/android/music/replayinapp/ReplayRoomFragment$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/replayinapp/ReplayRoomFragment;->headers(LV/M;Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LV/v;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/replayinapp/ReplayRoomFragment;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment$d;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment$d;->b:Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment$d;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LV/v;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    const-string v0, "$this$item"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    and-int/lit8 p1, p3, 0x11

    .line 17
    .line 18
    const/16 p3, 0x10

    .line 19
    .line 20
    if-ne p1, p3, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {p2}, Lz0/n;->I()V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 34
    .line 35
    const p1, 0x7f07056e

    .line 36
    .line 37
    .line 38
    invoke-static {p2, p1}, LE1/M;->f(Lz0/n;I)F

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    sget-object p3, LRb/n;->c:Lz0/E1;

    .line 43
    .line 44
    invoke-interface {p2, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    check-cast p3, Lbc/l;

    .line 49
    .line 50
    iget p3, p3, Lbc/l;->h:F

    .line 51
    .line 52
    sub-float/2addr p1, p3

    .line 53
    new-instance p3, LO1/f;

    .line 54
    .line 55
    invoke-direct {p3, p1}, LO1/f;-><init>(F)V

    .line 56
    .line 57
    .line 58
    const/4 p1, 0x0

    .line 59
    int-to-float v1, p1

    .line 60
    new-instance v2, LO1/f;

    .line 61
    .line 62
    invoke-direct {v2, v1}, LO1/f;-><init>(F)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p3, v2}, LO1/f;->compareTo(Ljava/lang/Object;)I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-gez v1, :cond_2

    .line 70
    .line 71
    move-object p3, v2

    .line 72
    :cond_2
    const/4 v2, 0x0

    .line 73
    const/4 v5, 0x7

    .line 74
    const/4 v1, 0x0

    .line 75
    const/4 v3, 0x0

    .line 76
    iget v4, p3, LO1/f;->a:F

    .line 77
    .line 78
    invoke-static/range {v0 .. v5}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 79
    .line 80
    .line 81
    move-result-object p3

    .line 82
    iget-object v0, p0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment$d;->b:Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

    .line 83
    .line 84
    invoke-static {v0}, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;->access$getRoomData$p(Lcom/apple/android/music/replayinapp/ReplayRoomFragment;)Lcom/apple/android/music/replayinapp/data/ReplayRoomData;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    iget-object v1, p0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment$d;->c:Ljava/lang/String;

    .line 89
    .line 90
    invoke-static {v0, v1, p2}, Lcom/apple/android/music/replayinapp/q;->b(Lcom/apple/android/music/replayinapp/data/ReplayRoomData;Ljava/lang/String;Lz0/n;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment$d;->a:Ljava/lang/String;

    .line 95
    .line 96
    invoke-static {p1, p3, p0, v0, p2}, Lwa/w0;->a(ILO0/i;Ljava/lang/String;Ljava/lang/String;Lz0/n;)V

    .line 97
    .line 98
    .line 99
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    return-object p0
.end method
