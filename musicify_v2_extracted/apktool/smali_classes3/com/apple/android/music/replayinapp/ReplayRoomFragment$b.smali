.class public final Lcom/apple/android/music/replayinapp/ReplayRoomFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/replayinapp/ReplayRoomFragment;->headers(LU/E;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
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
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment$b;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment$b;->b:Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment$b;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LU/d;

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
    sget-object p1, LRb/n;->c:Lz0/E1;

    .line 36
    .line 37
    invoke-interface {p2, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Lbc/l;

    .line 42
    .line 43
    iget v1, p1, Lbc/l;->b:F

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    const/16 v5, 0xe

    .line 47
    .line 48
    const/4 v3, 0x0

    .line 49
    const/4 v4, 0x0

    .line 50
    invoke-static/range {v0 .. v5}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget-object p3, p0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment$b;->b:Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

    .line 55
    .line 56
    invoke-static {p3}, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;->access$getRoomData$p(Lcom/apple/android/music/replayinapp/ReplayRoomFragment;)Lcom/apple/android/music/replayinapp/data/ReplayRoomData;

    .line 57
    .line 58
    .line 59
    move-result-object p3

    .line 60
    iget-object v1, p0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment$b;->c:Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {p3, v1, p2}, Lcom/apple/android/music/replayinapp/q;->b(Lcom/apple/android/music/replayinapp/data/ReplayRoomData;Ljava/lang/String;Lz0/n;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment$b;->a:Ljava/lang/String;

    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    invoke-static {v1, p1, p0, p3, p2}, Lwa/w0;->a(ILO0/i;Ljava/lang/String;Ljava/lang/String;Lz0/n;)V

    .line 70
    .line 71
    .line 72
    const p0, 0x7f07056e

    .line 73
    .line 74
    .line 75
    invoke-static {p2, p0}, LE1/M;->f(Lz0/n;I)F

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    invoke-static {v0, p0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-static {p0, p2}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 84
    .line 85
    .line 86
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0
.end method
