.class public Lcom/apple/android/music/model/search/VoiceSearchData$Relationships;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/model/search/VoiceSearchData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "Relationships"
.end annotation


# instance fields
.field private defaultPlayableContent:Lcom/apple/android/music/model/search/VoiceSearchResponse;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "default-playable-content"
    .end annotation
.end field

.field final synthetic this$0:Lcom/apple/android/music/model/search/VoiceSearchData;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/search/VoiceSearchData;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/search/VoiceSearchData$Relationships;->this$0:Lcom/apple/android/music/model/search/VoiceSearchData;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getDefaultPlayableContent()Lcom/apple/android/music/model/search/VoiceSearchResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/search/VoiceSearchData$Relationships;->defaultPlayableContent:Lcom/apple/android/music/model/search/VoiceSearchResponse;

    .line 2
    .line 3
    return-object p0
.end method
