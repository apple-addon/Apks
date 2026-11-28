.class public Lcom/apple/android/music/model/Contact;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field contactId:Ljava/lang/String;

.field isOnBoarded:Z

.field isPrivate:Z

.field isVerified:Z

.field name:Ljava/lang/String;

.field payload:Ljava/lang/String;

.field profileImage:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/ArtworkUrlTypeAdapter;
    .end annotation
.end field

.field socialProfileId:Ljava/lang/String;

.field stringForDisplay:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/ReasonTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "reason"
    .end annotation
.end field

.field weight:F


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
.method public getContactId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Contact;->contactId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Contact;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPayload()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Contact;->payload:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getProfileImage()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Contact;->profileImage:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSocialProfileId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Contact;->socialProfileId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStringForDisplay()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Contact;->stringForDisplay:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getWeight()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/Contact;->weight:F

    .line 2
    .line 3
    return p0
.end method

.method public isHashedContact()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/Contact;->socialProfileId:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/model/Contact;->contactId:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/model/Contact;->payload:Ljava/lang/String;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public isOnBoarded()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/Contact;->isOnBoarded:Z

    .line 2
    .line 3
    return p0
.end method

.method public isPrivate()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/Contact;->isPrivate:Z

    .line 2
    .line 3
    return p0
.end method

.method public isVerified()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/Contact;->isVerified:Z

    .line 2
    .line 3
    return p0
.end method
