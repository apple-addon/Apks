.class public Lcom/auraudio/music/ui/fragment/J0$m$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/J0$m;->onPreDraw()Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/J0$m;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/J0$m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$m$a;->a:Lcom/auraudio/music/ui/fragment/J0$m;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$m$a;->a:Lcom/auraudio/music/ui/fragment/J0$m;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/J0$m;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->z1(Lcom/auraudio/music/ui/fragment/J0;)Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0$m$a;->a:Lcom/auraudio/music/ui/fragment/J0$m;

    .line 10
    .line 11
    iget-object v1, v1, Lcom/auraudio/music/ui/fragment/J0$m;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 12
    .line 13
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/J0;->b2(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/RelativeLayout;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0$m$a;->a:Lcom/auraudio/music/ui/fragment/J0$m;

    .line 22
    .line 23
    iget-object v2, v2, Lcom/auraudio/music/ui/fragment/J0$m;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 24
    .line 25
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/J0;->z1(Lcom/auraudio/music/ui/fragment/J0;)Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredHeight()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    div-int/lit8 v2, v2, 0x2

    .line 34
    .line 35
    sub-int/2addr v1, v2

    .line 36
    int-to-float v1, v1

    .line 37
    invoke-virtual {v0, v1}, Landroid/view/View;->setY(F)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$m$a;->a:Lcom/auraudio/music/ui/fragment/J0$m;

    .line 41
    .line 42
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/J0$m;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 43
    .line 44
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->G1(Lcom/auraudio/music/ui/fragment/J0;)Lcom/auraudio/music/ui/lyric/b;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0$m$a;->a:Lcom/auraudio/music/ui/fragment/J0$m;

    .line 49
    .line 50
    iget-object v1, v1, Lcom/auraudio/music/ui/fragment/J0$m;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 51
    .line 52
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/J0;->z1(Lcom/auraudio/music/ui/fragment/J0;)Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->getCircleRadiu()F

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    float-to-int v1, v1

    .line 61
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/lyric/b;->y0(I)V

    .line 62
    .line 63
    .line 64
    return-void
.end method
