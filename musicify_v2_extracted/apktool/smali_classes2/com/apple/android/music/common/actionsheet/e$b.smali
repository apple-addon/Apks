.class public final Lcom/apple/android/music/common/actionsheet/e$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/actionsheet/e;->C0(Lcom/apple/android/music/common/actionsheet/J;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/model/BaseContentItem;

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/common/activity/BaseActivity;

.field public final synthetic d:Lcom/apple/android/music/common/actionsheet/J;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/J;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/common/actionsheet/e$b;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 5
    .line 6
    iput-boolean p4, p0, Lcom/apple/android/music/common/actionsheet/e$b;->b:Z

    .line 7
    .line 8
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/e$b;->c:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/e$b;->d:Lcom/apple/android/music/common/actionsheet/J;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/e$b;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 5
    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/apple/android/music/common/actionsheet/e$b;->b:Z

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/e$b;->c:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {v1, p1}, Lcom/apple/android/music/metrics/b;->N(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-static {v1, p1}, Lcom/apple/android/music/metrics/b;->H(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/e$b;->d:Lcom/apple/android/music/common/actionsheet/J;

    .line 21
    .line 22
    invoke-static {p1, p0}, Lcom/apple/android/music/common/actionsheet/s;->d(Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/music/common/actionsheet/J;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
