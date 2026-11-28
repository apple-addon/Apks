.class public LLb/x;
.super LLb/z;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x3c10e7daf706ef9fL


# instance fields
.field public final g:[B


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 6
    invoke-static {p3}, Lorg/bouncycastle/util/encoders/Hex;->decode(Ljava/lang/String;)[B

    move-result-object p3

    invoke-direct {p0, p1, p2, p3}, LLb/x;-><init>(Ljava/lang/String;Ljava/lang/String;[B)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;[B)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, LLb/z$a;->c:LLb/z$a;

    invoke-direct {p0, p1, p2, v0, v1}, LLb/z;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LLb/z$a;)V

    if-eqz p3, :cond_0

    .line 3
    array-length p1, p3

    const/16 p2, 0x10

    if-ne p1, p2, :cond_0

    .line 4
    iput-object p3, p0, LLb/x;->g:[B

    return-void

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Password hash must be provided, expected length 16 byte"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>([B)V
    .locals 0

    .line 7
    invoke-direct {p0}, LLb/z;-><init>()V

    .line 8
    iput-object p1, p0, LLb/x;->g:[B

    return-void
.end method


# virtual methods
.method public bridge synthetic clone()LLb/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/x;->e()LLb/z;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, LLb/x;->e()LLb/z;

    move-result-object v0

    return-object v0
.end method

.method public e()LLb/z;
    .locals 2

    .line 1
    new-instance v0, LLb/x;

    .line 2
    .line 3
    iget-object v1, p0, LLb/x;->g:[B

    .line 4
    .line 5
    invoke-virtual {v1}, [B->clone()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, [B

    .line 10
    .line 11
    invoke-direct {v0, v1}, LLb/x;-><init>([B)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, p0}, LLb/z;->f(LLb/z;LLb/z;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public h()[B
    .locals 1

    .line 1
    iget-object v0, p0, LLb/x;->g:[B

    .line 2
    .line 3
    return-object v0
.end method
