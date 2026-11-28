.class public Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;->v2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/EditText;

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;Landroid/widget/EditText;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity$a;->b:Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity$a;->a:Landroid/widget/EditText;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity$a;Landroid/widget/EditText;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity$a;->b(Landroid/widget/EditText;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 5

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity$a;->a:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/4 v0, 0x4

    .line 16
    if-lt p1, v0, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity$a;->a:Landroid/widget/EditText;

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity$a;->a:Landroid/widget/EditText;

    .line 37
    .line 38
    new-instance v2, LB4/D4;

    .line 39
    .line 40
    invoke-direct {v2, p0, v1, p1}, LB4/D4;-><init>(Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity$a;Landroid/widget/EditText;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-wide/16 v3, 0x32

    .line 44
    .line 45
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 46
    .line 47
    .line 48
    :cond_0
    return-void
.end method

.method public final synthetic b(Landroid/widget/EditText;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/tools/TeenModeManager;->getInstance()Lcom/auraudio/music/tools/TeenModeManager;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/tools/TeenModeManager;->isTeenModeEnabled()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity$a;->b:Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;

    .line 17
    .line 18
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;->x3(Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity$a;->b:Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;

    .line 23
    .line 24
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;->y3(Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    return-void
.end method
