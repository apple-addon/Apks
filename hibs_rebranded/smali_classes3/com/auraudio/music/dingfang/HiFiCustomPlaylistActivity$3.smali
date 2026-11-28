.class Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->initContentUI(Landroid/content/Context;LP6/A;Landroid/widget/EditText;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$editText:Landroid/widget/EditText;

.field final synthetic val$tv_CurrentCount:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;Landroid/widget/EditText;Landroid/widget/TextView;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$3;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$3;->val$editText:Landroid/widget/EditText;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$3;->val$tv_CurrentCount:Landroid/widget/TextView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$3;->val$context:Landroid/content/Context;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/16 v0, 0x14

    .line 10
    .line 11
    if-lt p1, v0, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$3;->val$context:Landroid/content/Context;

    .line 14
    .line 15
    const v0, 0x7f1302c1

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$3;->val$editText:Landroid/widget/EditText;

    .line 2
    .line 3
    const/16 p2, 0x14

    .line 4
    .line 5
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->onEditTextTextChangeInCreatePlaylist(Landroid/widget/EditText;I)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$3;->val$tv_CurrentCount:Landroid/widget/TextView;

    .line 9
    .line 10
    new-instance p2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object p3, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$3;->val$editText:Landroid/widget/EditText;

    .line 16
    .line 17
    invoke-virtual {p3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string p3, ""

    .line 29
    .line 30
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method
