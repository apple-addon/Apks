.class public final Lׅ/mk0;
.super Lׅ/rz1;
.source "_"


# instance fields
.field public final B:Ljava/lang/Object;

.field public final А:Lׅ/rz1;

.field public final В:Lkotlin/reflect/KClass;


# direct methods
.method public constructor <init>(Lkotlin/reflect/KClass;Ljava/lang/Object;Lׅ/rz1;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "next"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lׅ/mk0;->В:Lkotlin/reflect/KClass;

    .line 15
    .line 16
    iput-object p2, p0, Lׅ/mk0;->B:Ljava/lang/Object;

    .line 17
    .line 18
    iput-object p3, p0, Lׅ/mk0;->А:Lׅ/rz1;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final B(Lkotlin/reflect/KClass;Ljava/lang/Object;)Lׅ/rz1;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/mk0;->В:Lkotlin/reflect/KClass;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object v2, p0, Lׅ/mk0;->А:Lׅ/rz1;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v2, p1, v1}, Lׅ/rz1;->B(Lkotlin/reflect/KClass;Ljava/lang/Object;)Lׅ/rz1;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-ne v1, v2, :cond_1

    .line 18
    .line 19
    move-object v2, p0

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    new-instance v2, Lׅ/mk0;

    .line 22
    .line 23
    iget-object v3, p0, Lׅ/mk0;->B:Ljava/lang/Object;

    .line 24
    .line 25
    invoke-direct {v2, v0, v3, v1}, Lׅ/mk0;-><init>(Lkotlin/reflect/KClass;Ljava/lang/Object;Lׅ/rz1;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    if-eqz p2, :cond_2

    .line 29
    .line 30
    new-instance v0, Lׅ/mk0;

    .line 31
    .line 32
    invoke-direct {v0, p1, p2, v2}, Lׅ/mk0;-><init>(Lkotlin/reflect/KClass;Ljava/lang/Object;Lׅ/rz1;)V

    .line 33
    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_2
    return-object v2
.end method

.method public final toString()Ljava/lang/String;
    .locals 7

    .line 1
    new-instance v0, Lׅ/x9;

    .line 2
    .line 3
    const/16 v1, 0xf

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lׅ/x9;-><init>(I)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lkotlin/sequences/FilteringSequence;

    .line 9
    .line 10
    new-instance v2, Lׅ/qe1;

    .line 11
    .line 12
    const/16 v3, 0x8

    .line 13
    .line 14
    invoke-direct {v2, v3, p0}, Lׅ/qe1;-><init>(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    invoke-direct {v1, v2, v0, v3}, Lkotlin/sequences/FilteringSequence;-><init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;I)V

    .line 19
    .line 20
    .line 21
    invoke-static {v1}, Lkotlin/sequences/SequencesKt;->A(Lkotlin/sequences/Sequence;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const/4 v2, 0x1

    .line 30
    if-gt v1, v2, :cond_0

    .line 31
    .line 32
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Iterable;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :goto_0
    move-object v1, v0

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->f(Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {v0}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :goto_1
    new-instance v5, Lׅ/x9;

    .line 47
    .line 48
    const/16 v0, 0x10

    .line 49
    .line 50
    invoke-direct {v5, v0}, Lׅ/x9;-><init>(I)V

    .line 51
    .line 52
    .line 53
    const/16 v6, 0x19

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    const-string v3, "{"

    .line 57
    .line 58
    const-string v4, "}"

    .line 59
    .line 60
    invoke-static/range {v1 .. v6}, Lkotlin/collections/CollectionsKt;->р(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    return-object v0
.end method

.method public final В(Lkotlin/reflect/KClass;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mk0;->В:Lkotlin/reflect/KClass;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {p1}, Lkotlin/text/CharsKt;->getJavaClass(Lkotlin/reflect/KClass;)Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object v0, p0, Lׅ/mk0;->B:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    iget-object v0, p0, Lׅ/mk0;->А:Lׅ/rz1;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lׅ/rz1;->В(Lkotlin/reflect/KClass;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
