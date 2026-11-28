.class public final LN4/e$d$a;
.super Landroid/os/Handler;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN4/e$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:LN4/e$d;


# direct methods
.method public constructor <init>(LN4/e$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN4/e$d$a;->a:LN4/e$d;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 4

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    iget v1, p1, Landroid/os/Message;->arg1:I

    .line 4
    .line 5
    iget-object v2, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/os/Message;->peekData()Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p0, p0, LN4/e$d$a;->a:LN4/e$d;

    .line 12
    .line 13
    iget-object v3, p0, LN4/e$d;->j:Landroid/util/SparseArray;

    .line 14
    .line 15
    invoke-virtual {v3, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, LN4/m$c;

    .line 20
    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p0, p0, LN4/e$d;->j:Landroid/util/SparseArray;

    .line 25
    .line 26
    invoke-virtual {p0, v1}, Landroid/util/SparseArray;->remove(I)V

    .line 27
    .line 28
    .line 29
    const/4 p0, 0x3

    .line 30
    if-eq v0, p0, :cond_3

    .line 31
    .line 32
    const/4 p0, 0x4

    .line 33
    if-eq v0, p0, :cond_1

    .line 34
    .line 35
    :goto_0
    return-void

    .line 36
    :cond_1
    if-nez p1, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    const-string p0, "error"

    .line 40
    .line 41
    invoke-virtual {p1, p0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    :goto_1
    check-cast v2, Landroid/os/Bundle;

    .line 45
    .line 46
    invoke-virtual {v3, v2}, LN4/m$c;->a(Landroid/os/Bundle;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_3
    check-cast v2, Landroid/os/Bundle;

    .line 51
    .line 52
    invoke-virtual {v3, v2}, LN4/m$c;->b(Landroid/os/Bundle;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method
