.class public final Lׅ/sc0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/hu;
.implements Lׅ/ky0;
.implements Lׅ/uq;
.implements Lׅ/om;
.implements Lׅ/m32;
.implements Lׅ/jw2;


# static fields
.field public static final A:Lׅ/sc0;

.field public static final B:Lׅ/sc0;

.field public static final H:Lׅ/sc0;

.field public static final K:Lׅ/sc0;

.field public static final X:Lׅ/sc0;

.field public static final x:Lׅ/sc0;

.field public static final y:Lׅ/sc0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/sc0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/sc0;->B:Lׅ/sc0;

    .line 7
    .line 8
    new-instance v0, Lׅ/sc0;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lׅ/sc0;->A:Lׅ/sc0;

    .line 14
    .line 15
    new-instance v0, Lׅ/sc0;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lׅ/sc0;->X:Lׅ/sc0;

    .line 21
    .line 22
    new-instance v0, Lׅ/sc0;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lׅ/sc0;->x:Lׅ/sc0;

    .line 28
    .line 29
    new-instance v0, Lׅ/sc0;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lׅ/sc0;->y:Lׅ/sc0;

    .line 35
    .line 36
    new-instance v0, Lׅ/sc0;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lׅ/sc0;->K:Lׅ/sc0;

    .line 42
    .line 43
    new-instance v0, Lׅ/sc0;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lׅ/sc0;->H:Lׅ/sc0;

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public A(Ljava/lang/Class;)Lׅ/qw2;
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v0, "This should never be called."

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public B()V
    .locals 0

    .line 1
    return-void
.end method

.method public X(Ljava/lang/Class;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const-class v0, Lׅ/ir2;

    .line 2
    .line 3
    check-cast p1, Lׅ/ir2;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    :try_start_0
    invoke-virtual {p1}, Lׅ/wv2;->y()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    new-array v2, v1, [B

    .line 13
    .line 14
    new-instance v3, Lׅ/pv2;

    .line 15
    .line 16
    invoke-direct {v3, v2, v1}, Lׅ/pv2;-><init>([BI)V

    .line 17
    .line 18
    .line 19
    sget-object v4, Lׅ/ow2;->А:Lׅ/ow2;

    .line 20
    .line 21
    invoke-virtual {v4, v0}, Lׅ/ow2;->В(Ljava/lang/Class;)Lׅ/rw2;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    iget-object v5, v3, Lׅ/pv2;->B:Lׅ/ip1;

    .line 26
    .line 27
    if-eqz v5, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance v5, Lׅ/ip1;

    .line 31
    .line 32
    invoke-direct {v5, v3}, Lׅ/ip1;-><init>(Lׅ/pv2;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    invoke-interface {v4, p1, v5}, Lׅ/rw2;->B(Ljava/lang/Object;Lׅ/ip1;)V

    .line 36
    .line 37
    .line 38
    iget p1, v3, Lׅ/pv2;->х:I

    .line 39
    .line 40
    sub-int/2addr v1, p1

    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    return-object v2

    .line 44
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string v1, "Did not write as much data as expected."

    .line 47
    .line 48
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    :catch_0
    move-exception p1

    .line 53
    new-instance v1, Ljava/lang/RuntimeException;

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const-string v2, "Serializing "

    .line 60
    .line 61
    const-string v3, " to a byte array threw an IOException (should never happen)."

    .line 62
    .line 63
    invoke-static {v2, v0, v3}, Lׅ/fw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-direct {v1, v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    throw v1
.end method

.method public x()J
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public y(Lׅ/z22;ZZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public А(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public В(Ljavax/net/ssl/SSLSocket;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, "com.google.android.gms.org.conscrypt."

    .line 10
    .line 11
    invoke-static {p1, v0}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public К()V
    .locals 0

    .line 1
    return-void
.end method

.method public Х(Lׅ/z22;ZZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public у(Lׅ/z22;)V
    .locals 0

    .line 1
    return-void
.end method

.method public х(Ljavax/net/ssl/SSLSocket;)Lׅ/dw1;
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    move-object v0, p1

    .line 6
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v2, "OpenSSLSocketImpl"

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 26
    .line 27
    new-instance v1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v2, "No OpenSSLSocketImpl superclass of socket of type "

    .line 30
    .line 31
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-direct {v0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    throw v0

    .line 45
    :cond_1
    new-instance p1, Lׅ/f5;

    .line 46
    .line 47
    invoke-direct {p1, v0}, Lׅ/f5;-><init>(Ljava/lang/Class;)V

    .line 48
    .line 49
    .line 50
    return-object p1
.end method
