.class public final Lׅ/B;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "_"


# instance fields
.field public A:Lokio/FileSystem;

.field public B:Lkotlin/sequences/SequenceScope;

.field public H:Z

.field public K:Z

.field public synthetic P:Ljava/lang/Object;

.field public X:Lkotlin/collections/ArrayDeque;

.field public x:Lokio/Path;

.field public y:Ljava/util/Iterator;

.field public Р:I

.field public р:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iput-object p1, p0, Lׅ/B;->P:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lׅ/B;->р:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lׅ/B;->р:I

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v0, 0x0

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    move-object v6, p0

    .line 17
    invoke-static/range {v0 .. v6}, Lׅ/yu0;->X(Lkotlin/sequences/SequenceScope;Lokio/FileSystem;Lkotlin/collections/ArrayDeque;Lokio/Path;ZZLkotlin/coroutines/jvm/internal/BaseContinuationImpl;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method
