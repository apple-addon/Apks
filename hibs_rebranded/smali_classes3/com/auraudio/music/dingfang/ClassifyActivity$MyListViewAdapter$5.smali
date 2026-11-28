.class Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->showPaySongDialog(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

.field final synthetic val$mDialog:LP6/A;

.field final synthetic val$mpos:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;LP6/A;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$5;->this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$5;->val$mDialog:LP6/A;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$5;->val$mpos:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$5;->val$mDialog:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$5;->this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 7
    .line 8
    iget v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$5;->val$mpos:I

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->paysong(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
