.class public Lcom/auraudio/music/ui/adapters3/m$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters3/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public a:Landroid/widget/TextView;

.field public b:Landroid/widget/TextView;

.field public c:Lcom/kyleduo/switchbutton/SwitchButton;

.field public d:Landroid/widget/LinearLayout;

.field public e:I

.field public final synthetic f:Lcom/auraudio/music/ui/adapters3/m;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters3/m;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/m$e;->f:Lcom/auraudio/music/ui/adapters3/m;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const p1, 0x7f0a0558

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Landroid/widget/TextView;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/m$e;->a:Landroid/widget/TextView;

    .line 16
    .line 17
    const p1, 0x7f0a0559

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
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/m$e;->b:Landroid/widget/TextView;

    .line 27
    .line 28
    const p1, 0x7f0a0168

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lcom/kyleduo/switchbutton/SwitchButton;

    .line 36
    .line 37
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 38
    .line 39
    const p1, 0x7f0a0381

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Landroid/widget/LinearLayout;

    .line 47
    .line 48
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/m$e;->d:Landroid/widget/LinearLayout;

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/adapters3/m$e;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public b(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/adapters3/m$e;->e:I

    .line 2
    .line 3
    return-void
.end method
