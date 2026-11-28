.class public final Lcom/apple/android/music/collection2/fragment/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LO0/i;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LRb/d;

.field public final synthetic b:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;


# direct methods
.method public constructor <init>(LRb/d;Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/n;->a:LRb/d;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection2/fragment/n;->b:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LO0/i;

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
    const-string v0, "modifier"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    and-int/lit8 v0, p3, 0x6

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x2

    .line 29
    :goto_0
    or-int/2addr p3, v0

    .line 30
    :cond_1
    and-int/lit8 v0, p3, 0x13

    .line 31
    .line 32
    const/16 v1, 0x12

    .line 33
    .line 34
    if-ne v0, v1, :cond_3

    .line 35
    .line 36
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    invoke-interface {p2}, Lz0/n;->I()V

    .line 44
    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_3
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/collection2/fragment/n;->a:LRb/d;

    .line 48
    .line 49
    const v1, -0x6fbe19bb

    .line 50
    .line 51
    .line 52
    invoke-interface {p2, v1}, Lz0/n;->P(I)V

    .line 53
    .line 54
    .line 55
    iget-object p0, p0, Lcom/apple/android/music/collection2/fragment/n;->b:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 56
    .line 57
    invoke-interface {p2, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    if-nez v1, :cond_4

    .line 66
    .line 67
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 68
    .line 69
    if-ne v2, v1, :cond_5

    .line 70
    .line 71
    :cond_4
    new-instance v2, LYb/a;

    .line 72
    .line 73
    const/4 v1, 0x1

    .line 74
    invoke-direct {v2, p0, v1}, LYb/a;-><init>(Ljava/lang/Object;I)V

    .line 75
    .line 76
    .line 77
    invoke-interface {p2, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    :cond_5
    check-cast v2, Loi/a;

    .line 81
    .line 82
    invoke-interface {p2}, Lz0/n;->J()V

    .line 83
    .line 84
    .line 85
    and-int/lit8 p0, p3, 0xe

    .line 86
    .line 87
    iget-object p3, v0, LRb/d;->f:LSb/z5;

    .line 88
    .line 89
    invoke-static {p1, p3, v2, p2, p0}, Lu7/g;->a(LO0/i;LSb/z5;Loi/a;Lz0/n;I)V

    .line 90
    .line 91
    .line 92
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    .line 94
    return-object p0
.end method
