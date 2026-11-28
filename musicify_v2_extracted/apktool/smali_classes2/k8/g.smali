.class public final Lk8/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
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
.field public final synthetic a:Lcom/apple/android/music/concerts/c;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/concerts/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/g;->a:Lcom/apple/android/music/concerts/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    move-object v5, p2

    .line 4
    check-cast v5, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "$this$item"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_3

    .line 34
    :cond_1
    :goto_0
    iget-object p0, p0, Lk8/g;->a:Lcom/apple/android/music/concerts/c;

    .line 35
    .line 36
    check-cast p0, Lcom/apple/android/music/concerts/c$c;

    .line 37
    .line 38
    iget-object p1, p0, Lcom/apple/android/music/concerts/c$c;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    invoke-static {p1}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    invoke-static {p1}, LF3/m;->c(I)J

    .line 51
    .line 52
    .line 53
    move-result-wide p1

    .line 54
    new-instance p3, LV0/y;

    .line 55
    .line 56
    invoke-direct {p3, p1, p2}, LV0/y;-><init>(J)V

    .line 57
    .line 58
    .line 59
    :goto_1
    move-object v2, p3

    .line 60
    goto :goto_2

    .line 61
    :cond_2
    const/4 p3, 0x0

    .line 62
    goto :goto_1

    .line 63
    :goto_2
    const p1, 0x7f140b86

    .line 64
    .line 65
    .line 66
    invoke-static {v5, p1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    iget-object p0, p0, Lcom/apple/android/music/concerts/c$c;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    const/4 v0, 0x0

    .line 81
    const/4 v6, 0x0

    .line 82
    invoke-static/range {v0 .. v6}, Lk8/b;->a(LO0/i;Ljava/lang/String;LV0/y;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 83
    .line 84
    .line 85
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 86
    .line 87
    sget-object p1, LRb/n;->c:Lz0/E1;

    .line 88
    .line 89
    invoke-interface {v5, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Lbc/l;

    .line 94
    .line 95
    iget p1, p1, Lbc/l;->h:F

    .line 96
    .line 97
    invoke-static {p0, p1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    invoke-static {p0, v5}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 102
    .line 103
    .line 104
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    .line 106
    return-object p0
.end method
