.class public final Lcom/apple/android/music/player/e1$a;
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
.field public final synthetic a:Ljava/lang/Runnable;

.field public final synthetic b:Ljava/util/ArrayList;

.field public final synthetic c:Landroid/view/View;

.field public final synthetic d:Lcom/apple/android/music/player/e1;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/e1;Ljava/lang/Runnable;Ljava/util/ArrayList;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/e1$a;->d:Lcom/apple/android/music/player/e1;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/e1$a;->a:Ljava/lang/Runnable;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/e1$a;->b:Ljava/util/ArrayList;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/e1$a;->c:Landroid/view/View;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/e1$a;->a:Ljava/lang/Runnable;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/e1$a;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/apple/android/music/player/e1$a;->d:Lcom/apple/android/music/player/e1;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/player/e1$a;->c:Landroid/view/View;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-virtual {v2, v0, p0, v1, v3}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
