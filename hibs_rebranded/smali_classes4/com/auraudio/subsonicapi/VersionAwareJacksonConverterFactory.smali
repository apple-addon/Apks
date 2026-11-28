.class public Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory;
.super Lretrofit2/Converter$Factory;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$INotifier;,
        Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$VersionAwareResponseBodyConverter;
    }
.end annotation


# instance fields
.field private jacksonConverterFactory:Lretrofit2/converter/jackson/JacksonConverterFactory;

.field private mapper:LG3/u;

.field private notifier:Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$INotifier;


# direct methods
.method public constructor <init>(Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$INotifier;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lretrofit2/Converter$Factory;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory;->notifier:Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$INotifier;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$INotifier;LG3/u;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory;-><init>(Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$INotifier;)V

    .line 4
    iput-object p2, p0, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory;->mapper:LG3/u;

    .line 5
    invoke-static {p2}, Lretrofit2/converter/jackson/JacksonConverterFactory;->create(LG3/u;)Lretrofit2/converter/jackson/JacksonConverterFactory;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory;->jacksonConverterFactory:Lretrofit2/converter/jackson/JacksonConverterFactory;

    return-void
.end method

.method public static create(Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$INotifier;LG3/u;)Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory;-><init>(Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$INotifier;LG3/u;)V

    .line 6
    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 10
    .line 11
    const-string p1, "mapper == null"

    .line 12
    .line 13
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p0
.end method


# virtual methods
.method public requestBodyConverter(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/Converter;
    .locals 1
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
    iget-object v0, p0, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory;->jacksonConverterFactory:Lretrofit2/converter/jackson/JacksonConverterFactory;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lretrofit2/converter/jackson/JacksonConverterFactory;->requestBodyConverter(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/Converter;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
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
    iget-object p2, p0, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory;->mapper:LG3/u;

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
    iget-object p2, p0, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory;->mapper:LG3/u;

    .line 12
    .line 13
    invoke-virtual {p2, p1}, LG3/u;->u2(LG3/j;)LG3/v;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance p2, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$VersionAwareResponseBodyConverter;

    .line 18
    .line 19
    iget-object p3, p0, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory;->notifier:Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$INotifier;

    .line 20
    .line 21
    invoke-direct {p2, p3, p1}, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$VersionAwareResponseBodyConverter;-><init>(Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$INotifier;LG3/v;)V

    .line 22
    .line 23
    .line 24
    return-object p2
.end method
