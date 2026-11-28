.class public final Lru/rustore/sdk/pay/internal/et;
.super Ljava/lang/Exception;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/model/Url;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/Url;)V
    .locals 1

    .line 1
    const-string v0, "authUrl"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "Unauthorized user can not purchase subscription"

    .line 7
    .line 8
    invoke-direct {p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/et;->a:Lru/rustore/sdk/pay/model/Url;

    .line 12
    .line 13
    return-void
.end method
