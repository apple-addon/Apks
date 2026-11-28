.class public final Lcom/apple/android/music/common/StoreResponseViewModel$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/StoreResponseViewModel;->init(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "LP9/a;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/StoreResponseViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/StoreResponseViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/StoreResponseViewModel$a;->a:Lcom/apple/android/music/common/StoreResponseViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LP9/a;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    sget-object v0, Lcom/apple/android/music/viewmodel/e;->SOCIAL_ONBOARDED_CHANGED:Lcom/apple/android/music/viewmodel/e;

    .line 9
    .line 10
    iget-object p1, p1, LP9/a;->a:Lcom/apple/android/music/viewmodel/e;

    .line 11
    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/common/StoreResponseViewModel$a;->a:Lcom/apple/android/music/common/StoreResponseViewModel;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->forceReloadForSocialBadging()V

    .line 17
    .line 18
    .line 19
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0
.end method
