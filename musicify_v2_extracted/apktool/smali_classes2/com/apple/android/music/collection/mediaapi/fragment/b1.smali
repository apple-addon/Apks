.class public final Lcom/apple/android/music/collection/mediaapi/fragment/b1;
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


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/b1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/b1;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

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
    const p2, -0x565e3bff

    .line 26
    .line 27
    .line 28
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/b1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 32
    .line 33
    invoke-interface {p1, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 44
    .line 45
    if-ne v1, v0, :cond_3

    .line 46
    .line 47
    :cond_2
    new-instance v1, LAc/a;

    .line 48
    .line 49
    const/4 v0, 0x4

    .line 50
    invoke-direct {v1, p2, v0}, LAc/a;-><init>(Ljava/lang/Object;I)V

    .line 51
    .line 52
    .line 53
    invoke-interface {p1, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    :cond_3
    check-cast v1, Loi/l;

    .line 57
    .line 58
    invoke-interface {p1}, Lz0/n;->J()V

    .line 59
    .line 60
    .line 61
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/b1;->b:Lz0/t0;

    .line 62
    .line 63
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 64
    .line 65
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    check-cast p0, Ljava/lang/Number;

    .line 70
    .line 71
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    const/4 v0, 0x0

    .line 76
    invoke-virtual {p2, v1, p0, p1, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->v1(Loi/l;ILz0/n;I)V

    .line 77
    .line 78
    .line 79
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    .line 81
    return-object p0
.end method
