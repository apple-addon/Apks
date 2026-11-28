.class Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->initView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;

.field final synthetic val$status:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity$2;->this$0:Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity$2;->val$status:I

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
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity$2;->this$0:Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->access$000(Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity$2;->this$0:Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity$2;->this$0:Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->access$100(Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string v0, "a3b4c5d6e7f8g9"

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    new-instance v0, Lcom/auraudio/music/smartplayer/event/PayResultEvent;

    .line 30
    .line 31
    iget v1, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity$2;->val$status:I

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    if-ne v1, v2, :cond_0

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v1, 0x0

    .line 39
    :goto_0
    const-string v2, "SONY"

    .line 40
    .line 41
    invoke-direct {v0, v2, v1}, Lcom/auraudio/music/smartplayer/event/PayResultEvent;-><init>(Ljava/lang/String;Z)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    return-void
.end method
