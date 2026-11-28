.class public final synthetic Lcom/apple/android/music/library/fragments/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/G;

.field public final synthetic b:Z

.field public final synthetic c:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/library/fragments/G;ZLandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/E;->a:Lcom/apple/android/music/library/fragments/G;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/library/fragments/E;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library/fragments/E;->c:Landroid/view/View;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/library/fragments/E;->b:Z

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/E;->c:Landroid/view/View;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/E;->a:Lcom/apple/android/music/library/fragments/G;

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/fragments/G;->f1(Z)Landroid/util/Pair;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v2, LK3/n;

    .line 19
    .line 20
    const/4 v3, 0x2

    .line 21
    invoke-direct {v2, p0, v3, v0}, LK3/n;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    :catch_0
    :goto_0
    return-void
.end method
