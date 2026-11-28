.class public final synthetic LX8/J;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:Lcom/apple/android/music/common/t0;

.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:LX8/m0;

.field public final synthetic h:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/t0;ILjava/lang/String;LX8/m0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX8/J;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LX8/J;->b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, LX8/J;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    iput-object p4, p0, LX8/J;->d:Lcom/apple/android/music/common/t0;

    .line 11
    .line 12
    iput p5, p0, LX8/J;->e:I

    .line 13
    .line 14
    iput-object p6, p0, LX8/J;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, LX8/J;->g:LX8/m0;

    .line 17
    .line 18
    iput-object p8, p0, LX8/J;->h:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 10

    .line 1
    const-string v0, "327"

    .line 2
    .line 3
    iget-object v1, p0, LX8/J;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, LX8/J;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    iget-object v2, p0, LX8/J;->d:Lcom/apple/android/music/common/t0;

    .line 12
    .line 13
    iget v3, p0, LX8/J;->e:I

    .line 14
    .line 15
    iget-object v7, p0, LX8/J;->h:Ljava/lang/String;

    .line 16
    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    new-instance v4, Lp7/a;

    .line 20
    .line 21
    iget-object v0, p0, LX8/J;->b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 22
    .line 23
    const/4 v5, 0x0

    .line 24
    invoke-direct {v4, v0, v5, v5}, Lp7/a;-><init>([Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/16 v1, 0x9

    .line 32
    .line 33
    if-ne v0, v1, :cond_0

    .line 34
    .line 35
    invoke-virtual {v4, v3}, Lp7/a;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {v2, p0, p1, v3, v5}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    iget-object p1, p0, LX8/J;->f:Ljava/lang/String;

    .line 44
    .line 45
    iget-object p0, p0, LX8/J;->g:LX8/m0;

    .line 46
    .line 47
    if-eqz p1, :cond_2

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-virtual {v4, v3}, Lp7/a;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    iget-object v6, p0, LX8/m0;->a:Le/i;

    .line 61
    .line 62
    new-instance p0, Landroid/util/Pair;

    .line 63
    .line 64
    const-string v0, "sectionName"

    .line 65
    .line 66
    invoke-direct {p0, v0, p1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    filled-new-array {p0}, [Landroid/util/Pair;

    .line 70
    .line 71
    .line 72
    move-result-object v9

    .line 73
    const/4 v8, 0x0

    .line 74
    invoke-static/range {v4 .. v9}, Lcom/apple/android/music/player/L0;->v(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;[Landroid/util/Pair;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_2
    :goto_0
    invoke-virtual {v4, v3}, Lp7/a;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    iget-object v6, p0, LX8/m0;->a:Le/i;

    .line 83
    .line 84
    const/4 p0, 0x0

    .line 85
    new-array v9, p0, [Landroid/util/Pair;

    .line 86
    .line 87
    const/4 v8, 0x0

    .line 88
    invoke-static/range {v4 .. v9}, Lcom/apple/android/music/player/L0;->v(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;[Landroid/util/Pair;)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_3
    new-instance p0, Landroid/os/Bundle;

    .line 93
    .line 94
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 95
    .line 96
    .line 97
    const-string v0, "KEY_RECOMMENDATION_ID"

    .line 98
    .line 99
    invoke-virtual {p0, v0, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v2, v1, p1, v3, p0}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 106
    .line 107
    .line 108
    return-void
.end method
