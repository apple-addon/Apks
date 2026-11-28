.class public Lm6/s$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/s;->w2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lm6/s;


# direct methods
.method public constructor <init>(Lm6/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/s$h;->a:Lm6/s;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lm6/s$h;->a:Lm6/s;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Lm6/s;->c2(Lm6/s;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lm6/s$h;->a:Lm6/s;

    .line 8
    .line 9
    invoke-static {p1}, Lm6/s;->Z1(Lm6/s;)Landroid/os/Handler;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-virtual {p1, v0}, Landroid/os/Handler;->hasMessages(I)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, Lm6/s$h;->a:Lm6/s;

    .line 21
    .line 22
    invoke-static {p1}, Lm6/s;->Z1(Lm6/s;)Landroid/os/Handler;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method
