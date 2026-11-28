.class public final Lru/rustore/sdk/pay/internal/lj;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/v72;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/ej;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ej;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/lj;->a:Lru/rustore/sdk/pay/internal/ej;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Class;)Lׅ/s72;
    .locals 1

    const-string v0, "modelClass"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance p1, Lru/rustore/sdk/pay/internal/mj;

    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lj;->a:Lru/rustore/sdk/pay/internal/ej;

    invoke-direct {p1, v0}, Lru/rustore/sdk/pay/internal/mj;-><init>(Lru/rustore/sdk/pay/internal/ej;)V

    return-object p1
.end method

.method public final bridge synthetic create(Ljava/lang/Class;Lׅ/op;)Lׅ/s72;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lׅ/cz0;->В(Lׅ/v72;Ljava/lang/Class;Lׅ/op;)Lׅ/s72;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic create(Lkotlin/reflect/KClass;Lׅ/op;)Lׅ/s72;
    .locals 0

    .line 2
    invoke-static {p0, p1, p2}, Lׅ/cz0;->B(Lׅ/v72;Lkotlin/reflect/KClass;Lׅ/op;)Lׅ/s72;

    move-result-object p1

    return-object p1
.end method
