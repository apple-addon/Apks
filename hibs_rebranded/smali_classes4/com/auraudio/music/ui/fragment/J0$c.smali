.class public Lcom/auraudio/music/ui/fragment/J0$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LY7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/J0;->s2(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/J0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/J0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$c;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onLoadingCancelled(Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$c;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->u1(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onLoadingComplete(Ljava/lang/String;Landroid/view/View;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$c;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->u1(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onLoadingFailed(Ljava/lang/String;Landroid/view/View;LT7/b;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$c;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    monitor-enter p1

    .line 4
    :try_start_0
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/J0$c;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 5
    .line 6
    const/4 p3, 0x0

    .line 7
    invoke-static {p2, p3}, Lcom/auraudio/music/ui/fragment/J0;->l2(Lcom/auraudio/music/ui/fragment/J0;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 8
    .line 9
    .line 10
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$c;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->u1(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p2

    .line 18
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    throw p2
.end method

.method public onLoadingStarted(Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$c;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->u1(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
