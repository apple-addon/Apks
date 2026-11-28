.class public Lcom/auraudio/music/Activity/PrameticEqualizerActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemSelectedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/PrameticEqualizerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public a:I

.field public b:LE4/a;

.field public final synthetic c:Lcom/auraudio/music/Activity/PrameticEqualizerActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/PrameticEqualizerActivity;LE4/a;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$b;->c:Lcom/auraudio/music/Activity/PrameticEqualizerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$b;->b:LE4/a;

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$b;->a:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onItemSelected(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$b;->b:LE4/a;

    .line 2
    .line 3
    check-cast p1, LE4/f;

    .line 4
    .line 5
    invoke-virtual {p1}, LE4/f;->y()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-ltz p3, :cond_0

    .line 14
    .line 15
    add-int/lit8 p1, p1, -0x1

    .line 16
    .line 17
    if-gt p3, p1, :cond_0

    .line 18
    .line 19
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget p2, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$b;->a:I

    .line 24
    .line 25
    iget-object p4, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$b;->b:LE4/a;

    .line 26
    .line 27
    invoke-virtual {p4}, LE4/a;->c()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p4

    .line 31
    invoke-virtual {p1, p2, p4, p3}, Lcom/hiby/music/sdk/util/DspUtil;->SetDspInfoInt(ILjava/lang/String;I)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public onNothingSelected(Landroid/widget/AdapterView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;)V"
        }
    .end annotation

    return-void
.end method
