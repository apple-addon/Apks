.class public final Lcom/apple/android/music/radio2/RadioEpoxyController$I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/radio2/RadioEpoxyController;->buildModels(Ljava/util/List;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/common/w0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/j0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/radio2/RadioEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/model/BaseCollectionItemView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/model/BaseCollectionItemView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$I;->a:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$I;->b:Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/j0;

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
    instance-of p3, p2, Lq8/g7;

    .line 13
    .line 14
    if-eqz p3, :cond_1

    .line 15
    .line 16
    check-cast p2, Lq8/g7;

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
    iget-object p3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$I;->a:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 23
    .line 24
    invoke-static {p3}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$getMCtx$p(Lcom/apple/android/music/radio2/RadioEpoxyController;)Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {p3, v0, p1}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$getViewController(Lcom/apple/android/music/radio2/RadioEpoxyController;Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance p3, Lcom/apple/android/music/common/actionsheet/P;

    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$I;->b:Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    invoke-direct {p3, p1, v0, p0}, Lcom/apple/android/music/common/actionsheet/P;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object p0, p2, Lq8/g7;->X:Landroid/widget/LinearLayout;

    .line 41
    .line 42
    invoke-virtual {p0, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    return-void
.end method
