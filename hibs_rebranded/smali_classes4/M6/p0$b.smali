.class public LM6/p0$b;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM6/p0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/p0;


# direct methods
.method public constructor <init>(LM6/p0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/p0$b;->a:LM6/p0;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 1

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_2

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p1, v0, :cond_1

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p1, v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p1, p0, LM6/p0$b;->a:LM6/p0;

    .line 14
    .line 15
    invoke-static {p1}, LM6/p0;->E1(LM6/p0;)Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const v0, 0x7f1307cb

    .line 20
    .line 21
    .line 22
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, LM6/p0$b;->a:LM6/p0;

    .line 26
    .line 27
    invoke-static {p1}, LM6/p0;->B1(LM6/p0;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object p1, p0, LM6/p0$b;->a:LM6/p0;

    .line 32
    .line 33
    invoke-static {p1}, LM6/p0;->C1(LM6/p0;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    iget-object p1, p0, LM6/p0$b;->a:LM6/p0;

    .line 38
    .line 39
    invoke-static {p1}, LM6/p0;->y1(LM6/p0;)Landroid/widget/Button;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const/4 v0, 0x0

    .line 44
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, LM6/p0$b;->a:LM6/p0;

    .line 48
    .line 49
    invoke-static {p1}, LM6/p0;->z1(LM6/p0;)LM6/p0$c;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_3

    .line 54
    .line 55
    iget-object p1, p0, LM6/p0$b;->a:LM6/p0;

    .line 56
    .line 57
    invoke-static {p1}, LM6/p0;->z1(LM6/p0;)LM6/p0$c;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iget-object v0, p0, LM6/p0$b;->a:LM6/p0;

    .line 62
    .line 63
    invoke-static {v0}, LM6/p0;->A1(LM6/p0;)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    invoke-interface {p1, v0}, LM6/p0$c;->B0(I)V

    .line 68
    .line 69
    .line 70
    :cond_3
    iget-object p1, p0, LM6/p0$b;->a:LM6/p0;

    .line 71
    .line 72
    invoke-static {p1}, LM6/p0;->B1(LM6/p0;)V

    .line 73
    .line 74
    .line 75
    :goto_0
    return-void
.end method
