.class public Lcom/xujiaji/happybubble/a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/xujiaji/happybubble/a;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public final synthetic c:Lcom/xujiaji/happybubble/a;


# direct methods
.method public constructor <init>(Lcom/xujiaji/happybubble/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/xujiaji/happybubble/a$b;->c:Lcom/xujiaji/happybubble/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/xujiaji/happybubble/a$b;->a:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/xujiaji/happybubble/a$b;->c:Lcom/xujiaji/happybubble/a;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/xujiaji/happybubble/a;->d(Lcom/xujiaji/happybubble/a;)Lcom/xujiaji/happybubble/BubbleLayout;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    iget v0, p0, Lcom/xujiaji/happybubble/a$b;->b:I

    .line 16
    .line 17
    iget-object v1, p0, Lcom/xujiaji/happybubble/a$b;->c:Lcom/xujiaji/happybubble/a;

    .line 18
    .line 19
    invoke-static {v1}, Lcom/xujiaji/happybubble/a;->d(Lcom/xujiaji/happybubble/a;)Lcom/xujiaji/happybubble/BubbleLayout;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-ne v0, v1, :cond_0

    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/xujiaji/happybubble/a$b;->c:Lcom/xujiaji/happybubble/a;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/xujiaji/happybubble/a;->e(Lcom/xujiaji/happybubble/a;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/xujiaji/happybubble/a$b;->c:Lcom/xujiaji/happybubble/a;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/xujiaji/happybubble/a;->d(Lcom/xujiaji/happybubble/a;)Lcom/xujiaji/happybubble/BubbleLayout;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iput v0, p0, Lcom/xujiaji/happybubble/a$b;->a:I

    .line 46
    .line 47
    iget-object v0, p0, Lcom/xujiaji/happybubble/a$b;->c:Lcom/xujiaji/happybubble/a;

    .line 48
    .line 49
    invoke-static {v0}, Lcom/xujiaji/happybubble/a;->d(Lcom/xujiaji/happybubble/a;)Lcom/xujiaji/happybubble/BubbleLayout;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    iput v0, p0, Lcom/xujiaji/happybubble/a$b;->b:I

    .line 58
    .line 59
    return-void
.end method
