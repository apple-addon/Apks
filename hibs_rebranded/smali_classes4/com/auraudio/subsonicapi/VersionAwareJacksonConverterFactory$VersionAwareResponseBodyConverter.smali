.class Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$VersionAwareResponseBodyConverter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lretrofit2/Converter;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "VersionAwareResponseBodyConverter"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lretrofit2/Converter<",
        "Lokhttp3/ResponseBody;",
        "TT;>;"
    }
.end annotation


# instance fields
.field private adapter:LG3/v;

.field private notifier:Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$INotifier;


# direct methods
.method public constructor <init>(Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$INotifier;LG3/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$VersionAwareResponseBodyConverter;->notifier:Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$INotifier;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$VersionAwareResponseBodyConverter;->adapter:LG3/v;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic convert(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Lokhttp3/ResponseBody;

    invoke-virtual {p0, p1}, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$VersionAwareResponseBodyConverter;->convert(Lokhttp3/ResponseBody;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public convert(Lokhttp3/ResponseBody;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/ResponseBody;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    const/16 v1, 0x1b

    .line 3
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    const-string v1, "subsonic-response"

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 4
    const-string v0, "###jsonResponse"

    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "{\"subsonic-response\":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "}"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 6
    :cond_0
    new-instance v0, Ljava/io/StringReader;

    invoke-direct {v0, p1}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 7
    iget-object p1, p0, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$VersionAwareResponseBodyConverter;->adapter:LG3/v;

    invoke-virtual {p1, v0}, LG3/v;->E0(Ljava/io/Reader;)Ljava/lang/Object;

    move-result-object p1

    .line 8
    instance-of v0, p1, Lcom/auraudio/subsonicapi/response/SubsonicResponse;

    if-eqz v0, :cond_1

    .line 9
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$VersionAwareResponseBodyConverter;->notifier:Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$INotifier;

    move-object v1, p1

    check-cast v1, Lcom/auraudio/subsonicapi/response/SubsonicResponse;

    iget-object v1, v1, Lcom/auraudio/subsonicapi/response/SubsonicResponse;->version:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    invoke-interface {v0, v1}, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$INotifier;->notify(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_1
    return-object p1
.end method
