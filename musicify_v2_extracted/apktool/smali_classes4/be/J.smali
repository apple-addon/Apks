.class public final synthetic Lbe/J;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lle/n;


# instance fields
.field public final synthetic a:Lbe/Q;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lbe/e$d;


# direct methods
.method public synthetic constructor <init>(Lbe/Q;Ljava/lang/String;Lbe/e$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbe/J;->a:Lbe/Q;

    .line 5
    .line 6
    iput-object p2, p0, Lbe/J;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lbe/J;->c:Lbe/e$d;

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
    iget-object v0, p0, Lbe/J;->a:Lbe/Q;

    .line 6
    .line 7
    iget v0, v0, Lbe/Q;->G:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    :goto_0
    const-string v0, "Not active connection"

    .line 15
    .line 16
    invoke-static {v0, v1}, Lne/m;->j(Ljava/lang/String;Z)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p1, Lne/b;->c:Landroid/content/Context;

    .line 20
    .line 21
    invoke-static {}, Lcom/google/android/gms/internal/cast/s2;->a()Lke/c;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1}, Lne/b;->z()Landroid/os/IInterface;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lge/j;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/google/android/gms/internal/cast/a;->s()Landroid/os/Parcel;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iget-object p0, p0, Lbe/J;->b:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v2, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v2, v0}, Lcom/google/android/gms/internal/cast/c0;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 41
    .line 42
    .line 43
    const/16 v3, 0xc

    .line 44
    .line 45
    invoke-virtual {v1, v2, v3}, Lcom/google/android/gms/internal/cast/a;->M3(Landroid/os/Parcel;I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Lne/b;->z()Landroid/os/IInterface;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Lge/j;

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/a;->s()Landroid/os/Parcel;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/cast/c0;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 62
    .line 63
    .line 64
    const/16 p0, 0xb

    .line 65
    .line 66
    invoke-virtual {p1, v1, p0}, Lcom/google/android/gms/internal/cast/a;->M3(Landroid/os/Parcel;I)V

    .line 67
    .line 68
    .line 69
    const/4 p0, 0x0

    .line 70
    invoke-virtual {p2, p0}, LVe/l;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method
