.class Lcom/auraudio/subsonicapi/SubsonicAPIVersions$SubsonicAPIVersionSerializer;
.super LG3/o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/subsonicapi/SubsonicAPIVersions;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SubsonicAPIVersionSerializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LG3/o<",
        "Lcom/auraudio/subsonicapi/SubsonicAPIVersions;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LG3/o;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public serialize(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    iget-object p1, p1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->restApiVersion:Ljava/lang/String;

    .line 3
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->b4(Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/subsonicapi/SubsonicAPIVersions$SubsonicAPIVersionSerializer;->serialize(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    return-void
.end method
