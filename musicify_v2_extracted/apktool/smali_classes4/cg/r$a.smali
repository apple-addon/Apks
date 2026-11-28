.class public final Lcg/r$a;
.super Lbg/f$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcg/r;->c()Lbg/f$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lbg/f$a<",
        "Lig/H;",
        "Lig/G;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Lcg/r;


# direct methods
.method public constructor <init>(Lcg/r;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcg/r$a;->b:Lcg/r;

    .line 2
    .line 3
    const-class p1, Lig/H;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lbg/f$a;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/crypto/tink/shaded/protobuf/P;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    check-cast p1, Lig/H;

    .line 2
    .line 3
    invoke-static {}, Lig/G;->u()Lig/G$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 8
    .line 9
    .line 10
    iget-object v1, v0, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 11
    .line 12
    check-cast v1, Lig/G;

    .line 13
    .line 14
    invoke-static {v1, p1}, Lig/G;->r(Lig/G;Lig/H;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcg/r$a;->b:Lcg/r;

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 23
    .line 24
    .line 25
    iget-object p0, v0, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 26
    .line 27
    check-cast p0, Lig/G;

    .line 28
    .line 29
    invoke-static {p0}, Lig/G;->q(Lig/G;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->f()Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Lig/G;

    .line 37
    .line 38
    return-object p0
.end method

.method public final b(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/P;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/crypto/tink/shaded/protobuf/z;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o;->a()Lcom/google/crypto/tink/shaded/protobuf/o;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p1, p0}, Lig/H;->s(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/o;)Lig/H;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final bridge synthetic c(Lcom/google/crypto/tink/shaded/protobuf/P;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    check-cast p1, Lig/H;

    .line 2
    .line 3
    return-void
.end method
