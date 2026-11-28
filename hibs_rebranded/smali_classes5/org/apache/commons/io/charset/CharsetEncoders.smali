.class public final Lorg/apache/commons/io/charset/CharsetEncoders;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a()Ljava/nio/charset/CharsetEncoder;
    .locals 1

    .line 1
    invoke-static {}, Lorg/apache/commons/io/charset/CharsetEncoders;->lambda$toCharsetEncoder$0()Ljava/nio/charset/CharsetEncoder;

    move-result-object v0

    return-object v0
.end method

.method private static synthetic lambda$toCharsetEncoder$0()Ljava/nio/charset/CharsetEncoder;
    .locals 1

    .line 1
    invoke-static {}, Ljava/nio/charset/Charset;->defaultCharset()Ljava/nio/charset/Charset;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/nio/charset/Charset;->newEncoder()Ljava/nio/charset/CharsetEncoder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static toCharsetEncoder(Ljava/nio/charset/CharsetEncoder;)Ljava/nio/charset/CharsetEncoder;
    .locals 1

    .line 1
    new-instance v0, Lorg/apache/commons/io/charset/b;

    invoke-direct {v0}, Lorg/apache/commons/io/charset/b;-><init>()V

    invoke-static {p0, v0}, Lorg/apache/commons/io/charset/CharsetEncoders;->toCharsetEncoder(Ljava/nio/charset/CharsetEncoder;Ljava/util/function/Supplier;)Ljava/nio/charset/CharsetEncoder;

    move-result-object p0

    return-object p0
.end method

.method public static toCharsetEncoder(Ljava/nio/charset/CharsetEncoder;Ljava/util/function/Supplier;)Ljava/nio/charset/CharsetEncoder;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/nio/charset/CharsetEncoder;",
            "Ljava/util/function/Supplier<",
            "Ljava/nio/charset/CharsetEncoder;",
            ">;)",
            "Ljava/nio/charset/CharsetEncoder;"
        }
    .end annotation

    if-eqz p0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-static {p1}, Lorg/apache/commons/io/charset/a;->a(Ljava/util/function/Supplier;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/nio/charset/CharsetEncoder;

    :goto_0
    return-object p0
.end method
