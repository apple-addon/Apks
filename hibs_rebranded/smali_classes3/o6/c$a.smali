.class public Lo6/c$a;
.super Landroidx/recyclerview/widget/RecyclerView$E;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo6/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public a:Landroid/widget/RelativeLayout;

.field public b:Landroid/widget/RelativeLayout;

.field public c:Landroid/widget/TextView;

.field public d:Landroid/widget/TextView;

.field public e:Lcom/auraudio/music/ui/widgets/BlockingImageView;

.field public f:Landroid/widget/CheckBox;

.field public final synthetic g:Lo6/c;


# direct methods
.method public constructor <init>(Lo6/c;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo6/c$a;->g:Lo6/c;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$E;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    const p1, 0x7f0a0469

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 14
    .line 15
    iput-object p1, p0, Lo6/c$a;->a:Landroid/widget/RelativeLayout;

    .line 16
    .line 17
    const p1, 0x7f0a0019

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Landroid/widget/TextView;

    .line 25
    .line 26
    iput-object p1, p0, Lo6/c$a;->d:Landroid/widget/TextView;

    .line 27
    .line 28
    const p1, 0x7f0a0016

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Landroid/widget/TextView;

    .line 36
    .line 37
    iput-object p1, p0, Lo6/c$a;->c:Landroid/widget/TextView;

    .line 38
    .line 39
    const p1, 0x7f0a0017

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 47
    .line 48
    iput-object p1, p0, Lo6/c$a;->e:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 49
    .line 50
    const p1, 0x7f0a016d

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Landroid/widget/CheckBox;

    .line 58
    .line 59
    iput-object p1, p0, Lo6/c$a;->f:Landroid/widget/CheckBox;

    .line 60
    .line 61
    const p1, 0x7f0a00d1

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 69
    .line 70
    iput-object p1, p0, Lo6/c$a;->b:Landroid/widget/RelativeLayout;

    .line 71
    .line 72
    return-void
.end method
