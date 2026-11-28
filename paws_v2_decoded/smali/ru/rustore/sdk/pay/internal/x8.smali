.class public final Lru/rustore/sdk/pay/internal/x8;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/w8;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/w8;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/x8;->a:Lru/rustore/sdk/pay/internal/w8;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/x8;->a:Lru/rustore/sdk/pay/internal/w8;

    .line 2
    .line 3
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/w8;->a(Lru/rustore/sdk/pay/internal/w8;)Landroid/location/Location;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
