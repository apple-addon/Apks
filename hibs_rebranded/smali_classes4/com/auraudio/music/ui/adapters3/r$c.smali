.class public Lcom/auraudio/music/ui/adapters3/r$c;
.super Landroidx/recyclerview/widget/RecyclerView$E;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters3/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/widget/TextView;

.field public c:Landroid/widget/CheckBox;

.field public d:Landroid/widget/RelativeLayout;

.field public final synthetic e:Lcom/auraudio/music/ui/adapters3/r;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters3/r;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/r$c;->e:Lcom/auraudio/music/ui/adapters3/r;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$E;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters3/r$c;->a:Landroid/view/View;

    .line 7
    .line 8
    const p1, 0x7f0a0427

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroid/widget/TextView;

    .line 16
    .line 17
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/r$c;->b:Landroid/widget/TextView;

    .line 18
    .line 19
    const p1, 0x7f0a0326

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Landroid/widget/CheckBox;

    .line 27
    .line 28
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/r$c;->c:Landroid/widget/CheckBox;

    .line 29
    .line 30
    const p1, 0x7f0a016f

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 38
    .line 39
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/r$c;->d:Landroid/widget/RelativeLayout;

    .line 40
    .line 41
    return-void
.end method
