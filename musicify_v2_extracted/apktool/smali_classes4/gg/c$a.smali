.class public final Lgg/c$a;
.super Lbg/f$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lbg/f$b<",
        "Lbg/k;",
        "Lig/v;",
        ">;"
    }
.end annotation


# virtual methods
.method public final a(Lcom/google/crypto/tink/shaded/protobuf/P;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    check-cast p1, Lig/v;

    .line 2
    .line 3
    invoke-virtual {p1}, Lig/v;->v()Lig/x;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lig/x;->q()Lig/u;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p1}, Lig/v;->u()Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/h;->y()[B

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Ljavax/crypto/spec/SecretKeySpec;

    .line 20
    .line 21
    const-string v2, "HMAC"

    .line 22
    .line 23
    invoke-direct {v1, v0, v2}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Lig/v;->v()Lig/x;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Lig/x;->r()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    sget-object v0, Lgg/c$c;->a:[I

    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    aget p0, v0, p0

    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    if-eq p0, v0, :cond_2

    .line 44
    .line 45
    const/4 v0, 0x2

    .line 46
    if-eq p0, v0, :cond_1

    .line 47
    .line 48
    const/4 v0, 0x3

    .line 49
    if-ne p0, v0, :cond_0

    .line 50
    .line 51
    new-instance p0, Ljg/q;

    .line 52
    .line 53
    new-instance v0, Ljg/p;

    .line 54
    .line 55
    const-string v2, "HMACSHA512"

    .line 56
    .line 57
    invoke-direct {v0, v2, v1}, Ljg/p;-><init>(Ljava/lang/String;Ljavax/crypto/spec/SecretKeySpec;)V

    .line 58
    .line 59
    .line 60
    invoke-direct {p0, v0, p1}, Ljg/q;-><init>(Lhg/a;I)V

    .line 61
    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_0
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 65
    .line 66
    const-string p1, "unknown hash"

    .line 67
    .line 68
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p0

    .line 72
    :cond_1
    new-instance p0, Ljg/q;

    .line 73
    .line 74
    new-instance v0, Ljg/p;

    .line 75
    .line 76
    const-string v2, "HMACSHA256"

    .line 77
    .line 78
    invoke-direct {v0, v2, v1}, Ljg/p;-><init>(Ljava/lang/String;Ljavax/crypto/spec/SecretKeySpec;)V

    .line 79
    .line 80
    .line 81
    invoke-direct {p0, v0, p1}, Ljg/q;-><init>(Lhg/a;I)V

    .line 82
    .line 83
    .line 84
    return-object p0

    .line 85
    :cond_2
    new-instance p0, Ljg/q;

    .line 86
    .line 87
    new-instance v0, Ljg/p;

    .line 88
    .line 89
    const-string v2, "HMACSHA1"

    .line 90
    .line 91
    invoke-direct {v0, v2, v1}, Ljg/p;-><init>(Ljava/lang/String;Ljavax/crypto/spec/SecretKeySpec;)V

    .line 92
    .line 93
    .line 94
    invoke-direct {p0, v0, p1}, Ljg/q;-><init>(Lhg/a;I)V

    .line 95
    .line 96
    .line 97
    return-object p0
.end method
