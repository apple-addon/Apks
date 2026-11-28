.class Lcom/auraudio/subsonicapi/response/SubsonicResponse$Status$StatusJsonDeserializer;
.super LG3/k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/subsonicapi/response/SubsonicResponse$Status;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "StatusJsonDeserializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LG3/k<",
        "Lcom/auraudio/subsonicapi/response/SubsonicResponse$Status;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LG3/k;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private getStatusFromJson(Ljava/lang/String;)Lcom/auraudio/subsonicapi/response/SubsonicResponse$Status;
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/subsonicapi/response/SubsonicResponse$Status;->values()[Lcom/auraudio/subsonicapi/response/SubsonicResponse$Status;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    invoke-static {v3}, Lcom/auraudio/subsonicapi/response/SubsonicResponse$Status;->access$000(Lcom/auraudio/subsonicapi/response/SubsonicResponse$Status;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {v4, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    return-object v3

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 26
    .line 27
    new-instance v1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v2, "Unknown status value: "

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v0
.end method


# virtual methods
.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Lcom/auraudio/subsonicapi/response/SubsonicResponse$Status;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H()Ljava/lang/String;

    move-result-object p2

    const-string v0, "status"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->F2()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/auraudio/subsonicapi/response/SubsonicResponse$Status$StatusJsonDeserializer;->getStatusFromJson(Ljava/lang/String;)Lcom/auraudio/subsonicapi/response/SubsonicResponse$Status;

    move-result-object p1

    return-object p1

    .line 4
    :cond_0
    new-instance p2, Lcom/fasterxml/jackson/core/k;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Current token is not status. Current token name "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, p1, v0}, Lcom/fasterxml/jackson/core/k;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;)V

    throw p2
.end method

.method public bridge synthetic deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/subsonicapi/response/SubsonicResponse$Status$StatusJsonDeserializer;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Lcom/auraudio/subsonicapi/response/SubsonicResponse$Status;

    move-result-object p1

    return-object p1
.end method
