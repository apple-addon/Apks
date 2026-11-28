.class public Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParamsBase$SVMediaLibraryQueryParamsBasePtr;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParamsBase;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SVMediaLibraryQueryParamsBasePtr"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::shared_ptr<SVMediaLibraryQueryParamsBase>"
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

.method public static create(LN6/g$d;ILN6/l;LN6/j;LN6/g$a;LN6/g$b;LN6/d;Z)Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
    .locals 0

    .line 1
    invoke-virtual {p0}, LN6/g$d;->a()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    iget-object p2, p2, LN6/l;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;

    .line 6
    .line 7
    iget-object p3, p3, LN6/j;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVQueryRange;

    .line 8
    .line 9
    invoke-virtual {p4}, LN6/g$a;->a()I

    .line 10
    .line 11
    .line 12
    move-result p4

    .line 13
    invoke-virtual {p5}, LN6/g$b;->a()I

    .line 14
    .line 15
    .line 16
    move-result p5

    .line 17
    iget-object p6, p6, LN6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;

    .line 18
    .line 19
    invoke-static/range {p0 .. p7}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParamsBase$SVMediaLibraryQueryParamsBasePtr;->createSRef(IILcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVQueryRange;IILcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;Z)Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method private static native createSRef(IILcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVQueryRange;IILcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;Z)Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
    .param p0    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "SVMediaLibraryQueryParams::SVMediaLibraryQueryParamsType"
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

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p6    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::make_shared<SVMediaLibraryQueryParamsBase>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method
