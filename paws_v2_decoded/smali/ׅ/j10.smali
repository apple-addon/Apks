.class public final synthetic Lׅ/j10;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic A:Lcom/maxmpz/widget/base/FastButton;

.field public final synthetic B:Lcom/maxmpz/audioplayer/dialogs/ExpiredActivity;

.field public final synthetic X:Lcom/maxmpz/widget/base/FastButton;

.field public final synthetic x:Lcom/maxmpz/widget/base/FastButton;


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/dialogs/ExpiredActivity;Lcom/maxmpz/widget/base/FastButton;Lcom/maxmpz/widget/base/FastButton;Lcom/maxmpz/widget/base/FastButton;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/j10;->B:Lcom/maxmpz/audioplayer/dialogs/ExpiredActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/j10;->A:Lcom/maxmpz/widget/base/FastButton;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/j10;->X:Lcom/maxmpz/widget/base/FastButton;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/j10;->x:Lcom/maxmpz/widget/base/FastButton;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    sget p1, Lcom/maxmpz/audioplayer/dialogs/ExpiredActivity;->g:I

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/j10;->A:Lcom/maxmpz/widget/base/FastButton;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lׅ/j10;->X:Lcom/maxmpz/widget/base/FastButton;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lׅ/j10;->x:Lcom/maxmpz/widget/base/FastButton;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lׅ/j10;->B:Lcom/maxmpz/audioplayer/dialogs/ExpiredActivity;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/DialogBehavior;->O(Z)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p1, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 30
    .line 31
    new-instance v1, Lׅ/Н;

    .line 32
    .line 33
    const/16 v2, 0x1b

    .line 34
    .line 35
    invoke-direct {v1, v2, p1}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    const-wide/16 v2, 0x1388

    .line 39
    .line 40
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 41
    .line 42
    .line 43
    return-void
.end method
