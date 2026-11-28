.class public final Lwb/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lxb/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwb/k$a;
    }
.end annotation


# virtual methods
.method public final a(Lxb/a;Lgi/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget p0, p1, Lxb/a;->c:I

    .line 2
    .line 3
    iget-object p0, p1, Lxb/a;->a:Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {p2}, Llb/b;->h()Llb/b$b;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    iget-object p2, p2, Llb/b$b;->e:Lob/b;

    .line 21
    .line 22
    invoke-virtual {p2}, Lob/b;->close()V

    .line 23
    .line 24
    .line 25
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p2}, Llb/b;->h()Llb/b$b;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    iget-object p2, p2, Llb/b$b;->d:Lob/b;

    .line 34
    .line 35
    invoke-virtual {p2}, Lob/b;->close()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    new-instance p2, Ljava/lang/Integer;

    .line 43
    .line 44
    iget p1, p1, Lxb/a;->c:I

    .line 45
    .line 46
    invoke-direct {p2, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 47
    .line 48
    .line 49
    const-string p1, "X-Apple-FPDIRetryCount"

    .line 50
    .line 51
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    sget-object p0, Lxb/d$a;->ReExecute:Lxb/d$a;

    .line 55
    .line 56
    return-object p0
.end method

.method public final type()Lxb/d$c;
    .locals 0

    .line 1
    sget-object p0, Lxb/d$c;->FpdiExpiredSession:Lxb/d$c;

    .line 2
    .line 3
    return-object p0
.end method
