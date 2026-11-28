.class public final LOd/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJd/b;
.implements Lcom/google/android/gms/internal/measurement/L;
.implements Lle/n;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LOd/n;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LOd/n;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/m2;
    .locals 1

    .line 1
    iget-object v0, p0, LOd/n;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/google/android/gms/internal/measurement/m2;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/m2;->d()Lcom/google/android/gms/internal/measurement/m2;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object p0, p0, LOd/n;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, p0, p1}, Lcom/google/android/gms/internal/measurement/m2;->e(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/q;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p2, LVe/l;

    .line 2
    .line 3
    check-cast p1, Lge/C;

    .line 4
    .line 5
    new-instance v0, Lge/z;

    .line 6
    .line 7
    iget-object v1, p0, LOd/n;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lge/B;

    .line 10
    .line 11
    invoke-direct {v0, v1, p2}, Lge/z;-><init>(Lge/B;LVe/l;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lne/b;->z()Landroid/os/IInterface;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lge/m;

    .line 19
    .line 20
    invoke-static {}, Lcom/google/android/gms/internal/cast/s2;->a()Lke/c;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/a;->s()Landroid/os/Parcel;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/cast/c0;->c(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, LOd/n;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p0, [Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v1, p0}, Landroid/os/Parcel;->writeStringArray([Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-static {v1, p2}, Lcom/google/android/gms/internal/cast/c0;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 39
    .line 40
    .line 41
    const/4 p0, 0x7

    .line 42
    invoke-virtual {p1, v1, p0}, Lcom/google/android/gms/internal/cast/a;->M3(Landroid/os/Parcel;I)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public get()Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v1, LB3/h;

    .line 2
    .line 3
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v2, LQd/b;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {v2, v0}, LQd/b;-><init>(I)V

    .line 10
    .line 11
    .line 12
    sget-object v3, LOd/e;->a:LOd/a;

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, LOd/n;->a:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lsa/d;

    .line 19
    .line 20
    invoke-virtual {v0}, Lsa/d;->get()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    move-object v4, v0

    .line 25
    new-instance v0, LOd/m;

    .line 26
    .line 27
    check-cast v4, LOd/v;

    .line 28
    .line 29
    iget-object p0, p0, LOd/n;->b:Ljava/lang/Object;

    .line 30
    .line 31
    move-object v5, p0

    .line 32
    check-cast v5, LZh/a;

    .line 33
    .line 34
    invoke-direct/range {v0 .. v5}, LOd/m;-><init>(LQd/a;LQd/a;LOd/e;LOd/v;LZh/a;)V

    .line 35
    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 39
    .line 40
    const-string v0, "Cannot return null from a non-@Nullable @Provides method"

    .line 41
    .line 42
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p0
.end method
