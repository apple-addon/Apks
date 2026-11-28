.class public final Lcom/apple/android/music/lyrics/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
.field public final synthetic a:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lkotlin/Pair<",
            "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;",
            "Ljava/lang/Exception;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic b:Leightbitlab/com/blurview/BlurTarget;

.field public final synthetic c:Lcom/apple/android/music/lyrics/StaticLyricsFragment;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/H;Leightbitlab/com/blurview/BlurTarget;Lcom/apple/android/music/lyrics/StaticLyricsFragment;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Lkotlin/Pair<",
            "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;",
            "Ljava/lang/Exception;",
            ">;>;",
            "Leightbitlab/com/blurview/BlurTarget;",
            "Lcom/apple/android/music/lyrics/StaticLyricsFragment;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/lyrics/d;->a:Landroidx/lifecycle/H;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/lyrics/d;->b:Leightbitlab/com/blurview/BlurTarget;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/lyrics/d;->c:Lcom/apple/android/music/lyrics/StaticLyricsFragment;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/lyrics/d;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 p2, p2, 0x3

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p2, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/apple/android/music/lyrics/d;->a:Landroidx/lifecycle/H;

    .line 26
    .line 27
    invoke-virtual {p2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-static {p2, v0, p1, v1}, Lcom/apple/android/music/library3/librarypin/j;->f(Landroidx/lifecycle/H;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    const v0, 0xda17b47

    .line 37
    .line 38
    .line 39
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 47
    .line 48
    if-ne v0, v1, :cond_2

    .line 49
    .line 50
    sget-object v0, Lja/i0;->a:Lja/i0;

    .line 51
    .line 52
    invoke-static {}, Lja/i0;->j()LQj/b0;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_2
    check-cast v0, LQj/g;

    .line 60
    .line 61
    invoke-interface {p1}, Lz0/n;->J()V

    .line 62
    .line 63
    .line 64
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 65
    .line 66
    const/16 v2, 0x30

    .line 67
    .line 68
    invoke-static {v0, v1, p1, v2}, Lq3/b;->b(LQj/g;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    sget-object v1, LRb/n;->a:Lz0/E1;

    .line 73
    .line 74
    iget-object v2, p0, Lcom/apple/android/music/lyrics/d;->b:Leightbitlab/com/blurview/BlurTarget;

    .line 75
    .line 76
    invoke-virtual {v1, v2}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    new-instance v2, Lcom/apple/android/music/lyrics/c;

    .line 81
    .line 82
    iget-object v3, p0, Lcom/apple/android/music/lyrics/d;->c:Lcom/apple/android/music/lyrics/StaticLyricsFragment;

    .line 83
    .line 84
    iget-object p0, p0, Lcom/apple/android/music/lyrics/d;->d:Ljava/lang/String;

    .line 85
    .line 86
    invoke-direct {v2, v3, p0, p2, v0}, Lcom/apple/android/music/lyrics/c;-><init>(Lcom/apple/android/music/lyrics/StaticLyricsFragment;Ljava/lang/String;Lz0/t0;Lz0/t0;)V

    .line 87
    .line 88
    .line 89
    const p0, 0x4e1109eb    # 6.083366E8f

    .line 90
    .line 91
    .line 92
    const/4 p2, 0x1

    .line 93
    invoke-static {p0, p2, v2, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    const/16 p2, 0x38

    .line 98
    .line 99
    invoke-static {v1, p0, p1, p2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 100
    .line 101
    .line 102
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 103
    .line 104
    return-object p0
.end method
