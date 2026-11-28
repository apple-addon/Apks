.class public Lcom/apple/android/music/model/search/Result;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field private entity:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "entity"
    .end annotation
.end field

.field private id:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "id"
    .end annotation
.end field

.field private lyricSnippet:Ljava/lang/String;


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
.method public getEntity()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/search/Result;->entity:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/search/Result;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLyricSnippet()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/search/Result;->lyricSnippet:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setEntity(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/search/Result;->entity:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/search/Result;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
