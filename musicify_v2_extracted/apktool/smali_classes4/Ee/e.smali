.class public final synthetic LEe/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lle/n;
.implements LVe/h;


# instance fields
.field public final a:Lke/f;

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lke/f;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LEe/e;->a:Lke/f;

    .line 2
    .line 3
    iput-object p2, p0, LEe/e;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, LEe/m;

    .line 2
    .line 3
    check-cast p2, LVe/l;

    .line 4
    .line 5
    iget-object v0, p0, LEe/e;->a:Lke/f;

    .line 6
    .line 7
    check-cast v0, LEe/l;

    .line 8
    .line 9
    new-instance v1, LEe/k;

    .line 10
    .line 11
    invoke-direct {v1, p2}, LEe/k;-><init>(LVe/l;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lne/b;->z()Landroid/os/IInterface;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, LEe/z;

    .line 19
    .line 20
    invoke-virtual {p1}, LEe/a;->s()Landroid/os/Parcel;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    sget v2, LEe/q;->a:I

    .line 25
    .line 26
    invoke-virtual {p2, v1}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, LEe/e;->b:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p0, LXd/c;

    .line 32
    .line 33
    invoke-static {p2, p0}, LEe/q;->c(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 34
    .line 35
    .line 36
    iget-object p0, v0, LEe/l;->l:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p2, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const/4 p0, 0x4

    .line 42
    invoke-virtual {p1, p2, p0}, LEe/a;->A(Landroid/os/Parcel;I)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public onCanceled()V
    .locals 1

    .line 1
    iget-object v0, p0, LEe/e;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LPe/g;

    .line 4
    .line 5
    iget-object p0, p0, LEe/e;->a:Lke/f;

    .line 6
    .line 7
    check-cast p0, LPe/a;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, LPe/a;->f(LPe/g;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
