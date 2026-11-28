.class public final synthetic Lbe/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lle/n;


# instance fields
.field public final synthetic a:Lbe/Q;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Lbe/Q;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbe/I;->a:Lbe/Q;

    .line 5
    .line 6
    iput-boolean p2, p0, Lbe/I;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 6

    .line 1
    check-cast p2, LVe/l;

    .line 2
    .line 3
    check-cast p1, Lge/K;

    .line 4
    .line 5
    iget-object v0, p0, Lbe/I;->a:Lbe/Q;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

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
    iget-wide v1, v0, Lbe/Q;->w:D

    .line 17
    .line 18
    iget-boolean v0, v0, Lbe/Q;->x:Z

    .line 19
    .line 20
    invoke-static {}, Lcom/google/android/gms/internal/cast/s2;->a()Lke/c;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/a;->s()Landroid/os/Parcel;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    sget v5, Lcom/google/android/gms/internal/cast/c0;->a:I

    .line 29
    .line 30
    iget-boolean p0, p0, Lbe/I;->b:Z

    .line 31
    .line 32
    invoke-virtual {v4, p0}, Landroid/os/Parcel;->writeInt(I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v4, v1, v2}, Landroid/os/Parcel;->writeDouble(D)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v4, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 39
    .line 40
    .line 41
    invoke-static {v4, v3}, Lcom/google/android/gms/internal/cast/c0;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 42
    .line 43
    .line 44
    const/16 p0, 0x8

    .line 45
    .line 46
    invoke-virtual {p1, v4, p0}, Lcom/google/android/gms/internal/cast/a;->M3(Landroid/os/Parcel;I)V

    .line 47
    .line 48
    .line 49
    const/4 p0, 0x0

    .line 50
    invoke-virtual {p2, p0}, LVe/l;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method
