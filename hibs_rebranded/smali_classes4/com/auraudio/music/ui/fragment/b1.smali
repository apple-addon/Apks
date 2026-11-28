.class public Lcom/auraudio/music/ui/fragment/b1;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


# instance fields
.field public a:Landroid/view/View;

.field public b:Lcom/auraudio/music/ui/widgets/UserInfoItem;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0

    .line 1
    const p2, 0x7f0d0259

    .line 2
    .line 3
    .line 4
    const/4 p3, 0x0

    .line 5
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/b1;->a:Landroid/view/View;

    .line 10
    .line 11
    const p2, 0x7f0a029c

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/auraudio/music/ui/widgets/UserInfoItem;

    .line 19
    .line 20
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/b1;->b:Lcom/auraudio/music/ui/widgets/UserInfoItem;

    .line 21
    .line 22
    new-instance p2, Lcom/auraudio/music/ui/fragment/b1$a;

    .line 23
    .line 24
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/fragment/b1$a;-><init>(Lcom/auraudio/music/ui/fragment/b1;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/b1;->a:Landroid/view/View;

    .line 31
    .line 32
    return-object p1
.end method
