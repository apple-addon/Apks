.class public final Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static final asStateSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/StateSubject;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/reactive/subject/ReadOnlyStateSubject;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lru/rustore/sdk/reactive/subject/ReadOnlyStateSubject;-><init>(Lru/rustore/sdk/reactive/subject/StateSubject;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static final asSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/Subject;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lru/rustore/sdk/reactive/subject/ReadOnlySubject;

    invoke-direct {v0, p0}, Lru/rustore/sdk/reactive/subject/ReadOnlySubject;-><init>(Lru/rustore/sdk/reactive/subject/Subject;)V

    return-object v0
.end method

.method public static final asSubject(Lru/rustore/sdk/reactive/subject/MutableSubject;)Lru/rustore/sdk/reactive/subject/Subject;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lru/rustore/sdk/reactive/subject/ReadOnlySubject;

    invoke-direct {v0, p0}, Lru/rustore/sdk/reactive/subject/ReadOnlySubject;-><init>(Lru/rustore/sdk/reactive/subject/Subject;)V

    return-object v0
.end method
