.class public Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/CFTypes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CFRange"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    invoke-direct {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;->allocate()V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 2

    .line 3
    invoke-direct {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;-><init>()V

    int-to-long v0, p1

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;->setLocation(J)V

    int-to-long p1, p2

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;->setLength(J)V

    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public native getLength()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "length"
        }
    .end annotation
.end method

.method public native getLocation()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "location"
        }
    .end annotation
.end method

.method public native setLength(J)V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberSetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "length"
        }
    .end annotation
.end method

.method public native setLocation(J)V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberSetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "location"
        }
    .end annotation
.end method
