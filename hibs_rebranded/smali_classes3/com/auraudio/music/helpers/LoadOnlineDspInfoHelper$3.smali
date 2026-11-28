.class Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->showDescribeDialog(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

.field final synthetic val$tipDialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$3;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$3;->val$tipDialog:LP6/A;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$3;->val$tipDialog:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
