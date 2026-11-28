.class public final Lwb/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lxb/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwb/z$a;
    }
.end annotation


# instance fields
.field public a:J

.field public b:Ljava/lang/String;


# virtual methods
.method public final a(Lxb/a;Lgi/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-wide v0, p0, Lwb/z;->a:J

    .line 10
    .line 11
    invoke-interface {p1, v0, v1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->account(J)Lcom/apple/android/music/storeapi/model/Account;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {p2}, Llb/b;->f()Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    iget-object p0, p0, Lwb/z;->b:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p1, p2, p0}, Lcom/apple/android/music/storeapi/model/Account;->setxToken(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-interface {p0, p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->addAccount(Lcom/apple/android/music/storeapi/model/Account;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    sget-object p0, Lxb/d$a;->Success:Lxb/d$a;

    .line 42
    .line 43
    return-object p0
.end method

.method public final type()Lxb/d$c;
    .locals 0

    .line 1
    sget-object p0, Lxb/d$c;->SetXToken:Lxb/d$c;

    .line 2
    .line 3
    return-object p0
.end method
