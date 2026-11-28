.class public final Lcom/apple/android/music/library3/W0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LCk/q;",
        "Ljava/lang/Boolean;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/model/LibrarySections;

.field public final synthetic b:Lcom/apple/android/music/library/model/LibraryState;

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/fragment/g;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/model/LibrarySections;Lcom/apple/android/music/library/model/LibraryState;Lcom/apple/android/music/collection/mediaapi/fragment/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/W0;->a:Lcom/apple/android/music/library/model/LibrarySections;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/W0;->b:Lcom/apple/android/music/library/model/LibraryState;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/W0;->c:Lcom/apple/android/music/collection/mediaapi/fragment/g;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LCk/q;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Boolean;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-object v4, p3

    .line 10
    check-cast v4, Lz0/n;

    .line 11
    .line 12
    check-cast p4, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const-string p2, "$this$ReorderableItem"

    .line 19
    .line 20
    invoke-static {v0, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    and-int/lit8 p2, p1, 0x6

    .line 24
    .line 25
    if-nez p2, :cond_1

    .line 26
    .line 27
    invoke-interface {v4, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    const/4 p2, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 p2, 0x2

    .line 36
    :goto_0
    or-int/2addr p1, p2

    .line 37
    :cond_1
    and-int/lit16 p2, p1, 0x83

    .line 38
    .line 39
    const/16 p3, 0x82

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-nez p2, :cond_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    invoke-interface {v4}, Lz0/n;->I()V

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_3
    :goto_1
    const p2, 0xaafd407

    .line 55
    .line 56
    .line 57
    invoke-interface {v4, p2}, Lz0/n;->P(I)V

    .line 58
    .line 59
    .line 60
    iget-object p2, p0, Lcom/apple/android/music/library3/W0;->c:Lcom/apple/android/music/collection/mediaapi/fragment/g;

    .line 61
    .line 62
    invoke-interface {v4, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p3

    .line 66
    iget-object v1, p0, Lcom/apple/android/music/library3/W0;->a:Lcom/apple/android/music/library/model/LibrarySections;

    .line 67
    .line 68
    invoke-interface {v4, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result p4

    .line 72
    or-int/2addr p3, p4

    .line 73
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p4

    .line 77
    if-nez p3, :cond_4

    .line 78
    .line 79
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 80
    .line 81
    if-ne p4, p3, :cond_5

    .line 82
    .line 83
    :cond_4
    new-instance p4, Lcom/apple/android/music/library3/V0;

    .line 84
    .line 85
    invoke-direct {p4, p2, v1}, Lcom/apple/android/music/library3/V0;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/g;Lcom/apple/android/music/library/model/LibrarySections;)V

    .line 86
    .line 87
    .line 88
    invoke-interface {v4, p4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :cond_5
    move-object v3, p4

    .line 92
    check-cast v3, Loi/a;

    .line 93
    .line 94
    invoke-interface {v4}, Lz0/n;->J()V

    .line 95
    .line 96
    .line 97
    and-int/lit8 v5, p1, 0xe

    .line 98
    .line 99
    iget-object v2, p0, Lcom/apple/android/music/library3/W0;->b:Lcom/apple/android/music/library/model/LibraryState;

    .line 100
    .line 101
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/library3/v0;->f(LCk/q;Lcom/apple/android/music/library/model/LibrarySections;Lcom/apple/android/music/library/model/LibraryState;Loi/a;Lz0/n;I)V

    .line 102
    .line 103
    .line 104
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    .line 106
    return-object p0
.end method
