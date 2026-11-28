.class public Lcom/maxmpz/audioplayer/widget/VisPanelItemView;
.super Lcom/maxmpz/widget/player/list/TextItemView;
.source "_"


# instance fields
.field public q0:Lcom/maxmpz/widget/base/FastCheckBoxOnly;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/widget/player/list/TextItemView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->W:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final v1(Landroid/view/View;I)V
    .locals 1

    .line 1
    const v0, 0x7f0d029c

    .line 2
    .line 3
    .line 4
    if-ne p2, v0, :cond_0

    .line 5
    .line 6
    check-cast p1, Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelItemView;->q0:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 9
    .line 10
    :cond_0
    return-void
.end method
