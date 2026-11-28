.class public final Lcom/apple/android/music/collection/mediaapi/fragment/w1;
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
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:LNj/G;

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lz0/t0;LNj/G;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w1;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w1;->c:LNj/G;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w1;->d:Loi/l;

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
    const p2, -0x3fd05d39

    .line 26
    .line 27
    .line 28
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 32
    .line 33
    invoke-interface {p1, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w1;->b:Lz0/t0;

    .line 38
    .line 39
    invoke-interface {p1, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    or-int/2addr v0, v2

    .line 44
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w1;->c:LNj/G;

    .line 45
    .line 46
    invoke-interface {p1, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    or-int/2addr v0, v3

    .line 51
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w1;->d:Loi/l;

    .line 52
    .line 53
    invoke-interface {p1, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    or-int/2addr v0, v3

    .line 58
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    if-nez v0, :cond_2

    .line 63
    .line 64
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 65
    .line 66
    if-ne v3, v0, :cond_3

    .line 67
    .line 68
    :cond_2
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/t1;

    .line 69
    .line 70
    invoke-direct {v3, p2, v1, v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/t1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lz0/t0;LNj/G;Loi/l;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {p1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :cond_3
    check-cast v3, Loi/a;

    .line 77
    .line 78
    invoke-interface {p1}, Lz0/n;->J()V

    .line 79
    .line 80
    .line 81
    const/4 p0, 0x0

    .line 82
    invoke-static {v3, p1, p0}, Lw7/I;->a(Loi/a;Lz0/n;I)V

    .line 83
    .line 84
    .line 85
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0
.end method
