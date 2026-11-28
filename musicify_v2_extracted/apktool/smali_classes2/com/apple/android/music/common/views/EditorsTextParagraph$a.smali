.class public final Lcom/apple/android/music/common/views/EditorsTextParagraph$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/views/EditorsTextParagraph;->onLayout(ZIIII)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/CharSequence;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I

.field public final synthetic d:Lcom/apple/android/music/common/views/EditorsTextParagraph;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/EditorsTextParagraph;Ljava/lang/CharSequence;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/EditorsTextParagraph$a;->d:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/views/EditorsTextParagraph$a;->a:Ljava/lang/CharSequence;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/views/EditorsTextParagraph$a;->b:Ljava/lang/String;

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/common/views/EditorsTextParagraph$a;->c:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onPreDraw()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/EditorsTextParagraph$a;->d:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    sget v1, Lcom/apple/android/music/common/views/EditorsTextParagraph;->j:I

    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/common/views/EditorsTextParagraph$a;->b:Ljava/lang/String;

    .line 12
    .line 13
    iget v2, p0, Lcom/apple/android/music/common/views/EditorsTextParagraph$a;->c:I

    .line 14
    .line 15
    iget-object v3, p0, Lcom/apple/android/music/common/views/EditorsTextParagraph$a;->a:Ljava/lang/CharSequence;

    .line 16
    .line 17
    invoke-virtual {v0, v1, v3, v2}, Lcom/apple/android/music/common/views/EditorsTextParagraph;->h(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    const/4 p0, 0x1

    .line 28
    return p0
.end method
