.class public Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVAlbumQueryParams$SVAlbumQueryParamsPtr;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVAlbumQueryParams;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SVAlbumQueryParamsPtr"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::shared_ptr<SVAlbumQueryParams>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static create(IILN6/l;LN6/j;LN6/g$a;LN6/g$a;LN6/d;ZZIZZZZ)Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
    .locals 0

    .line 1
    iget-object p2, p2, LN6/l;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;

    .line 2
    .line 3
    iget-object p3, p3, LN6/j;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVQueryRange;

    .line 4
    .line 5
    invoke-virtual {p4}, LN6/g$a;->a()I

    .line 6
    .line 7
    .line 8
    move-result p4

    .line 9
    invoke-virtual {p5}, LN6/g$a;->a()I

    .line 10
    .line 11
    .line 12
    move-result p5

    .line 13
    iget-object p6, p6, LN6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;

    .line 14
    .line 15
    invoke-static/range {p0 .. p13}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVAlbumQueryParams$SVAlbumQueryParamsPtr;->createSRef(IILcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVQueryRange;IILcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;ZZIZZZZ)Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method private static native createSRef(IILcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVQueryRange;IILcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;ZZIZZZZ)Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
    .param p0    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "uint32_t"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "uint32_t"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p3    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVQueryRange;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p4    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "SVMediaLibraryQueryParams::SVEntityDownloadState"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p5    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "SVMediaLibraryQueryParams::SVEntityDownloadState"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p6    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p7    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p8    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p9    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "uint32_t"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p10    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p11    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p12    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p13    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::make_shared<SVAlbumQueryParams>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method
