.class public final synthetic Lbe/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lle/n;


# instance fields
.field public final synthetic a:Lbe/Q;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lbe/Q;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbe/F;->a:Lbe/Q;

    .line 5
    .line 6
    iput-object p2, p0, Lbe/F;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p2, LVe/l;

    .line 2
    .line 3
    iget-object v0, p0, Lbe/F;->a:Lbe/Q;

    .line 4
    .line 5
    iget-object p0, p0, Lbe/F;->b:Ljava/lang/String;

    .line 6
    .line 7
    check-cast p1, Lge/K;

    .line 8
    .line 9
    invoke-virtual {v0}, Lbe/Q;->i()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lne/b;->z()Landroid/os/IInterface;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lge/j;

    .line 17
    .line 18
    invoke-static {}, Lcom/google/android/gms/internal/cast/s2;->a()Lke/c;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/a;->s()Landroid/os/Parcel;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v2, v1}, Lcom/google/android/gms/internal/cast/c0;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x5

    .line 33
    invoke-virtual {p1, v2, p0}, Lcom/google/android/gms/internal/cast/a;->M3(Landroid/os/Parcel;I)V

    .line 34
    .line 35
    .line 36
    iget-object p0, v0, Lbe/Q;->t:Ljava/lang/Object;

    .line 37
    .line 38
    monitor-enter p0

    .line 39
    :try_start_0
    iget-object p1, v0, Lbe/Q;->q:LVe/l;

    .line 40
    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    new-instance p1, Lcom/google/android/gms/common/api/Status;

    .line 44
    .line 45
    const/4 v0, 0x0

    .line 46
    const/16 v1, 0x7d1

    .line 47
    .line 48
    invoke-direct {p1, v1, v0, v0, v0}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 49
    .line 50
    .line 51
    invoke-static {p1}, LO2/j;->g(Lcom/google/android/gms/common/api/Status;)Lke/b;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p2, p1}, LVe/l;->a(Ljava/lang/Exception;)V

    .line 56
    .line 57
    .line 58
    monitor-exit p0

    .line 59
    return-void

    .line 60
    :catchall_0
    move-exception p1

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    iput-object p2, v0, Lbe/Q;->q:LVe/l;

    .line 63
    .line 64
    monitor-exit p0

    .line 65
    return-void

    .line 66
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    throw p1
.end method
