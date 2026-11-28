.class public final synthetic Lcom/apple/android/music/common/actionsheet/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;Lcom/apple/android/music/model/CollectionItemView;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/Y;->a:Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/Y;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/common/actionsheet/Y;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/Y;->a:Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;->access$getMViewCtrl$p(Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;)Lcom/apple/android/music/common/R0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/Y;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    iget p0, p0, Lcom/apple/android/music/common/actionsheet/Y;->c:I

    .line 10
    .line 11
    invoke-interface {v0, p0, p1, v1}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
