.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public b:I

.field public final synthetic c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->a:Ljava/util/List;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->b:I

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->a:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {p1, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public b()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->a:Ljava/util/List;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->b:I

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/String;

    .line 10
    .line 11
    const-string v1, "\u5168\u90e8"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const-string v0, ""

    .line 20
    .line 21
    :cond_0
    return-object v0
.end method

.method public c(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->b:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 3

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    new-instance p2, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i$a;

    .line 4
    .line 5
    invoke-direct {p2, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;)V

    .line 6
    .line 7
    .line 8
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

    .line 9
    .line 10
    invoke-virtual {p3}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    invoke-static {p3}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    const v0, 0x7f0d02a0

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {p3, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    const v0, 0x7f0a0393

    .line 27
    .line 28
    .line 29
    invoke-virtual {p3, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/TextView;

    .line 34
    .line 35
    iput-object v0, p2, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i$a;->b:Landroid/widget/TextView;

    .line 36
    .line 37
    const v0, 0x7f0a005d

    .line 38
    .line 39
    .line 40
    invoke-virtual {p3, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 45
    .line 46
    iput-object v0, p2, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i$a;->a:Landroid/widget/RelativeLayout;

    .line 47
    .line 48
    invoke-virtual {p3, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    check-cast p3, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i$a;

    .line 57
    .line 58
    move-object v2, p3

    .line 59
    move-object p3, p2

    .line 60
    move-object p2, v2

    .line 61
    :goto_0
    iget-object v0, p2, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i$a;->b:Landroid/widget/TextView;

    .line 62
    .line 63
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->a:Ljava/util/List;

    .line 64
    .line 65
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Ljava/lang/CharSequence;

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 72
    .line 73
    .line 74
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->b:I

    .line 75
    .line 76
    if-ne p1, v0, :cond_1

    .line 77
    .line 78
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    iget-object v0, p2, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i$a;->a:Landroid/widget/RelativeLayout;

    .line 83
    .line 84
    const v1, 0x7f080489

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->t0(Landroid/view/View;I)V

    .line 88
    .line 89
    .line 90
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    iget-object p2, p2, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i$a;->b:Landroid/widget/TextView;

    .line 95
    .line 96
    const v0, 0x7f0603d0

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iget-object v0, p2, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i$a;->a:Landroid/widget/RelativeLayout;

    .line 108
    .line 109
    const v1, 0x7f080488

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->t0(Landroid/view/View;I)V

    .line 113
    .line 114
    .line 115
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    iget-object p2, p2, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i$a;->b:Landroid/widget/TextView;

    .line 120
    .line 121
    const v0, 0x7f0603e2

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 125
    .line 126
    .line 127
    :goto_1
    return-object p3
.end method
