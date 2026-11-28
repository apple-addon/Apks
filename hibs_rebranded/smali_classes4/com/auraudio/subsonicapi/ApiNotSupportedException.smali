.class public Lcom/auraudio/subsonicapi/ApiNotSupportedException;
.super Ljava/io/IOException;
.source "SourceFile"


# instance fields
.field private serverApiVersion:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V
    .locals 1

    .line 1
    const-string v0, "Server api $apiVersion does not support this call"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->restApiVersion:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/auraudio/subsonicapi/ApiNotSupportedException;->serverApiVersion:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getServerApiVersion()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiNotSupportedException;->serverApiVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
