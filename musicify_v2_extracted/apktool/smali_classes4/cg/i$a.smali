.class public final Lcg/i$a;
.super Lbg/f$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcg/i;->c()Lbg/f$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lbg/f$a<",
        "Lig/m;",
        "Lig/l;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Lcg/i;


# direct methods
.method public constructor <init>(Lcg/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcg/i$a;->b:Lcg/i;

    .line 2
    .line 3
    const-class p1, Lig/m;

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
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    check-cast p1, Lig/m;

    .line 2
    .line 3
    invoke-static {}, Lig/l;->u()Lig/l$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lig/m;->r()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Ljg/r;->a(I)[B

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    array-length v1, p1

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-static {p1, v2, v1}, Lcom/google/crypto/tink/shaded/protobuf/h;->f([BII)Lcom/google/crypto/tink/shaded/protobuf/h$f;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 22
    .line 23
    .line 24
    iget-object v1, v0, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 25
    .line 26
    check-cast v1, Lig/l;

    .line 27
    .line 28
    invoke-static {v1, p1}, Lig/l;->r(Lig/l;Lcom/google/crypto/tink/shaded/protobuf/h$f;)V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, Lcg/i$a;->b:Lcg/i;

    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 37
    .line 38
    .line 39
    iget-object p0, v0, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 40
    .line 41
    check-cast p0, Lig/l;

    .line 42
    .line 43
    invoke-static {p0}, Lig/l;->q(Lig/l;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->f()Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Lig/l;

    .line 51
    .line 52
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
    invoke-static {p1, p0}, Lig/m;->t(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/o;)Lig/m;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final c(Lcom/google/crypto/tink/shaded/protobuf/P;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    check-cast p1, Lig/m;

    .line 2
    .line 3
    invoke-virtual {p1}, Lig/m;->r()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p0}, Ljg/s;->a(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
