.class public final Lׅ/i20;
.super Lׅ/k20;
.source "_"

# interfaces
.implements Lׅ/d3;


# instance fields
.field public А:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lׅ/y10;)V
    .locals 1

    .line 1
    const/high16 v0, 0x10000000

    .line 2
    .line 3
    invoke-direct {p0, v0, p2}, Lׅ/k20;-><init>(ILׅ/y10;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lׅ/i20;->А:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    const-class v0, Lׅ/i20;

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
    iget-object v1, p0, Lׅ/i20;->А:Ljava/lang/String;

    .line 12
    .line 13
    const-string v2, " "

    .line 14
    .line 15
    invoke-static {v0, v2, v1}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public final x()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/i20;->А:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final Х(Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "null cannot be cast to non-null type kotlin.String"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/String;

    .line 7
    .line 8
    iput-object p1, p0, Lׅ/i20;->А:Ljava/lang/String;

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
