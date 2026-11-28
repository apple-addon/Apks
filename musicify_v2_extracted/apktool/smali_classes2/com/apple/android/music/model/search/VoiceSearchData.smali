.class public Lcom/apple/android/music/model/search/VoiceSearchData;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/search/VoiceSearchData$Attributes;,
        Lcom/apple/android/music/model/search/VoiceSearchData$Relationships;
    }
.end annotation


# instance fields
.field private attributes:Lcom/apple/android/music/model/search/VoiceSearchData$Attributes;

.field private id:Ljava/lang/String;

.field private relationships:Lcom/apple/android/music/model/search/VoiceSearchData$Relationships;

.field private type:Ljava/lang/String;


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
.method public getAttributes()Lcom/apple/android/music/model/search/VoiceSearchData$Attributes;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/search/VoiceSearchData;->attributes:Lcom/apple/android/music/model/search/VoiceSearchData$Attributes;

    .line 2
    .line 3
    return-object p0
.end method

.method public getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/search/VoiceSearchData;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRelationships()Lcom/apple/android/music/model/search/VoiceSearchData$Relationships;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/search/VoiceSearchData;->relationships:Lcom/apple/android/music/model/search/VoiceSearchData$Relationships;

    .line 2
    .line 3
    return-object p0
.end method

.method public getType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/search/VoiceSearchData;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
