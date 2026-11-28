.class public LKb/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LKb/a;


# direct methods
.method public constructor <init>([B)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LJb/b;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LKb/i;-><init>([B[Ljavax/security/auth/kerberos/KerberosKey;)V

    return-void
.end method

.method public constructor <init>([B[Ljavax/security/auth/kerberos/KerberosKey;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LJb/b;
        }
    .end annotation

    .line 3
    const-class v0, Lorg/bouncycastle/asn1/DERApplicationSpecific;

    const-string v1, "Malformed kerberos token"

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    array-length v2, p1

    if-lez v2, :cond_4

    .line 5
    :try_start_0
    new-instance v2, Lorg/bouncycastle/asn1/ASN1InputStream;

    new-instance v3, Ljava/io/ByteArrayInputStream;

    invoke-direct {v3, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    invoke-direct {v2, v3}, Lorg/bouncycastle/asn1/ASN1InputStream;-><init>(Ljava/io/InputStream;)V

    .line 6
    invoke-static {v0, v2}, LJb/a;->c(Ljava/lang/Class;Lorg/bouncycastle/asn1/ASN1InputStream;)Lorg/bouncycastle/asn1/ASN1Primitive;

    move-result-object p1

    check-cast p1, Lorg/bouncycastle/asn1/DERApplicationSpecific;

    if-eqz p1, :cond_3

    .line 7
    invoke-virtual {p1}, Lorg/bouncycastle/asn1/ASN1ApplicationSpecific;->isConstructed()Z

    move-result v3

    if-eqz v3, :cond_3

    .line 8
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V

    .line 9
    new-instance v2, Lorg/bouncycastle/asn1/ASN1InputStream;

    new-instance v3, Ljava/io/ByteArrayInputStream;

    invoke-virtual {p1}, Lorg/bouncycastle/asn1/ASN1ApplicationSpecific;->getContents()[B

    move-result-object p1

    invoke-direct {v3, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    invoke-direct {v2, v3}, Lorg/bouncycastle/asn1/ASN1InputStream;-><init>(Ljava/io/InputStream;)V

    .line 10
    const-class p1, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    invoke-static {p1, v2}, LJb/a;->c(Ljava/lang/Class;Lorg/bouncycastle/asn1/ASN1InputStream;)Lorg/bouncycastle/asn1/ASN1Primitive;

    move-result-object p1

    check-cast p1, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 11
    invoke-virtual {p1}, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;->getId()Ljava/lang/String;

    move-result-object p1

    const-string v3, "1.2.840.113554.1.2.2"

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 12
    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    move-result p1

    and-int/lit16 p1, p1, 0xff

    .line 13
    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    move-result v3

    and-int/lit16 v3, v3, 0xff

    shl-int/lit8 v3, v3, 0x8

    add-int/2addr v3, p1

    const/4 p1, 0x1

    if-ne v3, p1, :cond_1

    .line 14
    invoke-static {v0, v2}, LJb/a;->c(Ljava/lang/Class;Lorg/bouncycastle/asn1/ASN1InputStream;)Lorg/bouncycastle/asn1/ASN1Primitive;

    move-result-object p1

    check-cast p1, Lorg/bouncycastle/asn1/DERApplicationSpecific;

    if-eqz p1, :cond_0

    .line 15
    invoke-virtual {p1}, Lorg/bouncycastle/asn1/ASN1ApplicationSpecific;->isConstructed()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 16
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V

    .line 17
    new-instance v0, LKb/a;

    invoke-virtual {p1}, Lorg/bouncycastle/asn1/ASN1ApplicationSpecific;->getContents()[B

    move-result-object p1

    invoke-direct {v0, p1, p2}, LKb/a;-><init>([B[Ljavax/security/auth/kerberos/KerberosKey;)V

    iput-object v0, p0, LKb/i;->a:LKb/a;

    return-void

    :catch_0
    move-exception p1

    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, LJb/b;

    invoke-direct {p1, v1}, LJb/b;-><init>(Ljava/lang/String;)V

    throw p1

    .line 19
    :cond_1
    new-instance p1, LJb/b;

    invoke-direct {p1, v1}, LJb/b;-><init>(Ljava/lang/String;)V

    throw p1

    .line 20
    :cond_2
    new-instance p1, LJb/b;

    const-string p2, "Not a kerberos token"

    invoke-direct {p1, p2}, LJb/b;-><init>(Ljava/lang/String;)V

    throw p1

    .line 21
    :cond_3
    new-instance p1, LJb/b;

    invoke-direct {p1, v1}, LJb/b;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    :goto_0
    new-instance p2, LJb/b;

    invoke-direct {p2, v1, p1}, LJb/b;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    .line 23
    :cond_4
    new-instance p1, LJb/b;

    const-string p2, "Empty kerberos token"

    invoke-direct {p1, p2}, LJb/b;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public a()LKb/a;
    .locals 1

    .line 1
    iget-object v0, p0, LKb/i;->a:LKb/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()LKb/h;
    .locals 1

    .line 1
    iget-object v0, p0, LKb/i;->a:LKb/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LKb/a;->b()LKb/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
