.class public final Lׅ/rq0;
.super Lׅ/ar0;
.source "_"


# instance fields
.field public final synthetic A:Lׅ/sq0;

.field public final synthetic X:Lׅ/er0;

.field public final synthetic Х:Landroid/os/Bundle;

.field public final synthetic х:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lׅ/er0;Ljava/lang/String;Lׅ/sq0;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/rq0;->X:Lׅ/er0;

    .line 2
    .line 3
    iput-object p3, p0, Lׅ/rq0;->A:Lׅ/sq0;

    .line 4
    .line 5
    iput-object p4, p0, Lׅ/rq0;->х:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p5, p0, Lׅ/rq0;->Х:Landroid/os/Bundle;

    .line 8
    .line 9
    invoke-direct {p0, p2}, Lׅ/ar0;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final А(Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/rq0;->Х:Landroid/os/Bundle;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/rq0;->X:Lׅ/er0;

    .line 6
    .line 7
    iget-object v1, v1, Lׅ/er0;->y:Lׅ/k9;

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/rq0;->A:Lׅ/sq0;

    .line 10
    .line 11
    iget-object v3, v2, Lׅ/sq0;->Х:Lׅ/yf0;

    .line 12
    .line 13
    iget-object v4, v2, Lׅ/sq0;->В:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v5, v3, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v5, Landroid/os/Messenger;

    .line 18
    .line 19
    invoke-virtual {v5}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-virtual {v1, v5}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v5, "MBServiceCompat"

    .line 28
    .line 29
    iget-object v6, p0, Lׅ/rq0;->х:Ljava/lang/String;

    .line 30
    .line 31
    if-eq v1, v2, :cond_1

    .line 32
    .line 33
    sget-boolean p1, Lׅ/er0;->P:Z

    .line 34
    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    new-instance p1, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v0, "Not sending onLoadChildren result for connection that has been disconnected. pkg="

    .line 40
    .line 41
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v0, " id="

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-static {v5, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    :cond_0
    return-void

    .line 63
    :cond_1
    :try_start_0
    invoke-virtual {v3, v6, p1, v0}, Lׅ/yf0;->К(Ljava/lang/String;Ljava/util/List;Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :catch_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    const-string v0, "Calling onLoadChildren() failed for id="

    .line 70
    .line 71
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v0, " package="

    .line 78
    .line 79
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-static {v5, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 90
    .line 91
    .line 92
    return-void
.end method
