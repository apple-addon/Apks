.class public final synthetic LX8/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;
.implements Lcom/airbnb/epoxy/i0;


# instance fields
.field public final synthetic a:Ljava/io/Serializable;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX8/N;->a:Ljava/io/Serializable;

    .line 2
    .line 3
    iput-object p2, p0, LX8/N;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LX8/N;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/F0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p1, p0, LX8/N;->c:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 8
    .line 9
    const/4 p2, 0x4

    .line 10
    iget-object v0, p0, LX8/N;->a:Ljava/io/Serializable;

    .line 11
    .line 12
    check-cast v0, Ljava/lang/String;

    .line 13
    .line 14
    if-ne p3, p2, :cond_1

    .line 15
    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object p0, p0, LX8/N;->b:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 28
    .line 29
    if-eqz p0, :cond_3

    .line 30
    .line 31
    const/4 p2, 0x0

    .line 32
    const/4 p3, 0x0

    .line 33
    invoke-interface {p1, v0, p0, p2, p3}, Lcom/apple/android/music/profiles/X;->onConfigureHeaderImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p1, v0}, Lcom/apple/android/music/profiles/X;->onAddToCurrentlyVisibleIds(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    if-eqz v0, :cond_3

    .line 41
    .line 42
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    invoke-interface {p1, v0}, Lcom/apple/android/music/profiles/X;->onLogItemDurationOnScreenById(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p1, v0}, Lcom/apple/android/music/profiles/X;->onRemoveFromCurrentlyVisibleIds(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    :goto_0
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 9

    .line 1
    check-cast p1, Lcom/apple/android/music/D1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p2, p1

    .line 12
    :goto_0
    instance-of v0, p2, Lq8/ef;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    move-object p1, p2

    .line 17
    check-cast p1, Lq8/ef;

    .line 18
    .line 19
    :cond_1
    if-eqz p1, :cond_2

    .line 20
    .line 21
    new-instance p2, LX8/D;

    .line 22
    .line 23
    iget-object v0, p0, LX8/N;->c:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Lcom/apple/android/music/common/t0;

    .line 26
    .line 27
    iget-object v1, p0, LX8/N;->a:Ljava/io/Serializable;

    .line 28
    .line 29
    move-object v2, v1

    .line 30
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-direct {p2, v0, v2, p3, v1}, LX8/D;-><init>(Ljava/lang/Object;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 37
    .line 38
    invoke-virtual {v1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    new-instance p2, LX8/E;

    .line 42
    .line 43
    invoke-direct {p2, p3, v0, v2}, LX8/E;-><init>(ILcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, p2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    const-string v5, "ShelfItem"

    .line 54
    .line 55
    const/4 v7, 0x0

    .line 56
    iget-object v3, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 57
    .line 58
    const/16 v8, 0x60

    .line 59
    .line 60
    move v4, p3

    .line 61
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 62
    .line 63
    .line 64
    iget-object p0, p0, LX8/N;->b:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p0, LX8/m0;

    .line 67
    .line 68
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    const p1, 0x7f0a0786

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    :cond_2
    return-void
.end method
