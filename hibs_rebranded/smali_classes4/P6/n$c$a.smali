.class public LP6/n$c$a;
.super Landroidx/recyclerview/widget/RecyclerView$E;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP6/n$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public a:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

.field public b:Landroid/widget/CheckBox;

.field public final synthetic c:LP6/n$c;


# direct methods
.method public constructor <init>(LP6/n$c;Landroid/view/View;)V
    .locals 1
    .param p1    # LP6/n$c;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, LP6/n$c$a;->c:LP6/n$c;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$E;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    const p1, 0x7f0a022f

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 14
    .line 15
    iput-object p1, p0, LP6/n$c$a;->a:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 16
    .line 17
    const p1, 0x7f0a0145

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Landroid/widget/CheckBox;

    .line 25
    .line 26
    iput-object p1, p0, LP6/n$c$a;->b:Landroid/widget/CheckBox;

    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object p2, p0, LP6/n$c$a;->b:Landroid/widget/CheckBox;

    .line 33
    .line 34
    const v0, 0x7f0804c4

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 38
    .line 39
    .line 40
    return-void
.end method
