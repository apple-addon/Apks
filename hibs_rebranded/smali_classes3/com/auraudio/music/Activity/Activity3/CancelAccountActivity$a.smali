.class public Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$a;
.super Lcom/auraudio/music/tools/OnMultiClickListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->initListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/tools/OnMultiClickListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onMultiClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->w3(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;)Landroid/widget/CheckBox;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;

    .line 14
    .line 15
    const v0, 0x7f1301e4

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;

    .line 23
    .line 24
    invoke-static {p1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;

    .line 31
    .line 32
    const v0, 0x7f130158

    .line 33
    .line 34
    .line 35
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;

    .line 40
    .line 41
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->x3(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const-string v0, "email"

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_2

    .line 52
    .line 53
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;

    .line 54
    .line 55
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->y3(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->z3(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;)V

    .line 62
    .line 63
    .line 64
    :goto_0
    return-void
.end method
