.class public Lcom/auraudio/music/ui/fragment/J0$m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/J0;->m2()V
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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$m;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onPreDraw()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$m;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->z1(Lcom/auraudio/music/ui/fragment/J0;)Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$m;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lcom/auraudio/music/ui/fragment/J0$m$a;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/J0$m$a;-><init>(Lcom/auraudio/music/ui/fragment/J0$m;)V

    .line 23
    .line 24
    .line 25
    const-wide/16 v2, 0x12c

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    return v0
.end method
