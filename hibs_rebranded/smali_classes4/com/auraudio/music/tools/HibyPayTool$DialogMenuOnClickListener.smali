.class Lcom/auraudio/music/tools/HibyPayTool$DialogMenuOnClickListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/HibyPayTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DialogMenuOnClickListener"
.end annotation


# instance fields
.field private activity:Landroid/app/Activity;

.field final synthetic this$0:Lcom/auraudio/music/tools/HibyPayTool;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/HibyPayTool;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$DialogMenuOnClickListener;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/HibyPayTool$DialogMenuOnClickListener;->activity:Landroid/app/Activity;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sparse-switch v0, :sswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :sswitch_0
    iget-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$DialogMenuOnClickListener;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool$DialogMenuOnClickListener;->activity:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/HibyPayTool;->access$800(Lcom/auraudio/music/tools/HibyPayTool;Landroid/app/Activity;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$DialogMenuOnClickListener;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/tools/HibyPayTool;->dismissPayDialog()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :sswitch_1
    iget-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$DialogMenuOnClickListener;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/tools/HibyPayTool;->dismissPayDialog()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :sswitch_2
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Ljava/util/List;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/tools/HibyPayTool$DialogMenuOnClickListener;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    .line 35
    .line 36
    iget-object v2, p0, Lcom/auraudio/music/tools/HibyPayTool$DialogMenuOnClickListener;->activity:Landroid/app/Activity;

    .line 37
    .line 38
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    invoke-virtual {v1, v2, v0, p1}, Lcom/auraudio/music/tools/HibyPayTool;->payAndAddBill(Landroid/app/Activity;Ljava/util/List;I)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$DialogMenuOnClickListener;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/auraudio/music/tools/HibyPayTool;->dismissPayDialog()V

    .line 48
    .line 49
    .line 50
    :goto_0
    return-void

    .line 51
    :sswitch_data_0
    .sparse-switch
        0x7f0a009c -> :sswitch_2
        0x7f0a0256 -> :sswitch_1
        0x7f0a031a -> :sswitch_0
        0x7f0a0a0f -> :sswitch_2
    .end sparse-switch
.end method
