.class public LM6/a1$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnKeyListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/a1$b;->onFocusChange(Landroid/view/View;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/a1$b;


# direct methods
.method public constructor <init>(LM6/a1$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/a1$b$a;->a:LM6/a1$b;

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
    .locals 1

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
    const/16 v0, 0x16

    .line 12
    .line 13
    if-ne p2, v0, :cond_0

    .line 14
    .line 15
    iget-object p2, p0, LM6/a1$b$a;->a:LM6/a1$b;

    .line 16
    .line 17
    iget-object p2, p2, LM6/a1$b;->a:LM6/a1;

    .line 18
    .line 19
    iget-object p3, p2, LM6/a1;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 20
    .line 21
    invoke-static {p2}, LM6/a1;->y1(LM6/a1;)Ljava/util/HashMap;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p3, p2, p1}, Lcom/auraudio/music/Presenter/ListFragmentPresenter;->setRightViewGetFocus(Ljava/util/HashMap;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    const/16 p3, 0x15

    .line 34
    .line 35
    if-ne p2, p3, :cond_1

    .line 36
    .line 37
    iget-object p2, p0, LM6/a1$b$a;->a:LM6/a1$b;

    .line 38
    .line 39
    iget-object p2, p2, LM6/a1$b;->a:LM6/a1;

    .line 40
    .line 41
    iget-object p3, p2, LM6/a1;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 42
    .line 43
    invoke-static {p2}, LM6/a1;->y1(LM6/a1;)Ljava/util/HashMap;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p3, p2, p1}, Lcom/auraudio/music/Presenter/ListFragmentPresenter;->setLeftViewGetFocus(Ljava/util/HashMap;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 51
    return p1
.end method
