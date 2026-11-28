.class public Lcom/apple/android/music/model/Notes;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field private shortNotes:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "short"
    .end annotation
.end field

.field private standardNotes:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "standard"
    .end annotation
.end field

.field private tagline:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "tagline"
    .end annotation
.end field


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
.method public getShortNotes()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Notes;->shortNotes:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStandardNotes()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Notes;->standardNotes:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTagline()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Notes;->tagline:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setShortNotes(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Notes;->shortNotes:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setStandardNotes(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Notes;->standardNotes:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTagline(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Notes;->tagline:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
