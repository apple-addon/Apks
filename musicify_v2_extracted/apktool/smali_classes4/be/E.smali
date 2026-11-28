.class public final synthetic Lbe/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lle/n;


# instance fields
.field public final synthetic a:Lbe/Q;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lbe/Q;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbe/E;->a:Lbe/Q;

    .line 5
    .line 6
    iput-object p2, p0, Lbe/E;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lbe/E;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p2, LVe/l;

    .line 2
    .line 3
    check-cast p1, Lge/K;

    .line 4
    .line 5
    iget-object v0, p0, Lbe/E;->a:Lbe/Q;

    .line 6
    .line 7
    invoke-virtual {v0}, Lbe/Q;->i()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lne/b;->z()Landroid/os/IInterface;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lge/j;

    .line 15
    .line 16
    invoke-static {}, Lcom/google/android/gms/internal/cast/s2;->a()Lke/c;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/a;->s()Landroid/os/Parcel;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    iget-object v3, p0, Lbe/E;->b:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lbe/E;->c:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v2, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    sget p0, Lcom/google/android/gms/internal/cast/c0;->a:I

    .line 35
    .line 36
    const/4 p0, 0x0

    .line 37
    invoke-virtual {v2, p0}, Landroid/os/Parcel;->writeInt(I)V

    .line 38
    .line 39
    .line 40
    invoke-static {v2, v1}, Lcom/google/android/gms/internal/cast/c0;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 41
    .line 42
    .line 43
    const/16 p0, 0xe

    .line 44
    .line 45
    invoke-virtual {p1, v2, p0}, Lcom/google/android/gms/internal/cast/a;->M3(Landroid/os/Parcel;I)V

    .line 46
    .line 47
    .line 48
    iget-object p0, v0, Lbe/Q;->s:Ljava/lang/Object;

    .line 49
    .line 50
    monitor-enter p0

    .line 51
    :try_start_0
    iget-object p1, v0, Lbe/Q;->p:LVe/l;

    .line 52
    .line 53
    if-eqz p1, :cond_0

    .line 54
    .line 55
    const/16 p1, 0x9ad

    .line 56
    .line 57
    invoke-virtual {v0, p1}, Lbe/Q;->k(I)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :catchall_0
    move-exception p1

    .line 62
    goto :goto_1

    .line 63
    :cond_0
    :goto_0
    iput-object p2, v0, Lbe/Q;->p:LVe/l;

    .line 64
    .line 65
    monitor-exit p0

    .line 66
    return-void

    .line 67
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    throw p1
.end method
