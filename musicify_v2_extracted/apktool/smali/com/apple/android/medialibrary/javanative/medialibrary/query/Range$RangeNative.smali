.class public Lcom/apple/android/medialibrary/javanative/medialibrary/query/Range$RangeNative;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/query/Range;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "RangeNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "mlcore::Range"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/Range$RangeNative;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public native location()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "size_t"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "location"
        }
    .end annotation
.end method

.method public native location(I)Lcom/apple/android/medialibrary/javanative/medialibrary/query/Range$RangeNative;
.end method

.method public native offset()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "size_t"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "offset"
        }
    .end annotation
.end method

.method public native offset(I)Lcom/apple/android/medialibrary/javanative/medialibrary/query/Range$RangeNative;
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberSetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "offset"
        }
    .end annotation
.end method
