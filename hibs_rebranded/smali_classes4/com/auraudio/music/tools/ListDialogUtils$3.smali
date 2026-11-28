.class Lcom/auraudio/music/tools/ListDialogUtils$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/ListDialogUtils;->showDialog(ZLandroid/content/Context;Ljava/lang/String;Ljava/util/List;Landroid/widget/AdapterView$OnItemClickListener;ZZ)LP6/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$clickListener:Landroid/widget/AdapterView$OnItemClickListener;

.field final synthetic val$clicked_dismiss:Z

.field final synthetic val$mDialog:LP6/A;


# direct methods
.method public constructor <init>(Landroid/widget/AdapterView$OnItemClickListener;ZLP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/ListDialogUtils$3;->val$clickListener:Landroid/widget/AdapterView$OnItemClickListener;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/auraudio/music/tools/ListDialogUtils$3;->val$clicked_dismiss:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/ListDialogUtils$3;->val$mDialog:LP6/A;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 6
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
    iget-object v0, p0, Lcom/auraudio/music/tools/ListDialogUtils$3;->val$clickListener:Landroid/widget/AdapterView$OnItemClickListener;

    .line 2
    .line 3
    int-to-long v4, p3

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move v3, p3

    .line 7
    invoke-interface/range {v0 .. v5}, Landroid/widget/AdapterView$OnItemClickListener;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 8
    .line 9
    .line 10
    iget-boolean p1, p0, Lcom/auraudio/music/tools/ListDialogUtils$3;->val$clicked_dismiss:Z

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/tools/ListDialogUtils$3;->val$mDialog:LP6/A;

    .line 15
    .line 16
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
