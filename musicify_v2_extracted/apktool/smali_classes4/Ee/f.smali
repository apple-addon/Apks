.class public synthetic LEe/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lle/n;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LEe/l;LXd/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LEe/f;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 2
    iput-object p1, p0, LEe/f;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lth/a;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v0, "Base64 argument cannot be null"

    invoke-static {p1, v0}, LE1/M;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iput-object p1, p0, LEe/f;->a:Ljava/lang/Object;

    return-void
.end method

.method public static b(LEe/f;Ljava/lang/String;LK6/a;I)V
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p2, LK6/a;->SESSION:LK6/a;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const-string p3, "errorMessage"

    .line 11
    .line 12
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string p1, "errorType"

    .line 16
    .line 17
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    new-instance p1, Lcom/apple/android/medialibrary/playlist/events/b;

    .line 21
    .line 22
    const-string p3, ""

    .line 23
    .line 24
    invoke-direct {p1, p2, p3}, Lcom/apple/android/medialibrary/playlist/events/b;-><init>(LK6/a;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, LEe/f;->a:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, Landroidx/lifecycle/MutableLiveData;

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, LEe/m;

    .line 2
    .line 3
    check-cast p2, LVe/l;

    .line 4
    .line 5
    new-instance v0, LEe/i;

    .line 6
    .line 7
    invoke-direct {v0, p2}, LEe/i;-><init>(LVe/l;)V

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
    iget-object p0, p0, LEe/f;->a:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, LXd/a;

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
    const/4 p0, 0x1

    .line 33
    invoke-virtual {p1, p2, p0}, LEe/a;->A(Landroid/os/Parcel;I)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
