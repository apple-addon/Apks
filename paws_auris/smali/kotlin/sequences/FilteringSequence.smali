.class public final Lkotlin/sequences/FilteringSequence;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/sequences/Sequence;


# instance fields
.field private final predicate:Lkotlin/jvm/functions/Function1;

.field private final sequence:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;I)V
    .locals 0

    .line 1
    iput p3, p0, Lkotlin/sequences/FilteringSequence;->В:I

    iput-object p1, p0, Lkotlin/sequences/FilteringSequence;->sequence:Ljava/lang/Object;

    iput-object p2, p0, Lkotlin/sequences/FilteringSequence;->predicate:Lkotlin/jvm/functions/Function1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lkotlin/sequences/FilteringSequence;->В:I

    const-string v0, "sequence"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lkotlin/sequences/FilteringSequence;->sequence:Ljava/lang/Object;

    iput-object p2, p0, Lkotlin/sequences/FilteringSequence;->predicate:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public static final synthetic access$getGetInitialValue$p(Lkotlin/sequences/FilteringSequence;)Lkotlin/jvm/functions/Function0;
    .locals 0

    .line 1
    iget-object p0, p0, Lkotlin/sequences/FilteringSequence;->sequence:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lׅ/fg1;

    .line 4
    .line 5
    return-object p0
.end method

.method public static final synthetic access$getGetNextValue$p(Lkotlin/sequences/FilteringSequence;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .line 1
    iget-object p0, p0, Lkotlin/sequences/FilteringSequence;->predicate:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    check-cast p0, Lׅ/y9;

    .line 4
    .line 5
    return-object p0
.end method

.method public static final synthetic access$getPredicate$p(Lkotlin/sequences/FilteringSequence;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .line 1
    iget-object p0, p0, Lkotlin/sequences/FilteringSequence;->predicate:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    check-cast p0, Lׅ/y9;

    .line 4
    .line 5
    return-object p0
.end method

.method public static final synthetic access$getSequence$p(Lkotlin/sequences/FilteringSequence;)Lkotlin/sequences/Sequence;
    .locals 0

    .line 1
    iget-object p0, p0, Lkotlin/sequences/FilteringSequence;->sequence:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lkotlin/collections/CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;

    .line 4
    .line 5
    return-object p0
.end method

.method public static final synthetic access$getSequence$p$1(Lkotlin/sequences/FilteringSequence;)Lkotlin/sequences/Sequence;
    .locals 0

    .line 1
    iget-object p0, p0, Lkotlin/sequences/FilteringSequence;->sequence:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lkotlin/sequences/Sequence;

    .line 4
    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTransformer$p(Lkotlin/sequences/FilteringSequence;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .line 1
    iget-object p0, p0, Lkotlin/sequences/FilteringSequence;->predicate:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    iget v0, p0, Lkotlin/sequences/FilteringSequence;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lkotlin/sequences/TransformingSequence$iterator$1;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lkotlin/sequences/TransformingSequence$iterator$1;-><init>(Lkotlin/sequences/FilteringSequence;)V

    .line 9
    .line 10
    .line 11
    return-object v0

    .line 12
    :pswitch_0
    new-instance v0, Lkotlin/sequences/GeneratorSequence$iterator$1;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lkotlin/sequences/GeneratorSequence$iterator$1;-><init>(Lkotlin/sequences/FilteringSequence;)V

    .line 15
    .line 16
    .line 17
    return-object v0

    .line 18
    :pswitch_1
    new-instance v0, Lkotlin/sequences/FilteringSequence$iterator$1;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lkotlin/sequences/FilteringSequence$iterator$1;-><init>(Lkotlin/sequences/FilteringSequence;)V

    .line 21
    .line 22
    .line 23
    return-object v0

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
