.class public Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;)V

    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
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
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->u3(Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;)Lt5/u;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1, p3}, Lt5/u;->listViewOnItemClick(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
