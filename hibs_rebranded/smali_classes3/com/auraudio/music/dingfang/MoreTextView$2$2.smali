.class Lcom/auraudio/music/dingfang/MoreTextView$2$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/animation/Animation$AnimationListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/MoreTextView$2;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/dingfang/MoreTextView$2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/MoreTextView$2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MoreTextView$2$2;->this$1:Lcom/auraudio/music/dingfang/MoreTextView$2;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/view/animation/Animation;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MoreTextView$2$2;->this$1:Lcom/auraudio/music/dingfang/MoreTextView$2;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/dingfang/MoreTextView$2;->this$0:Lcom/auraudio/music/dingfang/MoreTextView;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/MoreTextView;->access$002(Lcom/auraudio/music/dingfang/MoreTextView;Z)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onAnimationRepeat(Landroid/view/animation/Animation;)V
    .locals 0

    return-void
.end method

.method public onAnimationStart(Landroid/view/animation/Animation;)V
    .locals 0

    return-void
.end method
