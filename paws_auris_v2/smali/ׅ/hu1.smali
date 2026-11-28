.class public final synthetic Lׅ/hu1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/os/IBinder$DeathRecipient;


# instance fields
.field public final synthetic В:Lׅ/iu1;


# direct methods
.method public synthetic constructor <init>(Lׅ/iu1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/hu1;->В:Lׅ/iu1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final binderDied()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/hu1;->В:Lׅ/iu1;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/iu1;->X:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v1, 0x1

    .line 9
    iput-boolean v1, v0, Lׅ/iu1;->X:Z

    .line 10
    .line 11
    sget-object v1, Lׅ/iu1;->x:Landroid/os/Handler;

    .line 12
    .line 13
    new-instance v2, Lׅ/pi1;

    .line 14
    .line 15
    const/16 v3, 0x14

    .line 16
    .line 17
    invoke-direct {v2, v3, v0}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method
