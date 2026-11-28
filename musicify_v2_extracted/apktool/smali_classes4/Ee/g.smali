.class public final synthetic LEe/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lle/n;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LEe/l;LXd/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LEe/g;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 2
    iput-object p1, p0, LEe/g;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-object p0, p0, LEe/g;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LRe/R0;

    .line 4
    .line 5
    iget-object v0, p0, LRe/R0;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, LRe/R0;->j:LRe/m0;

    .line 14
    .line 15
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x3

    .line 19
    invoke-virtual {p0, v0}, LRe/m0;->q(I)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    return p0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return p0
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, LEe/m;

    .line 2
    .line 3
    check-cast p2, LVe/l;

    .line 4
    .line 5
    new-instance v0, LEe/j;

    .line 6
    .line 7
    invoke-direct {v0, p2}, LEe/j;-><init>(LVe/l;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lne/b;->z()Landroid/os/IInterface;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, LEe/z;

    .line 15
    .line 16
    iget-object p0, p0, LEe/g;->a:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, LXd/d;

    .line 19
    .line 20
    invoke-virtual {p1}, LEe/a;->s()Landroid/os/Parcel;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    sget v1, LEe/q;->a:I

    .line 25
    .line 26
    invoke-virtual {p2, v0}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p2, p0}, LEe/q;->c(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x3

    .line 33
    invoke-virtual {p1, p2, p0}, LEe/a;->A(Landroid/os/Parcel;I)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
