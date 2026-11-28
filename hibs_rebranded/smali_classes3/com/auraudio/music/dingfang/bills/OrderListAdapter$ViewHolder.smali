.class Lcom/auraudio/music/dingfang/bills/OrderListAdapter$ViewHolder;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/bills/OrderListAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ViewHolder"
.end annotation


# instance fields
.field bill_creat_time:Landroid/widget/TextView;

.field bill_no:Landroid/widget/TextView;

.field bill_status:Landroid/widget/TextView;

.field commodity_list:Landroid/widget/LinearLayout;

.field paymen_method:Landroid/widget/TextView;

.field final synthetic this$0:Lcom/auraudio/music/dingfang/bills/OrderListAdapter;

.field total_fee:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/bills/OrderListAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListAdapter$ViewHolder;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
