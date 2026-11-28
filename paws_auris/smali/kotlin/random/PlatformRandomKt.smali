.class public abstract Lkotlin/random/PlatformRandomKt;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static final asJavaRandom()Ljava/util/Random;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/random/Random;->Default:Lkotlin/random/Random$Default;

    .line 2
    .line 3
    new-instance v0, Lkotlin/random/KotlinRandom;

    .line 4
    .line 5
    invoke-direct {v0}, Lkotlin/random/KotlinRandom;-><init>()V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
