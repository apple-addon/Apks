.class public Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVPersonNative$SVPersonVector;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVPersonNative;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SVPersonVector"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::vector<std::shared_ptr<SVPerson>>"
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
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVPersonNative$SVPersonVector;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public native clear()V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "clear"
        }
    .end annotation
.end method

.method public native get(J)Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVPersonNative$SVPersonSRef;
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

.method public native pushBack(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVPersonNative$SVPersonSRef;)V
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVPersonNative$SVPersonSRef;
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

.method public native size()J
.end method
