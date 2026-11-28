.class Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->showPayAlbumDialog(ID)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

.field final synthetic val$mDialog:LP6/A;

.field final synthetic val$mpos:I

.field final synthetic val$price:D


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;LP6/A;ID)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$7;->this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$7;->val$mDialog:LP6/A;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$7;->val$mpos:I

    .line 6
    .line 7
    iput-wide p4, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$7;->val$price:D

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$7;->val$mDialog:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$7;->this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 7
    .line 8
    iget v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$7;->val$mpos:I

    .line 9
    .line 10
    iget-wide v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$7;->val$price:D

    .line 11
    .line 12
    invoke-virtual {p1, v0, v1, v2}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->payAlbum(ID)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
