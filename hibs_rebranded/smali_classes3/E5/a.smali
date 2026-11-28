.class public LE5/a;
.super Li4/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Li4/b<",
        "Lcom/auraudio/music/tools/DspPluginItemInfo;",
        ">;"
    }
.end annotation


# static fields
.field public static d:Ljava/lang/String; = "enable"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Li4/b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public e()I
    .locals 1

    .line 1
    const v0, 0x7f0d0126

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public bridge synthetic m(Li4/a;Ljava/lang/Object;)V
    .locals 0
    .param p1    # Li4/a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    check-cast p2, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LE5/a;->t(Li4/a;Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public t(Li4/a;Lcom/auraudio/music/tools/DspPluginItemInfo;)V
    .locals 3
    .param p1    # Li4/a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lcom/auraudio/music/tools/DspPluginItemInfo;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a0298

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, v1}, Li4/h;->i(Landroid/view/View;I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/widget/TextView;

    .line 11
    .line 12
    invoke-virtual {p2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    iget-object p2, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 20
    .line 21
    const v0, 0x7f0a02aa

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p2, v0}, Li4/h;->i(Landroid/view/View;I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    check-cast p2, Landroid/widget/CheckBox;

    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const v1, 0x7f0804c4

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, p2, v1}, Lcom/auraudio/music/skinloader/a;->Y(Landroid/view/View;I)V

    .line 38
    .line 39
    .line 40
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {p1}, Li4/a;->c()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    sget-object v2, LE5/a;->d:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v0, v1, v2}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfoInt(ILjava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    const/4 v1, 0x1

    .line 55
    if-lt v0, v1, :cond_0

    .line 56
    .line 57
    invoke-virtual {p2, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    const/4 v0, 0x0

    .line 62
    invoke-virtual {p2, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 63
    .line 64
    .line 65
    :goto_0
    new-instance v0, LE5/a$a;

    .line 66
    .line 67
    invoke-direct {v0, p0, p1}, LE5/a$a;-><init>(LE5/a;Li4/a;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2, v0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method
