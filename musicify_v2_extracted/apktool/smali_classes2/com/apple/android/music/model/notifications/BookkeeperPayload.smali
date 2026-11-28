.class public Lcom/apple/android/music/model/notifications/BookkeeperPayload;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field private domain:Ljava/lang/String;

.field private dsid:Ljava/lang/String;

.field private version:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getDomain()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/BookkeeperPayload;->domain:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDsid()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/BookkeeperPayload;->dsid:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getVersion()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/BookkeeperPayload;->version:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
