.class public final Lretrofit2/converter/jackson/JacksonConverterFactory;
.super Lretrofit2/Converter$Factory;
.source "SourceFile"


# instance fields
.field private final mapper:LG3/u;


# direct methods
.method private constructor <init>(LG3/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lretrofit2/Converter$Factory;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lretrofit2/converter/jackson/JacksonConverterFactory;->mapper:LG3/u;

    .line 5
    .line 6
    return-void
.end method

.method public static create()Lretrofit2/converter/jackson/JacksonConverterFactory;
    .locals 1

    .line 4
    new-instance v0, LG3/u;

    invoke-direct {v0}, LG3/u;-><init>()V

    invoke-static {v0}, Lretrofit2/converter/jackson/JacksonConverterFactory;->create(LG3/u;)Lretrofit2/converter/jackson/JacksonConverterFactory;

    move-result-object v0

    return-object v0
.end method

.method public static create(LG3/u;)Lretrofit2/converter/jackson/JacksonConverterFactory;
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    new-instance v0, Lretrofit2/converter/jackson/JacksonConverterFactory;

    invoke-direct {v0, p0}, Lretrofit2/converter/jackson/JacksonConverterFactory;-><init>(LG3/u;)V

    return-object v0

    .line 3
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    const-string v0, "mapper == null"

    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public requestBodyConverter(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/Converter;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Lretrofit2/Retrofit;",
            ")",
            "Lretrofit2/Converter<",
            "*",
            "Lokhttp3/RequestBody;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lretrofit2/converter/jackson/JacksonConverterFactory;->mapper:LG3/u;

    .line 2
    .line 3
    invoke-virtual {p2}, LG3/u;->i1()LZ3/n;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p2, p1}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p0, Lretrofit2/converter/jackson/JacksonConverterFactory;->mapper:LG3/u;

    .line 12
    .line 13
    invoke-virtual {p2, p1}, LG3/u;->O3(LG3/j;)LG3/w;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance p2, Lretrofit2/converter/jackson/JacksonRequestBodyConverter;

    .line 18
    .line 19
    invoke-direct {p2, p1}, Lretrofit2/converter/jackson/JacksonRequestBodyConverter;-><init>(LG3/w;)V

    .line 20
    .line 21
    .line 22
    return-object p2
.end method

.method public responseBodyConverter(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/Converter;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Lretrofit2/Retrofit;",
            ")",
            "Lretrofit2/Converter<",
            "Lokhttp3/ResponseBody;",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lretrofit2/converter/jackson/JacksonConverterFactory;->mapper:LG3/u;

    .line 2
    .line 3
    invoke-virtual {p2}, LG3/u;->i1()LZ3/n;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p2, p1}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p0, Lretrofit2/converter/jackson/JacksonConverterFactory;->mapper:LG3/u;

    .line 12
    .line 13
    invoke-virtual {p2, p1}, LG3/u;->u2(LG3/j;)LG3/v;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance p2, Lretrofit2/converter/jackson/JacksonResponseBodyConverter;

    .line 18
    .line 19
    invoke-direct {p2, p1}, Lretrofit2/converter/jackson/JacksonResponseBodyConverter;-><init>(LG3/v;)V

    .line 20
    .line 21
    .line 22
    return-object p2
.end method
