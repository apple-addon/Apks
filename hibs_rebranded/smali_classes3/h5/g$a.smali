.class public Lh5/g$a;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh5/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lh5/g;


# direct methods
.method public constructor <init>(Lh5/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh5/g$a;->a:Lh5/g;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 2
    .line 3
    .line 4
    iget p1, p1, Landroid/os/Message;->what:I

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object p1, p0, Lh5/g$a;->a:Lh5/g;

    .line 10
    .line 11
    invoke-static {p1}, Lh5/g;->e(Lh5/g;)Landroid/app/NotificationManager;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 v0, 0x0

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iget-object p1, p0, Lh5/g$a;->a:Lh5/g;

    .line 19
    .line 20
    iget-object v1, p1, Lh5/g;->j:LH/D$n;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-static {p1}, Lh5/g;->e(Lh5/g;)Landroid/app/NotificationManager;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object v1, p0, Lh5/g$a;->a:Lh5/g;

    .line 29
    .line 30
    iget-object v1, v1, Lh5/g;->j:LH/D$n;

    .line 31
    .line 32
    invoke-virtual {v1}, LH/D$n;->h()Landroid/app/Notification;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {p1, v0, v1}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iget p1, p1, Lh5/i;->c:I

    .line 44
    .line 45
    if-gtz p1, :cond_2

    .line 46
    .line 47
    iget-object p1, p0, Lh5/g$a;->a:Lh5/g;

    .line 48
    .line 49
    invoke-static {p1}, Lh5/g;->e(Lh5/g;)Landroid/app/NotificationManager;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_2

    .line 54
    .line 55
    iget-object p1, p0, Lh5/g$a;->a:Lh5/g;

    .line 56
    .line 57
    invoke-static {p1}, Lh5/g;->e(Lh5/g;)Landroid/app/NotificationManager;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1, v0}, Landroid/app/NotificationManager;->cancel(I)V

    .line 62
    .line 63
    .line 64
    :cond_2
    :goto_0
    return-void
.end method
