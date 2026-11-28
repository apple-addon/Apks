.class public Lcom/auraudio/music/Activity/EqActivity$l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/EqActivity;->f6([F)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

.field public final synthetic b:I

.field public final synthetic c:Lcom/auraudio/music/Activity/EqActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/EqActivity;Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$l;->c:Lcom/auraudio/music/Activity/EqActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/EqActivity$l;->a:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/Activity/EqActivity$l;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity$l;->a:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/Activity/EqActivity$l;->b:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->setprogress(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity$l;->a:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
