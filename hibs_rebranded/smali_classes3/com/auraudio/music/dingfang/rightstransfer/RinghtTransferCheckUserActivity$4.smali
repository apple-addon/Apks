.class Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->initPasswordShowSwitch()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$4;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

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
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$4;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->access$100(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)Landroid/widget/EditText;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/widget/TextView;->getSelectionEnd()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$4;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->access$200(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    xor-int/lit8 v1, v1, 0x1

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->access$202(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;Z)Z

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$4;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->access$200(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$4;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->access$100(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)Landroid/widget/EditText;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {}, Landroid/text/method/HideReturnsTransformationMethod;->getInstance()Landroid/text/method/HideReturnsTransformationMethod;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$4;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 45
    .line 46
    invoke-static {v0}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->access$100(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)Landroid/widget/EditText;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$4;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 58
    .line 59
    invoke-static {v0}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->access$100(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)Landroid/widget/EditText;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Landroid/widget/TextView;->length()I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-le p1, v0, :cond_1

    .line 68
    .line 69
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$4;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 70
    .line 71
    invoke-static {p1}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->access$100(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)Landroid/widget/EditText;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, Landroid/widget/TextView;->length()I

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$4;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 80
    .line 81
    invoke-static {v0}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->access$100(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)Landroid/widget/EditText;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setSelection(I)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$4;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 89
    .line 90
    invoke-static {p1}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->access$200(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->access$300(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;Z)V

    .line 95
    .line 96
    .line 97
    return-void
.end method
