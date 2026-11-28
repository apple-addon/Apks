.class public final Lׅ/j20;
.super Lׅ/k20;
.source "_"

# interfaces
.implements Lׅ/d3;


# instance fields
.field public А:Ljava/util/Set;


# direct methods
.method public constructor <init>(Ljava/util/Set;Lׅ/y10;)V
    .locals 1

    .line 1
    const v0, 0x10001000

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, v0, p2}, Lׅ/k20;-><init>(ILׅ/y10;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lׅ/j20;->А:Ljava/util/Set;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    const-class v0, Lׅ/j20;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->getOrCreateKotlinClass(Ljava/lang/Class;)Lkotlin/jvm/internal/ClassReference;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lkotlin/jvm/internal/ClassReference;->getSimpleName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lׅ/j20;->А:Ljava/util/Set;

    .line 12
    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v0, " "

    .line 22
    .line 23
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method public final x()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/j20;->А:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public final Х(Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/util/Set;

    .line 7
    .line 8
    iput-object p1, p0, Lׅ/j20;->А:Ljava/util/Set;

    .line 9
    .line 10
    iget-object p1, p0, Lׅ/k20;->B:Lׅ/y10;

    .line 11
    .line 12
    invoke-virtual {p1}, Lׅ/y10;->А()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
