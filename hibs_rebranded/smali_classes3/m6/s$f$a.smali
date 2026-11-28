.class public Lm6/s$f$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/R1$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/s$f;->a(Lorg/json/JSONObject;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lm6/s$f;


# direct methods
.method public constructor <init>(Lm6/s$f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/s$f$a;->a:Lm6/s$f;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCancel()V
    .locals 2

    .line 1
    iget-object v0, p0, Lm6/s$f$a;->a:Lm6/s$f;

    .line 2
    .line 3
    iget-object v0, v0, Lm6/s$f;->a:Lm6/s;

    .line 4
    .line 5
    invoke-static {v0}, Lm6/s;->Z1(Lm6/s;)Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lm6/s$f$a;->a:Lm6/s$f;

    .line 17
    .line 18
    iget-object v0, v0, Lm6/s$f;->a:Lm6/s;

    .line 19
    .line 20
    invoke-static {v0}, Lm6/s;->Z1(Lm6/s;)Landroid/os/Handler;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public onComplete()V
    .locals 3

    .line 1
    iget-object v0, p0, Lm6/s$f$a;->a:Lm6/s$f;

    .line 2
    .line 3
    iget-object v0, v0, Lm6/s$f;->a:Lm6/s;

    .line 4
    .line 5
    invoke-static {v0}, Lm6/s;->E1(Lm6/s;)Landroid/widget/ProgressBar;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lm6/s$f$a;->a:Lm6/s$f;

    .line 14
    .line 15
    iget-object v0, v0, Lm6/s$f;->a:Lm6/s;

    .line 16
    .line 17
    invoke-static {v0}, Lm6/s;->X1(Lm6/s;)Landroid/widget/RelativeLayout;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/16 v2, 0x8

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lm6/s$f$a;->a:Lm6/s$f;

    .line 27
    .line 28
    iget-object v0, v0, Lm6/s$f;->a:Lm6/s;

    .line 29
    .line 30
    invoke-static {v0}, Lm6/s;->Z1(Lm6/s;)Landroid/os/Handler;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public onException(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lm6/s$f$a;->a:Lm6/s$f;

    .line 2
    .line 3
    iget-object p1, p1, Lm6/s$f;->a:Lm6/s;

    .line 4
    .line 5
    invoke-static {p1}, Lm6/s;->Z1(Lm6/s;)Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p1, v0}, Landroid/os/Handler;->hasMessages(I)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lm6/s$f$a;->a:Lm6/s$f;

    .line 17
    .line 18
    iget-object p1, p1, Lm6/s$f;->a:Lm6/s;

    .line 19
    .line 20
    invoke-static {p1}, Lm6/s;->Z1(Lm6/s;)Landroid/os/Handler;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method
