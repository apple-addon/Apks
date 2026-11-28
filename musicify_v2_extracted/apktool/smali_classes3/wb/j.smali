.class public final Lwb/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lxb/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwb/j$a;
    }
.end annotation


# instance fields
.field public final a:J

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/lang/String;


# direct methods
.method public constructor <init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lwb/j;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lwb/j;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, Lwb/j;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p5, p0, Lwb/j;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p6, p0, Lwb/j;->e:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Lxb/a;Lgi/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance p1, Lcom/apple/android/music/storeapi/model/Account;

    .line 2
    .line 3
    invoke-direct {p1}, Lcom/apple/android/music/storeapi/model/Account;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lwb/j;->a:J

    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/storeapi/model/Account;->setDsid(J)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lwb/j;->b:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lcom/apple/android/music/storeapi/model/Account;->setId(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lwb/j;->c:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lcom/apple/android/music/storeapi/model/Account;->setFirstName(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lwb/j;->d:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Lcom/apple/android/music/storeapi/model/Account;->setLastName(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lwb/j;->e:Ljava/lang/String;

    .line 27
    .line 28
    if-nez p0, :cond_0

    .line 29
    .line 30
    const-string p0, ""

    .line 31
    .line 32
    :cond_0
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/model/Account;->setStoreFront(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    new-instance p0, Ljava/lang/Long;

    .line 40
    .line 41
    invoke-direct {p0, v0, v1}, Ljava/lang/Long;-><init>(J)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/model/Account;->setLastSigninTimestamp(Ljava/lang/Long;)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-interface {p0, p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->addAccount(Lcom/apple/android/music/storeapi/model/Account;)V

    .line 56
    .line 57
    .line 58
    sget-object p0, Lxb/d$a;->Success:Lxb/d$a;

    .line 59
    .line 60
    return-object p0
.end method

.method public final type()Lxb/d$c;
    .locals 0

    .line 1
    sget-object p0, Lxb/d$c;->DeviceLinkCreateAccount:Lxb/d$c;

    .line 2
    .line 3
    return-object p0
.end method
