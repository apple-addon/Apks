.class public Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field public allowSelfSignedCertificate:Z

.field public baseUrl:Ljava/lang/String;

.field public clientID:Ljava/lang/String;

.field public debug:Z

.field public forcePlainTextPassword:Z

.field public isRealProtocolVersion:Z

.field public minimalProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

.field public name:Ljava/lang/String;

.field public password:Ljava/lang/String;

.field public username:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->baseUrl:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->username:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->password:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->minimalProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->clientID:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->name:Ljava/lang/String;

    .line 15
    .line 16
    iput-boolean p7, p0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->allowSelfSignedCertificate:Z

    .line 17
    .line 18
    return-void
.end method
