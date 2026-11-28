.class public Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVPlaylistQueryParams$SVPlaylistQueryParamsPtr;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVPlaylistQueryParams;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SVPlaylistQueryParamsPtr"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::shared_ptr<SVPlaylistQueryParams>"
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

.method public static create(IJZLN6/l;LN6/j;LN6/g$a;LN6/d;ZLN6/i$c;ZZZZZ)Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
    .locals 0

    .line 1
    iget-object p4, p4, LN6/l;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;

    .line 2
    .line 3
    iget-object p5, p5, LN6/j;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVQueryRange;

    .line 4
    .line 5
    invoke-virtual {p6}, LN6/g$a;->a()I

    .line 6
    .line 7
    .line 8
    move-result p6

    .line 9
    iget-object p7, p7, LN6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;

    .line 10
    .line 11
    invoke-virtual {p9}, LN6/i$c;->a()I

    .line 12
    .line 13
    .line 14
    move-result p9

    .line 15
    invoke-static/range {p0 .. p14}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVPlaylistQueryParams$SVPlaylistQueryParamsPtr;->createSRef(IJZLcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVQueryRange;ILcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;ZIZZZZZ)Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method private static native createSRef(IJZLcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVQueryRange;ILcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;ZIZZZZZ)Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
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
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p4    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p5    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVQueryRange;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p6    # I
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
    .param p7    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;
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
                ""
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::make_shared<SVPlaylistQueryParams>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method
