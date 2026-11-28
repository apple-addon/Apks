.class public final Lcom/apple/android/music/collection/mediaapi/fragment/q0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LX/K;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

.field public final synthetic b:LX/d;

.field public final synthetic c:Z

.field public final synthetic d:I

.field public final synthetic e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;LX/d;ZILoi/l;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q0;->b:LX/d;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q0;->c:Z

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q0;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q0;->e:Loi/l;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q0;->f:Lz0/t0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LX/K;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    move-object v6, p3

    .line 10
    check-cast v6, Lz0/n;

    .line 11
    .line 12
    check-cast p4, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    const-string p3, "$this$HorizontalPager"

    .line 19
    .line 20
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q0;->f:Lz0/t0;

    .line 26
    .line 27
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Ljava/util/List;

    .line 32
    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    invoke-static {v2, p1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Ln7/a$a;

    .line 40
    .line 41
    :goto_0
    move-object v1, p1

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    const/4 p1, 0x0

    .line 44
    goto :goto_0

    .line 45
    :goto_1
    if-eqz v1, :cond_2

    .line 46
    .line 47
    iget-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q0;->c:Z

    .line 48
    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    iget p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q0;->d:I

    .line 52
    .line 53
    if-ne v2, p1, :cond_1

    .line 54
    .line 55
    const/4 p1, 0x1

    .line 56
    :goto_2
    move v4, p1

    .line 57
    goto :goto_3

    .line 58
    :cond_1
    const/4 p1, 0x0

    .line 59
    goto :goto_2

    .line 60
    :goto_3
    and-int/lit8 v7, p2, 0x70

    .line 61
    .line 62
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q0;->e:Loi/l;

    .line 63
    .line 64
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 65
    .line 66
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q0;->b:LX/d;

    .line 67
    .line 68
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->s1(Ln7/a$a;ILX/d;ZLoi/l;Lz0/n;I)V

    .line 69
    .line 70
    .line 71
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object p0
.end method
