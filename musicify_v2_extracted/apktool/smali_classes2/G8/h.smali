.class public final synthetic LG8/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:LG8/x;

.field public final synthetic b:Lcom/apple/android/music/model/BasePlaybackItem;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(LG8/x;Lcom/apple/android/music/model/BasePlaybackItem;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG8/h;->a:LG8/x;

    .line 5
    .line 6
    iput-object p2, p0, LG8/h;->b:Lcom/apple/android/music/model/BasePlaybackItem;

    .line 7
    .line 8
    iput-boolean p3, p0, LG8/h;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 8

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    const-string v0, "it"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LG8/h;->a:LG8/x;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    iget-object v6, p0, LG8/h;->b:Lcom/apple/android/music/model/BasePlaybackItem;

    .line 19
    .line 20
    if-eqz v1, :cond_4

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-lez v1, :cond_4

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-virtual {p1, v1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    invoke-virtual {v6}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_1

    .line 44
    .line 45
    invoke-virtual {v6}, Lcom/apple/android/music/model/BaseContentItem;->getNeedsRepair()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_0

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-virtual {v6}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_1
    :goto_0
    invoke-virtual {v6}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 57
    .line 58
    .line 59
    invoke-virtual {v6}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    check-cast p1, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 63
    .line 64
    const-wide/16 v2, 0x0

    .line 65
    .line 66
    iget-boolean p0, p0, LG8/h;->c:Z

    .line 67
    .line 68
    invoke-virtual {v0, p1, v2, v3, p0}, LG8/x;->j(Lcom/apple/android/music/model/BasePlaybackItem;JZ)Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    sget-object v3, Ln9/d;->d:Ln9/d;

    .line 73
    .line 74
    if-nez v3, :cond_2

    .line 75
    .line 76
    new-instance v3, Ln9/d;

    .line 77
    .line 78
    invoke-direct {v3}, Ln9/d;-><init>()V

    .line 79
    .line 80
    .line 81
    sput-object v3, Ln9/d;->d:Ln9/d;

    .line 82
    .line 83
    :cond_2
    sget-object v3, Ln9/d;->d:Ln9/d;

    .line 84
    .line 85
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-static {p1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    sget-object v4, Lo9/g;->DOWNLOAD:Lo9/g;

    .line 97
    .line 98
    invoke-virtual {v3, p1, v4}, Ln9/d;->d(Ljava/util/List;Lo9/g;)V

    .line 99
    .line 100
    .line 101
    if-eqz v2, :cond_3

    .line 102
    .line 103
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {v0, p1, v1}, LG8/x;->v(Landroid/database/sqlite/SQLiteDatabase;Z)Z

    .line 108
    .line 109
    .line 110
    const/4 p1, 0x0

    .line 111
    invoke-virtual {v0, v6, p1}, LG8/x;->n(Lcom/apple/android/music/model/BasePlaybackItem;Lcom/apple/android/music/model/BaseContentItem;)V

    .line 112
    .line 113
    .line 114
    const/4 p1, 0x1

    .line 115
    invoke-virtual {v0, p1}, LG8/x;->p(I)V

    .line 116
    .line 117
    .line 118
    if-eqz p0, :cond_3

    .line 119
    .line 120
    new-instance v2, LC8/h;

    .line 121
    .line 122
    sget-object v3, LC8/h$a;->ON_ITEM_PAUSED:LC8/h$a;

    .line 123
    .line 124
    const/4 v5, 0x0

    .line 125
    const/4 v7, 0x6

    .line 126
    const/4 v4, 0x0

    .line 127
    invoke-direct/range {v2 .. v7}, LC8/h;-><init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;I)V

    .line 128
    .line 129
    .line 130
    iget-object p0, v0, LG8/x;->a:LXh/b;

    .line 131
    .line 132
    invoke-virtual {p0, v2}, LXh/b;->c(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :cond_3
    return-void

    .line 136
    :cond_4
    invoke-virtual {v6}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 137
    .line 138
    .line 139
    invoke-virtual {v6}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 143
    .line 144
    .line 145
    return-void
.end method
