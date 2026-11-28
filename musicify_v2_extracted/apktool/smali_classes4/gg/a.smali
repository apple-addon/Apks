.class public final Lgg/a;
.super Lbg/f$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lbg/f$b<",
        "Lbg/k;",
        "Lig/a;",
        ">;"
    }
.end annotation


# virtual methods
.method public final a(Lcom/google/crypto/tink/shaded/protobuf/P;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    check-cast p1, Lig/a;

    .line 2
    .line 3
    new-instance p0, Ljg/q;

    .line 4
    .line 5
    new-instance v0, Ljg/o;

    .line 6
    .line 7
    invoke-virtual {p1}, Lig/a;->t()Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/h;->y()[B

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1}, Ljg/o;-><init>([B)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Lig/a;->u()Lig/c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Lig/c;->q()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-direct {p0, v0, p1}, Ljg/q;-><init>(Lhg/a;I)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method
