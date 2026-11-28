.class public Lcom/apple/android/music/model/search/VoiceSearchData$Attributes;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/model/search/VoiceSearchData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "Attributes"
.end annotation


# instance fields
.field private isLive:Z

.field private name:Ljava/lang/String;

.field final synthetic this$0:Lcom/apple/android/music/model/search/VoiceSearchData;

.field private url:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/search/VoiceSearchData;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/search/VoiceSearchData$Attributes;->this$0:Lcom/apple/android/music/model/search/VoiceSearchData;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/search/VoiceSearchData$Attributes;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/search/VoiceSearchData$Attributes;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isLive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/search/VoiceSearchData$Attributes;->isLive:Z

    .line 2
    .line 3
    return p0
.end method
