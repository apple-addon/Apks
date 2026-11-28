.class Lcom/auraudio/music/tools/ListDialogUtils$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/ListDialogUtils;->showDialog(ZLandroid/content/Context;Ljava/lang/String;Ljava/util/List;Landroid/widget/AdapterView$OnItemClickListener;ZZ)LP6/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$mDialog:LP6/A;


# direct methods
.method public constructor <init>(LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/ListDialogUtils$2;->val$mDialog:LP6/A;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/ListDialogUtils$2;->val$mDialog:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
