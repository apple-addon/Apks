.class public Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;->N3(Landroid/widget/EditText;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/EditText;

.field public final synthetic b:I

.field public final synthetic c:Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;Landroid/widget/EditText;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$b;->a:Landroid/widget/EditText;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$b;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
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
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$b;->b:I

    .line 10
    .line 11
    if-lt p1, v0, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$b;->a:Landroid/widget/EditText;

    .line 2
    .line 3
    iget p2, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$b;->b:I

    .line 4
    .line 5
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/AudioOptionTool;->onEditTextTextChange(Landroid/widget/EditText;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
