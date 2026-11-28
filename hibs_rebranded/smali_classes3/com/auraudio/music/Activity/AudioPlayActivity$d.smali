.class public Lcom/auraudio/music/Activity/AudioPlayActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/AudioPlayActivity;->initUI()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AudioPlayActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AudioPlayActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$d;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$d;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->S3(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageButton;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p2, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$d;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 8
    .line 9
    const v0, 0x7f010040

    .line 10
    .line 11
    .line 12
    invoke-static {p2, v0}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {p1, p2}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    return p1
.end method
