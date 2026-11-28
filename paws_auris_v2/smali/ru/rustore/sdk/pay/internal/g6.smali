.class public final Lru/rustore/sdk/pay/internal/g6;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/h6;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/h6;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/g6;->a:Lru/rustore/sdk/pay/internal/h6;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/q5;

    .line 2
    .line 3
    const-string v0, "discount"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/g6;->a:Lru/rustore/sdk/pay/internal/h6;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h6;->a:Lru/rustore/sdk/pay/internal/x3;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/x3;->a:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p1
.end method
