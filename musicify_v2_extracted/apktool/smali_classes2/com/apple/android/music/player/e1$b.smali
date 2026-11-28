.class public final Lcom/apple/android/music/player/e1$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/e1;->G0(Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/content/Context;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:Lcom/apple/android/music/player/e1;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/e1;Ljava/util/ArrayList;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/e1$b;->c:Lcom/apple/android/music/player/e1;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/e1$b;->a:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/e1$b;->b:Landroid/view/View;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/e1$b;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/player/e1$b;->c:Lcom/apple/android/music/player/e1;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/player/e1$b;->b:Landroid/view/View;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-virtual {v2, v0, p0, v1, v3}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
