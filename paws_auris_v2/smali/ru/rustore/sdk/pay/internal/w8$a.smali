.class public final Lru/rustore/sdk/pay/internal/w8$a;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/w8;-><init>(Landroid/content/Context;Lru/rustore/sdk/pay/internal/m4;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/w8;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/w8;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/w8$a;->a:Lru/rustore/sdk/pay/internal/w8;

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
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/w8$a;->a:Lru/rustore/sdk/pay/internal/w8;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/w8;->a:Landroid/content/Context;

    .line 4
    .line 5
    const-class v1, Landroid/location/LocationManager;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lׅ/t8;->X(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/location/LocationManager;

    .line 12
    .line 13
    return-object v0
.end method
