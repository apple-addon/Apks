.class public Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;
.super Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/CFTypes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CFBoolean"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "CFBooleanRef"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;-><init>()V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public static valueOf(Z)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->kCFBooleanTrue()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->kCFBooleanFalse()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method


# virtual methods
.method public asJavaType()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;->booleanValue()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public booleanValue()Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFBooleanGetValue(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public narrow()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
    .locals 0

    .line 1
    return-object p0
.end method
