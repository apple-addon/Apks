.class public final Lgg/c$b;
.super Lbg/f$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lgg/c;->c()Lbg/f$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lbg/f$a<",
        "Lig/w;",
        "Lig/v;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Lgg/c;


# direct methods
.method public constructor <init>(Lgg/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lgg/c$b;->b:Lgg/c;

    .line 2
    .line 3
    const-class p1, Lig/w;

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
    check-cast p1, Lig/w;

    .line 2
    .line 3
    invoke-static {}, Lig/v;->x()Lig/v$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Lgg/c$b;->b:Lgg/c;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 13
    .line 14
    .line 15
    iget-object p0, v0, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 16
    .line 17
    check-cast p0, Lig/v;

    .line 18
    .line 19
    invoke-static {p0}, Lig/v;->q(Lig/v;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Lig/w;->r()Lig/x;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 27
    .line 28
    .line 29
    iget-object v1, v0, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 30
    .line 31
    check-cast v1, Lig/v;

    .line 32
    .line 33
    invoke-static {v1, p0}, Lig/v;->r(Lig/v;Lig/x;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Lig/w;->q()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    invoke-static {p0}, Ljg/r;->a(I)[B

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    array-length p1, p0

    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-static {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/h;->f([BII)Lcom/google/crypto/tink/shaded/protobuf/h$f;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 51
    .line 52
    .line 53
    iget-object p1, v0, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 54
    .line 55
    check-cast p1, Lig/v;

    .line 56
    .line 57
    invoke-static {p1, p0}, Lig/v;->s(Lig/v;Lcom/google/crypto/tink/shaded/protobuf/h$f;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->f()Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    check-cast p0, Lig/v;

    .line 65
    .line 66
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
    invoke-static {p1, p0}, Lig/w;->s(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/o;)Lig/w;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final c(Lcom/google/crypto/tink/shaded/protobuf/P;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    check-cast p1, Lig/w;

    .line 2
    .line 3
    invoke-virtual {p1}, Lig/w;->q()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/16 v0, 0x10

    .line 8
    .line 9
    if-lt p0, v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lig/w;->r()Lig/x;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, Lgg/c;->g(Lig/x;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 20
    .line 21
    const-string p1, "key too short"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0
.end method
