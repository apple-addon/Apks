.class Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->showDescribeDialog(Landroid/widget/ImageView;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

.field final synthetic val$describeList2:LH4/i;

.field final synthetic val$pos:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;LH4/i;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$2;->val$describeList2:LH4/i;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$2;->val$pos:I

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
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$2;->val$describeList2:LH4/i;

    .line 4
    .line 5
    iget v1, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$2;->val$pos:I

    .line 6
    .line 7
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->access$000(Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;LH4/i;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
