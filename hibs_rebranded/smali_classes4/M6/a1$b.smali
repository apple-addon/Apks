.class public LM6/a1$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/a1;->x1(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/a1;


# direct methods
.method public constructor <init>(LM6/a1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/a1$b;->a:LM6/a1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFocusChange(Landroid/view/View;Z)V
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, LM6/a1$b;->a:LM6/a1;

    .line 4
    .line 5
    iget-object v0, p2, LM6/a1;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 6
    .line 7
    invoke-static {p2}, LM6/a1;->y1(LM6/a1;)Ljava/util/HashMap;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0, p2, v1}, Lcom/auraudio/music/Presenter/ListFragmentPresenter;->setCurrentView(Ljava/util/HashMap;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const p2, 0x7f0600ca

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundResource(I)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const p2, 0x7f0603dc

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundResource(I)V

    .line 31
    .line 32
    .line 33
    :goto_0
    new-instance p2, LM6/a1$b$a;

    .line 34
    .line 35
    invoke-direct {p2, p0}, LM6/a1$b$a;-><init>(LM6/a1$b;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method
