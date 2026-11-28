.class public Lcom/apple/android/medialibrary/javanative/medialibrary/query/SectionVector$SectionVectorNative;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/query/SectionVector;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SectionVectorNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::vector<mlcore::Section>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SectionVector$SectionVectorNative;->allocate()V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public varargs constructor <init>([Lcom/apple/android/medialibrary/javanative/medialibrary/query/Section$SectionNative;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SectionVector$SectionVectorNative;-><init>()V

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SectionVector$SectionVectorNative;->put([Lcom/apple/android/medialibrary/javanative/medialibrary/query/Section$SectionNative;)Lcom/apple/android/medialibrary/javanative/medialibrary/query/SectionVector$SectionVectorNative;

    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public native clear()V
.end method

.method public native get(J)Lcom/apple/android/medialibrary/javanative/medialibrary/query/Section$SectionNative;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator[]"
        }
    .end annotation
.end method

.method public native isEmpty()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "empty"
        }
    .end annotation
.end method

.method public native popBack()V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "pop_back"
        }
    .end annotation
.end method

.method public native pushBack(Lcom/apple/android/medialibrary/javanative/medialibrary/query/Section$SectionNative;)V
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/Section$SectionNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "push_back"
        }
    .end annotation
.end method

.method public varargs put([Lcom/apple/android/medialibrary/javanative/medialibrary/query/Section$SectionNative;)Lcom/apple/android/medialibrary/javanative/medialibrary/query/SectionVector$SectionVectorNative;
    .locals 3

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    invoke-virtual {p0, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SectionVector$SectionVectorNative;->pushBack(Lcom/apple/android/medialibrary/javanative/medialibrary/query/Section$SectionNative;)V

    .line 8
    .line 9
    .line 10
    add-int/lit8 v1, v1, 0x1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-object p0
.end method

.method public native size()J
.end method
