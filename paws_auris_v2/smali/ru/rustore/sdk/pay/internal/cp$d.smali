.class public final Lru/rustore/sdk/pay/internal/cp$d;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/cp;-><init>(Landroid/content/Context;Lru/rustore/sdk/pay/model/ConsoleApplicationId;Ljava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/cp$d;->a:Landroid/content/Context;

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
    .locals 3

    .line 1
    new-instance v0, Lru/rustore/sdk/pay/internal/xm;

    .line 2
    .line 3
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/cp$d;->a:Landroid/content/Context;

    .line 4
    .line 5
    new-instance v2, Lru/rustore/sdk/user/profile/UserProfileProvider;

    .line 6
    .line 7
    invoke-direct {v2, v1}, Lru/rustore/sdk/user/profile/UserProfileProvider;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {v0, v1, v2}, Lru/rustore/sdk/pay/internal/xm;-><init>(Landroid/content/Context;Lru/rustore/sdk/user/profile/UserProfileProvider;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method
