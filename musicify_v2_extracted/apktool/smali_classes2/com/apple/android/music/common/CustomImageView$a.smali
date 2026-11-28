.class public final Lcom/apple/android/music/common/CustomImageView$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/CustomImageView;->setTranslationStyle(Lcom/apple/android/music/common/CustomImageView$d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/CustomImageView$d;

.field public final synthetic b:Lcom/apple/android/music/common/CustomImageView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/CustomImageView$d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/CustomImageView$a;->b:Lcom/apple/android/music/common/CustomImageView;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/CustomImageView$a;->a:Lcom/apple/android/music/common/CustomImageView$d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onGlobalLayout()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView$a;->b:Lcom/apple/android/music/common/CustomImageView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    iput-object v1, v0, Lcom/apple/android/music/common/CustomImageView;->e0:Lcom/apple/android/music/common/CustomImageView$a;

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/common/CustomImageView$a;->a:Lcom/apple/android/music/common/CustomImageView$d;

    .line 20
    .line 21
    invoke-static {v0, p0}, Lcom/apple/android/music/common/CustomImageView;->j(Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/CustomImageView$d;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
