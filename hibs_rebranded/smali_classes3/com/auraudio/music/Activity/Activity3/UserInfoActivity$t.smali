.class public Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->q4(LP6/A;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/EditText;

.field public final synthetic b:I

.field public final synthetic c:Landroid/widget/TextView;

.field public final synthetic d:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;Landroid/widget/EditText;ILandroid/widget/TextView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$t;->d:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$t;->a:Landroid/widget/EditText;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$t;->b:I

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$t;->c:Landroid/widget/TextView;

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
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$t;->b:I

    .line 10
    .line 11
    if-lt p1, v0, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$t;->d:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$t;->d:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$t;->a:Landroid/widget/EditText;

    .line 4
    .line 5
    iget p3, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$t;->b:I

    .line 6
    .line 7
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->V3(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;Landroid/widget/EditText;I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$t;->c:Landroid/widget/TextView;

    .line 11
    .line 12
    new-instance p2, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object p3, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$t;->a:Landroid/widget/EditText;

    .line 18
    .line 19
    invoke-virtual {p3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 24
    .line 25
    .line 26
    move-result p3

    .line 27
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p3, ""

    .line 31
    .line 32
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
