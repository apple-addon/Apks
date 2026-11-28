.class public final synthetic Lcom/apple/android/music/commerce/activities/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

.field public final synthetic b:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

.field public final synthetic c:Loi/l;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;Lcom/apple/android/music/commerce/activities/StoreBaseActivity;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/activities/f;->a:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/commerce/activities/f;->b:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/commerce/activities/f;->c:Loi/l;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    sget v0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0:I

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/f;->a:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_5

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    const/4 v1, 0x0

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getConsumptionOnlyMode()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move p1, v1

    .line 29
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/commerce/activities/f;->b:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 30
    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    new-instance v1, Landroid/content/Intent;

    .line 34
    .line 35
    const-class v3, Lcom/apple/android/music/common/activity/ConsumptionOnlyActivity;

    .line 36
    .line 37
    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    invoke-static {v2}, Lcom/apple/android/music/utils/i;->w(Landroid/content/Context;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isPanamaEnabledServerSide()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    :cond_3
    if-nez v1, :cond_4

    .line 61
    .line 62
    invoke-static {}, Lja/a1;->m()V

    .line 63
    .line 64
    .line 65
    :cond_4
    :goto_1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iget-object p0, p0, Lcom/apple/android/music/commerce/activities/f;->c:Loi/l;

    .line 70
    .line 71
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0

    .line 77
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0
.end method
