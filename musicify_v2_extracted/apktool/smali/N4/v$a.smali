.class public final LN4/v$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/IBinder$DeathRecipient;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN4/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:Landroid/os/Messenger;

.field public final b:LN4/v$d;

.field public final c:Landroid/os/Messenger;

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public final h:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "LN4/m$c;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:LN4/v;


# direct methods
.method public constructor <init>(LN4/v;Landroid/os/Messenger;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN4/v$a;->i:LN4/v;

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput p1, p0, LN4/v$a;->d:I

    .line 8
    .line 9
    iput p1, p0, LN4/v$a;->e:I

    .line 10
    .line 11
    new-instance p1, Landroid/util/SparseArray;

    .line 12
    .line 13
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, LN4/v$a;->h:Landroid/util/SparseArray;

    .line 17
    .line 18
    iput-object p2, p0, LN4/v$a;->a:Landroid/os/Messenger;

    .line 19
    .line 20
    new-instance p1, LN4/v$d;

    .line 21
    .line 22
    invoke-direct {p1, p0}, LN4/v$d;-><init>(LN4/v$a;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, LN4/v$a;->b:LN4/v$d;

    .line 26
    .line 27
    new-instance p2, Landroid/os/Messenger;

    .line 28
    .line 29
    invoke-direct {p2, p1}, Landroid/os/Messenger;-><init>(Landroid/os/Handler;)V

    .line 30
    .line 31
    .line 32
    iput-object p2, p0, LN4/v$a;->c:Landroid/os/Messenger;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 6

    .line 1
    iget v2, p0, LN4/v$a;->d:I

    .line 2
    .line 3
    add-int/lit8 v0, v2, 0x1

    .line 4
    .line 5
    iput v0, p0, LN4/v$a;->d:I

    .line 6
    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v1, 0x5

    .line 9
    const/4 v4, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move v3, p1

    .line 12
    invoke-virtual/range {v0 .. v5}, LN4/v$a;->b(IIILandroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final b(IIILandroid/os/Bundle;Landroid/os/Bundle;)Z
    .locals 1

    .line 1
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput p1, v0, Landroid/os/Message;->what:I

    .line 6
    .line 7
    iput p2, v0, Landroid/os/Message;->arg1:I

    .line 8
    .line 9
    iput p3, v0, Landroid/os/Message;->arg2:I

    .line 10
    .line 11
    iput-object p4, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-virtual {v0, p5}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, LN4/v$a;->c:Landroid/os/Messenger;

    .line 17
    .line 18
    iput-object p1, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 19
    .line 20
    :try_start_0
    iget-object p0, p0, LN4/v$a;->a:Landroid/os/Messenger;

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Landroid/os/Messenger;->send(Landroid/os/Message;)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    return p0

    .line 27
    :catch_0
    const/4 p0, 0x0

    .line 28
    return p0
.end method

.method public final binderDied()V
    .locals 2

    .line 1
    iget-object v0, p0, LN4/v$a;->i:LN4/v;

    .line 2
    .line 3
    new-instance v1, LN4/v$a$a;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LN4/v$a$a;-><init>(LN4/v$a;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, v0, LN4/v;->k:LN4/v$c;

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final c(II)V
    .locals 7

    .line 1
    const-string v0, "volume"

    .line 2
    .line 3
    invoke-static {p2, v0}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v6

    .line 7
    iget v3, p0, LN4/v$a;->d:I

    .line 8
    .line 9
    add-int/lit8 p2, v3, 0x1

    .line 10
    .line 11
    iput p2, p0, LN4/v$a;->d:I

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v2, 0x7

    .line 15
    move-object v1, p0

    .line 16
    move v4, p1

    .line 17
    invoke-virtual/range {v1 .. v6}, LN4/v$a;->b(IIILandroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final d(II)V
    .locals 7

    .line 1
    const-string v0, "volume"

    .line 2
    .line 3
    invoke-static {p2, v0}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v6

    .line 7
    iget v3, p0, LN4/v$a;->d:I

    .line 8
    .line 9
    add-int/lit8 p2, v3, 0x1

    .line 10
    .line 11
    iput p2, p0, LN4/v$a;->d:I

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    const/16 v2, 0x8

    .line 15
    .line 16
    move-object v1, p0

    .line 17
    move v4, p1

    .line 18
    invoke-virtual/range {v1 .. v6}, LN4/v$a;->b(IIILandroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method
