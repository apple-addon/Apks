.class public Lcom/auraudio/music/Activity/Activity3/FeedbackActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->z3(Landroid/view/View;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;Landroid/view/View;Landroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity$b;->a:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity$b;->b:Landroid/view/View;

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
    .locals 5

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity$b;->a:Landroid/view/View;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity$b;->a:Landroid/view/View;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget v2, v0, Landroid/graphics/Rect;->bottom:I

    .line 22
    .line 23
    sub-int/2addr v1, v2

    .line 24
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 25
    .line 26
    new-instance v3, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v4, "\u6700\u5916\u5c42\u7684\u9ad8\u5ea6"

    .line 32
    .line 33
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity$b;->a:Landroid/view/View;

    .line 37
    .line 38
    invoke-virtual {v4}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const/16 v2, 0x64

    .line 57
    .line 58
    const/4 v3, 0x0

    .line 59
    if-le v1, v2, :cond_0

    .line 60
    .line 61
    const/4 v1, 0x2

    .line 62
    new-array v1, v1, [I

    .line 63
    .line 64
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity$b;->b:Landroid/view/View;

    .line 65
    .line 66
    invoke-virtual {v2, v1}, Landroid/view/View;->getLocationInWindow([I)V

    .line 67
    .line 68
    .line 69
    const/4 v2, 0x1

    .line 70
    aget v1, v1, v2

    .line 71
    .line 72
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity$b;->b:Landroid/view/View;

    .line 73
    .line 74
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    add-int/2addr v1, v2

    .line 79
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 80
    .line 81
    sub-int/2addr v1, v0

    .line 82
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity$b;->a:Landroid/view/View;

    .line 83
    .line 84
    invoke-virtual {v0, v3, v1}, Landroid/view/View;->scrollTo(II)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity$b;->a:Landroid/view/View;

    .line 89
    .line 90
    invoke-virtual {v0, v3, v3}, Landroid/view/View;->scrollTo(II)V

    .line 91
    .line 92
    .line 93
    :goto_0
    return-void
.end method
