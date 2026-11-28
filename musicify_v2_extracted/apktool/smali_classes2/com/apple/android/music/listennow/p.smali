.class public final synthetic Lcom/apple/android/music/listennow/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/S0;

.field public final synthetic b:Lcom/apple/android/music/model/BaseCollectionItemView;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/model/BaseCollectionItemView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/p;->a:Lcom/apple/android/music/common/S0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/p;->b:Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/listennow/p;->a:Lcom/apple/android/music/common/S0;

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/listennow/p;->b:Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 5
    .line 6
    invoke-interface {v1, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
