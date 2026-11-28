.class public final Lcom/apple/android/music/library3/U0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LV/v;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:LCk/c0;

.field public final synthetic c:Lcom/apple/android/music/library/model/LibraryState;

.field public final synthetic d:Lcom/apple/android/music/collection/mediaapi/fragment/g;


# direct methods
.method public constructor <init>(Ljava/util/List;LCk/c0;Lcom/apple/android/music/library/model/LibraryState;Lcom/apple/android/music/collection/mediaapi/fragment/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/U0;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/U0;->b:LCk/c0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/U0;->c:Lcom/apple/android/music/library/model/LibraryState;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library3/U0;->d:Lcom/apple/android/music/collection/mediaapi/fragment/g;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LV/v;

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
    move-object v7, p3

    .line 11
    check-cast v7, Lz0/n;

    .line 12
    .line 13
    check-cast p4, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    and-int/lit8 p3, p2, 0x6

    .line 20
    .line 21
    if-nez p3, :cond_1

    .line 22
    .line 23
    invoke-interface {v7, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p3

    .line 27
    if-eqz p3, :cond_0

    .line 28
    .line 29
    const/4 p3, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p3, 0x2

    .line 32
    :goto_0
    or-int/2addr p3, p2

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move p3, p2

    .line 35
    :goto_1
    and-int/lit8 p2, p2, 0x30

    .line 36
    .line 37
    if-nez p2, :cond_3

    .line 38
    .line 39
    invoke-interface {v7, p1}, Lz0/n;->e(I)Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-eqz p2, :cond_2

    .line 44
    .line 45
    const/16 p2, 0x20

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 p2, 0x10

    .line 49
    .line 50
    :goto_2
    or-int/2addr p3, p2

    .line 51
    :cond_3
    and-int/lit16 p2, p3, 0x93

    .line 52
    .line 53
    const/16 p4, 0x92

    .line 54
    .line 55
    const/4 v1, 0x1

    .line 56
    if-eq p2, p4, :cond_4

    .line 57
    .line 58
    move p2, v1

    .line 59
    goto :goto_3

    .line 60
    :cond_4
    const/4 p2, 0x0

    .line 61
    :goto_3
    and-int/lit8 p4, p3, 0x1

    .line 62
    .line 63
    invoke-interface {v7, p4, p2}, Lz0/n;->s(IZ)Z

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-eqz p2, :cond_5

    .line 68
    .line 69
    iget-object p2, p0, Lcom/apple/android/music/library3/U0;->a:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    check-cast p1, Lcom/apple/android/music/library/model/LibrarySections;

    .line 76
    .line 77
    const p2, 0x51169abf

    .line 78
    .line 79
    .line 80
    invoke-interface {v7, p2}, Lz0/n;->P(I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibrarySections;->getTitleResourceId()I

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    const-string p4, "library-section-item-"

    .line 88
    .line 89
    invoke-static {p2, p4}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    new-instance p2, Lcom/apple/android/music/library3/W0;

    .line 94
    .line 95
    iget-object p4, p0, Lcom/apple/android/music/library3/U0;->d:Lcom/apple/android/music/collection/mediaapi/fragment/g;

    .line 96
    .line 97
    iget-object v3, p0, Lcom/apple/android/music/library3/U0;->c:Lcom/apple/android/music/library/model/LibraryState;

    .line 98
    .line 99
    invoke-direct {p2, p1, v3, p4}, Lcom/apple/android/music/library3/W0;-><init>(Lcom/apple/android/music/library/model/LibrarySections;Lcom/apple/android/music/library/model/LibraryState;Lcom/apple/android/music/collection/mediaapi/fragment/g;)V

    .line 100
    .line 101
    .line 102
    const p1, -0xaf836bb

    .line 103
    .line 104
    .line 105
    invoke-static {p1, v1, p2, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    and-int/lit8 p1, p3, 0xe

    .line 110
    .line 111
    const/high16 p2, 0x180000

    .line 112
    .line 113
    or-int v8, p1, p2

    .line 114
    .line 115
    const/4 v3, 0x0

    .line 116
    const/16 v9, 0x1c

    .line 117
    .line 118
    iget-object v1, p0, Lcom/apple/android/music/library3/U0;->b:LCk/c0;

    .line 119
    .line 120
    const/4 v4, 0x0

    .line 121
    const/4 v5, 0x0

    .line 122
    invoke-static/range {v0 .. v9}, LCk/Y;->a(LV/v;LCk/c0;Ljava/lang/String;LO0/i;ZLO0/i;LH0/h;Lz0/n;II)V

    .line 123
    .line 124
    .line 125
    invoke-interface {v7}, Lz0/n;->J()V

    .line 126
    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_5
    invoke-interface {v7}, Lz0/n;->I()V

    .line 130
    .line 131
    .line 132
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    .line 134
    return-object p0
.end method
