.class public interface abstract Lcom/apple/android/music/playback/queue/CFUtils;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/CFUtils$AutoreleasePool;
    }
.end annotation


# direct methods
.method public static getBoolean(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->containsKey(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance p2, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->get(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-direct {p2, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;->booleanValue()Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p2}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 25
    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_0
    return-object p2
.end method

.method public static getInteger(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;I)I
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->containsKey(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance p2, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->get(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-direct {p2, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    invoke-virtual {p2}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 21
    .line 22
    .line 23
    return p0

    .line 24
    :cond_0
    return p2
.end method

.method public static getString(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->containsKey(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance p2, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->get(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-direct {p2, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p2}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 21
    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    return-object p2
.end method
