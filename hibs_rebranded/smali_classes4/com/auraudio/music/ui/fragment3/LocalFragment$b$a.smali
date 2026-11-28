.class public Lcom/auraudio/music/ui/fragment3/LocalFragment$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnKeyListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment3/LocalFragment$b;->onFocusChange(Landroid/view/View;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment3/LocalFragment$b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment3/LocalFragment$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$b$a;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment$b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onKey(Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    const/16 v0, 0x14

    .line 12
    .line 13
    const/16 v1, 0x21

    .line 14
    .line 15
    if-ne p2, v0, :cond_0

    .line 16
    .line 17
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    new-instance p2, LH4/D;

    .line 22
    .line 23
    sget-object p3, LH4/D;->r:Ljava/lang/String;

    .line 24
    .line 25
    invoke-direct {p2, p3, v1}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    const/16 v0, 0x16

    .line 37
    .line 38
    if-ne p2, v0, :cond_1

    .line 39
    .line 40
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    new-instance p3, LH4/D;

    .line 45
    .line 46
    sget-object v0, LH4/D;->r:Ljava/lang/String;

    .line 47
    .line 48
    invoke-direct {p3, v0, v1}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, p3}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$b$a;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment$b;

    .line 55
    .line 56
    iget-object p2, p2, Lcom/auraudio/music/ui/fragment3/LocalFragment$b;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 57
    .line 58
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->z1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$b$a;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment$b;

    .line 63
    .line 64
    iget-object p3, p3, Lcom/auraudio/music/ui/fragment3/LocalFragment$b;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 65
    .line 66
    invoke-static {p3}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->y1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Ljava/util/HashMap;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    invoke-virtual {p2, p3, p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->setRightViewGetFocus(Ljava/util/HashMap;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    const/16 p3, 0x15

    .line 79
    .line 80
    if-ne p2, p3, :cond_2

    .line 81
    .line 82
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$b$a;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment$b;

    .line 83
    .line 84
    iget-object p2, p2, Lcom/auraudio/music/ui/fragment3/LocalFragment$b;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 85
    .line 86
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->z1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$b$a;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment$b;

    .line 91
    .line 92
    iget-object p3, p3, Lcom/auraudio/music/ui/fragment3/LocalFragment$b;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 93
    .line 94
    invoke-static {p3}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->y1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Ljava/util/HashMap;

    .line 95
    .line 96
    .line 97
    move-result-object p3

    .line 98
    invoke-virtual {p2, p3, p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->setLeftViewGetFocus(Ljava/util/HashMap;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 102
    return p1
.end method
