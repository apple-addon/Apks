.class public final Lׅ/i11;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/au1;
.implements Landroid/content/ServiceConnection;


# instance fields
.field public final synthetic В:Lׅ/j11;


# direct methods
.method public constructor <init>(Lׅ/j11;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/i11;->В:Lׅ/j11;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 2

    .line 1
    new-instance p1, Lׅ/ka;

    .line 2
    .line 3
    const/16 v0, 0x15

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/i11;->В:Lׅ/j11;

    .line 6
    .line 7
    invoke-direct {p1, v1, v0, p2}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 2

    .line 1
    new-instance p1, Lׅ/f50;

    .line 2
    .line 3
    const/16 v0, 0x18

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/i11;->В:Lׅ/j11;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1}, Lׅ/f50;-><init>(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final В()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/i11;->В:Lׅ/j11;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/j11;->X()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lׅ/j11;->х()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
