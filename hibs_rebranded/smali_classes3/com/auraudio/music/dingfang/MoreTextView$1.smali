.class Lcom/auraudio/music/dingfang/MoreTextView$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/MoreTextView;->bindTextView(IFILjava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/MoreTextView;

.field final synthetic val$line:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/MoreTextView;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MoreTextView$1;->this$0:Lcom/auraudio/music/dingfang/MoreTextView;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/dingfang/MoreTextView$1;->val$line:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MoreTextView$1;->this$0:Lcom/auraudio/music/dingfang/MoreTextView;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auraudio/music/dingfang/MoreTextView;->expandView:Landroid/widget/ImageView;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/dingfang/MoreTextView;->contentView:Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/widget/TextView;->getLineCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget v2, p0, Lcom/auraudio/music/dingfang/MoreTextView$1;->val$line:I

    .line 12
    .line 13
    if-le v0, v2, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/16 v0, 0x8

    .line 18
    .line 19
    :goto_0
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
