.class public LM6/K0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/K0;->c2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/K0;


# direct methods
.method public constructor <init>(LM6/K0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/K0$a;->a:LM6/K0;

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
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, LM6/K0$a;->a:LM6/K0;

    .line 4
    .line 5
    invoke-static {p2}, LM6/K0;->B1(LM6/K0;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const v0, 0x7f0600ca

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2, v0}, Landroid/view/View;->setBackgroundResource(I)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p2, p0, LM6/K0$a;->a:LM6/K0;

    .line 17
    .line 18
    invoke-static {p2}, LM6/K0;->B1(LM6/K0;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-static {v0, v0, v0, v0}, Landroid/graphics/Color;->argb(IIII)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {p2, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 28
    .line 29
    .line 30
    :goto_0
    new-instance p2, LM6/K0$a$a;

    .line 31
    .line 32
    invoke-direct {p2, p0}, LM6/K0$a$a;-><init>(LM6/K0$a;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
