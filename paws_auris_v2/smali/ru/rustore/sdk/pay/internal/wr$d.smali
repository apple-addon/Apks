.class public final Lru/rustore/sdk/pay/internal/wr$d;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/wr;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/wr;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/wr;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/wr$d;->a:Lru/rustore/sdk/pay/internal/wr;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wr$d;->a:Lru/rustore/sdk/pay/internal/wr;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/B;->requireArguments()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "emailValue"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const-string v0, ""

    .line 16
    .line 17
    :cond_0
    new-instance v1, Lru/rustore/sdk/pay/internal/cs;

    .line 18
    .line 19
    invoke-direct {v1, v0}, Lru/rustore/sdk/pay/internal/cs;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-object v1
.end method
