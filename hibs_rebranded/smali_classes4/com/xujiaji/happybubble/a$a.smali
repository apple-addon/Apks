.class public Lcom/xujiaji/happybubble/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/xujiaji/happybubble/a;-><init>(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/view/WindowManager$LayoutParams;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Lcom/xujiaji/happybubble/a;


# direct methods
.method public constructor <init>(Lcom/xujiaji/happybubble/a;Landroid/view/WindowManager$LayoutParams;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/xujiaji/happybubble/a$a;->d:Lcom/xujiaji/happybubble/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/xujiaji/happybubble/a$a;->a:Landroid/view/WindowManager$LayoutParams;

    .line 4
    .line 5
    iput p3, p0, Lcom/xujiaji/happybubble/a$a;->b:I

    .line 6
    .line 7
    iput p4, p0, Lcom/xujiaji/happybubble/a$a;->c:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/xujiaji/happybubble/a$a;->d:Lcom/xujiaji/happybubble/a;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/xujiaji/happybubble/a;->a(Lcom/xujiaji/happybubble/a;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_3

    .line 9
    .line 10
    iget-object v0, p0, Lcom/xujiaji/happybubble/a$a;->a:Landroid/view/WindowManager$LayoutParams;

    .line 11
    .line 12
    iget v0, v0, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 13
    .line 14
    if-gez v0, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    int-to-float v0, v0

    .line 19
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    int-to-float v2, v2

    .line 24
    add-float/2addr v2, v0

    .line 25
    iget v3, p0, Lcom/xujiaji/happybubble/a$a;->b:I

    .line 26
    .line 27
    int-to-float v4, v3

    .line 28
    cmpl-float v2, v2, v4

    .line 29
    .line 30
    if-lez v2, :cond_1

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    sub-int/2addr v3, p1

    .line 37
    int-to-float v0, v3

    .line 38
    :cond_1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    add-float/2addr v0, p1

    .line 43
    iget-object p1, p0, Lcom/xujiaji/happybubble/a$a;->a:Landroid/view/WindowManager$LayoutParams;

    .line 44
    .line 45
    iget p1, p1, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 46
    .line 47
    int-to-float p1, p1

    .line 48
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    add-float/2addr p1, v2

    .line 53
    iget-object v2, p0, Lcom/xujiaji/happybubble/a$a;->d:Lcom/xujiaji/happybubble/a;

    .line 54
    .line 55
    invoke-static {v2}, Lcom/xujiaji/happybubble/a;->b(Lcom/xujiaji/happybubble/a;)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_2

    .line 60
    .line 61
    iget v1, p0, Lcom/xujiaji/happybubble/a$a;->c:I

    .line 62
    .line 63
    :cond_2
    int-to-float v1, v1

    .line 64
    add-float/2addr p1, v1

    .line 65
    invoke-virtual {p2, v0, p1}, Landroid/view/MotionEvent;->setLocation(FF)V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, Lcom/xujiaji/happybubble/a$a;->d:Lcom/xujiaji/happybubble/a;

    .line 69
    .line 70
    invoke-static {p1}, Lcom/xujiaji/happybubble/a;->c(Lcom/xujiaji/happybubble/a;)Landroid/app/Activity;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1, p2}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 83
    .line 84
    .line 85
    const/4 p1, 0x1

    .line 86
    return p1

    .line 87
    :cond_3
    return v1
.end method
