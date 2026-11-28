.class public final LK4/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LK4/g$j;

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:I

.field public final synthetic e:LK4/g$i;


# direct methods
.method public constructor <init>(LK4/g$i;LK4/g$j;ILjava/lang/String;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK4/s;->e:LK4/g$i;

    .line 5
    .line 6
    iput-object p2, p0, LK4/s;->a:LK4/g$j;

    .line 7
    .line 8
    iput p3, p0, LK4/s;->b:I

    .line 9
    .line 10
    iput-object p4, p0, LK4/s;->c:Ljava/lang/String;

    .line 11
    .line 12
    iput p5, p0, LK4/s;->d:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget-object v5, p0, LK4/s;->a:LK4/g$j;

    .line 2
    .line 3
    iget-object v0, v5, LK4/g$j;->a:Landroid/os/Messenger;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 6
    .line 7
    .line 8
    move-result-object v6

    .line 9
    iget-object v7, p0, LK4/s;->e:LK4/g$i;

    .line 10
    .line 11
    iget-object v0, v7, LK4/g$i;->a:LK4/g;

    .line 12
    .line 13
    iget-object v0, v0, LK4/g;->e:LF/a;

    .line 14
    .line 15
    invoke-virtual {v0, v6}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    iget-object v8, v7, LK4/g$i;->a:LK4/g;

    .line 19
    .line 20
    iget-object v0, v8, LK4/g;->d:Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v9

    .line 26
    :cond_0
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v1, 0x0

    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, LK4/g$c;

    .line 38
    .line 39
    iget v2, v0, LK4/g$c;->c:I

    .line 40
    .line 41
    iget v3, p0, LK4/s;->b:I

    .line 42
    .line 43
    if-ne v2, v3, :cond_0

    .line 44
    .line 45
    iget-object v2, p0, LK4/s;->c:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_1

    .line 52
    .line 53
    iget v2, p0, LK4/s;->d:I

    .line 54
    .line 55
    if-gtz v2, :cond_2

    .line 56
    .line 57
    :cond_1
    move-object v1, v0

    .line 58
    new-instance v0, LK4/g$c;

    .line 59
    .line 60
    iget v3, v1, LK4/g$c;->b:I

    .line 61
    .line 62
    iget v4, v1, LK4/g$c;->c:I

    .line 63
    .line 64
    move-object v2, v1

    .line 65
    iget-object v1, v7, LK4/g$i;->a:LK4/g;

    .line 66
    .line 67
    iget-object v2, v2, LK4/g$c;->a:Ljava/lang/String;

    .line 68
    .line 69
    invoke-direct/range {v0 .. v5}, LK4/g$c;-><init>(LK4/g;Ljava/lang/String;IILK4/g$j;)V

    .line 70
    .line 71
    .line 72
    move-object v1, v0

    .line 73
    :cond_2
    invoke-interface {v9}, Ljava/util/Iterator;->remove()V

    .line 74
    .line 75
    .line 76
    :cond_3
    if-nez v1, :cond_4

    .line 77
    .line 78
    new-instance v0, LK4/g$c;

    .line 79
    .line 80
    iget v3, p0, LK4/s;->d:I

    .line 81
    .line 82
    iget v4, p0, LK4/s;->b:I

    .line 83
    .line 84
    iget-object v1, v7, LK4/g$i;->a:LK4/g;

    .line 85
    .line 86
    iget-object v2, p0, LK4/s;->c:Ljava/lang/String;

    .line 87
    .line 88
    invoke-direct/range {v0 .. v5}, LK4/g$c;-><init>(LK4/g;Ljava/lang/String;IILK4/g$j;)V

    .line 89
    .line 90
    .line 91
    move-object v1, v0

    .line 92
    :cond_4
    iget-object p0, v8, LK4/g;->e:LF/a;

    .line 93
    .line 94
    invoke-virtual {p0, v6, v1}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    const/4 p0, 0x0

    .line 98
    :try_start_0
    invoke-interface {v6, v1, p0}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :catch_0
    const-string p0, "IBinder is already dead."

    .line 103
    .line 104
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    return-void
.end method
