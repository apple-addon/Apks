.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$e;",
            ">;"
        }
    .end annotation
.end field

.field public b:I

.field public final synthetic c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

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
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g;->a:Ljava/util/List;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g;->b:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public b()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g;->a:Ljava/util/List;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g;->b:I

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$e;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$e;->b(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$e;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const-string v0, ""

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method

.method public c(Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g;->a:Ljava/util/List;

    .line 7
    .line 8
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$e;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    const-string v4, "\u5168\u90e8"

    .line 14
    .line 15
    invoke-direct {v1, v2, v3, v4}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$e;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;ILjava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g;->a:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public d(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g;->b:I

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g;->a:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g;->a:Ljava/util/List;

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
    new-instance p2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g$a;

    .line 4
    .line 5
    invoke-direct {p2, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g;)V

    .line 6
    .line 7
    .line 8
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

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
    iput-object v0, p2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g$a;->b:Landroid/widget/TextView;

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
    iput-object v0, p2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g$a;->a:Landroid/widget/RelativeLayout;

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
    check-cast p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g$a;

    .line 57
    .line 58
    move-object v2, p3

    .line 59
    move-object p3, p2

    .line 60
    move-object p2, v2

    .line 61
    :goto_0
    iget-object v0, p2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g$a;->b:Landroid/widget/TextView;

    .line 62
    .line 63
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g;->a:Ljava/util/List;

    .line 64
    .line 65
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$e;

    .line 70
    .line 71
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$e;->a(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$e;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 76
    .line 77
    .line 78
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g;->b:I

    .line 79
    .line 80
    if-ne p1, v0, :cond_1

    .line 81
    .line 82
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iget-object v0, p2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g$a;->a:Landroid/widget/RelativeLayout;

    .line 87
    .line 88
    const v1, 0x7f080489

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->t0(Landroid/view/View;I)V

    .line 92
    .line 93
    .line 94
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    iget-object p2, p2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g$a;->b:Landroid/widget/TextView;

    .line 99
    .line 100
    const v0, 0x7f0603d0

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    iget-object v0, p2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g$a;->a:Landroid/widget/RelativeLayout;

    .line 112
    .line 113
    const v1, 0x7f080488

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->t0(Landroid/view/View;I)V

    .line 117
    .line 118
    .line 119
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iget-object p2, p2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity$g$a;->b:Landroid/widget/TextView;

    .line 124
    .line 125
    const v0, 0x7f0603e2

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 129
    .line 130
    .line 131
    :goto_1
    return-object p3
.end method
