.class public final Lwb/k$a;
.super Lxb/d$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lwb/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# virtual methods
.method public final a(Lcom/apple/android/music/storeapi/modelprivate/Response;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ")",
            "Ljava/util/List<",
            "Lxb/d;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getStatusCode()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/16 v0, 0x193

    .line 6
    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string p1, "x-apple-fpdiaction"

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    const-string p1, "RP"

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    const/4 p1, 0x1

    .line 28
    if-ne p0, p1, :cond_0

    .line 29
    .line 30
    new-instance p0, Lwb/k;

    .line 31
    .line 32
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_0
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 41
    .line 42
    return-object p0
.end method
