.class Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;

.field final synthetic val$position:I

.field final synthetic val$type:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$2;->val$position:I

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$2;->val$type:I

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
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->access$200(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;)Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->access$200(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;)Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;

    .line 16
    .line 17
    iget v1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$2;->val$position:I

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->access$300(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget v0, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$2;->val$type:I

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setForceUseVolCtl(I)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
