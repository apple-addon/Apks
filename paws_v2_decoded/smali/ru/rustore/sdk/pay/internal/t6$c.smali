.class public final Lru/rustore/sdk/pay/internal/t6$c;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/t6;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/t6$b;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/t6$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/t6$c;->a:Lru/rustore/sdk/pay/internal/t6$b;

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
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/t6$c;->a:Lru/rustore/sdk/pay/internal/t6$b;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/t6$b;->a:Lru/rustore/sdk/pay/internal/t6;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/B;->getViewModelStore()Lׅ/w72;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
