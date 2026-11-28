.class public final Lya/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/w1;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lya/k;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lcom/apple/android/music/common/t0;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lya/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/t0;Ljava/lang/String;Landroidx/lifecycle/MutableLiveData;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lya/k;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lcom/apple/android/music/common/t0;",
            "Ljava/lang/String;",
            "Landroidx/lifecycle/MutableLiveData<",
            "[",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/i;->a:Lya/k;

    .line 5
    .line 6
    iput-object p2, p0, Lya/i;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lya/i;->c:Lcom/apple/android/music/common/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lya/i;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lya/i;->e:Landroidx/lifecycle/MutableLiveData;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 10

    .line 1
    check-cast p1, Lcom/apple/android/music/w1;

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
    instance-of v0, p2, Lq8/Oe;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    check-cast p2, Lq8/Oe;

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-object p2, p1

    .line 20
    :goto_1
    if-eqz p2, :cond_2

    .line 21
    .line 22
    iget-object v0, p0, Lya/i;->a:Lya/k;

    .line 23
    .line 24
    invoke-virtual {v0, p3}, Lya/k;->b(I)I

    .line 25
    .line 26
    .line 27
    move-result p3

    .line 28
    new-instance v1, Lya/g;

    .line 29
    .line 30
    iget-object v2, p0, Lya/i;->c:Lcom/apple/android/music/common/t0;

    .line 31
    .line 32
    iget-object v3, p0, Lya/i;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    iget-object v4, p0, Lya/i;->d:Ljava/lang/String;

    .line 35
    .line 36
    invoke-direct {v1, v2, v3, p3, v4}, Lya/g;-><init>(Lcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object v5, p2, Lq8/Oe;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 40
    .line 41
    invoke-virtual {v5, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 42
    .line 43
    .line 44
    new-instance v1, Lya/h;

    .line 45
    .line 46
    invoke-direct {v1, v2, v3, p3, v4}, Lya/h;-><init>(Lcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v5, v1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    if-eqz p3, :cond_2

    .line 57
    .line 58
    iget-object p3, v0, Lya/k;->b:Landroidx/lifecycle/C;

    .line 59
    .line 60
    invoke-virtual {p2, p3}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    if-eqz v5, :cond_2

    .line 68
    .line 69
    new-instance v4, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 70
    .line 71
    iget-object v6, p0, Lya/i;->e:Landroidx/lifecycle/MutableLiveData;

    .line 72
    .line 73
    const/4 v8, 0x4

    .line 74
    const/4 v9, 0x0

    .line 75
    const/4 v7, 0x0

    .line 76
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;ZILkotlin/jvm/internal/g;)V

    .line 77
    .line 78
    .line 79
    sget-object p0, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 80
    .line 81
    invoke-virtual {p0, v4}, Lcom/apple/android/music/common/N;->w(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;)V

    .line 82
    .line 83
    .line 84
    :cond_2
    return-void
.end method
