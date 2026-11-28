.class public final Lcg/l;
.super Lbg/f$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lbg/f$b<",
        "Lbg/a;",
        "Lig/r;",
        ">;"
    }
.end annotation


# virtual methods
.method public final a(Lcom/google/crypto/tink/shaded/protobuf/P;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    check-cast p1, Lig/r;

    .line 2
    .line 3
    new-instance p0, Ljg/i;

    .line 4
    .line 5
    invoke-virtual {p1}, Lig/r;->s()Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/h;->y()[B

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {p0, p1}, Ljg/j;-><init>([B)V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method
