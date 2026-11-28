.class public final Lcom/apple/android/music/library3/a1;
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

.field public final synthetic b:Lcom/apple/android/music/library2/LibraryViewModel;

.field public final synthetic c:Lcom/apple/android/music/library3/i;

.field public final synthetic d:LSb/o;


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/library3/i;LSb/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/a1;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/a1;->b:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/a1;->c:Lcom/apple/android/music/library3/i;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library3/a1;->d:LSb/o;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, LV/v;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    move-object v5, p3

    .line 10
    check-cast v5, Lz0/n;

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
    and-int/lit8 p3, p2, 0x6

    .line 19
    .line 20
    if-nez p3, :cond_1

    .line 21
    .line 22
    invoke-interface {v5, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    const/4 p1, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x2

    .line 31
    :goto_0
    or-int/2addr p1, p2

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move p1, p2

    .line 34
    :goto_1
    and-int/lit8 p2, p2, 0x30

    .line 35
    .line 36
    if-nez p2, :cond_3

    .line 37
    .line 38
    invoke-interface {v5, v1}, Lz0/n;->e(I)Z

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    if-eqz p2, :cond_2

    .line 43
    .line 44
    const/16 p2, 0x20

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    const/16 p2, 0x10

    .line 48
    .line 49
    :goto_2
    or-int/2addr p1, p2

    .line 50
    :cond_3
    and-int/lit16 p2, p1, 0x93

    .line 51
    .line 52
    const/16 p3, 0x92

    .line 53
    .line 54
    if-eq p2, p3, :cond_4

    .line 55
    .line 56
    const/4 p2, 0x1

    .line 57
    goto :goto_3

    .line 58
    :cond_4
    const/4 p2, 0x0

    .line 59
    :goto_3
    and-int/lit8 p3, p1, 0x1

    .line 60
    .line 61
    invoke-interface {v5, p3, p2}, Lz0/n;->s(IZ)Z

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    if-eqz p2, :cond_5

    .line 66
    .line 67
    iget-object p2, p0, Lcom/apple/android/music/library3/a1;->a:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    move-object v0, p2

    .line 74
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 75
    .line 76
    const p2, -0x34735834    # -1.8435992E7f

    .line 77
    .line 78
    .line 79
    invoke-interface {v5, p2}, Lz0/n;->P(I)V

    .line 80
    .line 81
    .line 82
    and-int/lit8 v6, p1, 0x70

    .line 83
    .line 84
    iget-object v3, p0, Lcom/apple/android/music/library3/a1;->c:Lcom/apple/android/music/library3/i;

    .line 85
    .line 86
    iget-object v4, p0, Lcom/apple/android/music/library3/a1;->d:LSb/o;

    .line 87
    .line 88
    iget-object v2, p0, Lcom/apple/android/music/library3/a1;->b:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 89
    .line 90
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/library3/v0;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/library3/i;LSb/o;Lz0/n;I)V

    .line 91
    .line 92
    .line 93
    invoke-interface {v5}, Lz0/n;->J()V

    .line 94
    .line 95
    .line 96
    goto :goto_4

    .line 97
    :cond_5
    invoke-interface {v5}, Lz0/n;->I()V

    .line 98
    .line 99
    .line 100
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object p0
.end method
