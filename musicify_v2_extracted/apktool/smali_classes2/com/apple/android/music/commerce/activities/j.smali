.class public final synthetic Lcom/apple/android/music/commerce/activities/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/commerce/activities/j;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/commerce/activities/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/j;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/commerce/activities/j;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Ljava/lang/Throwable;

    .line 9
    .line 10
    sget p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->y:I

    .line 11
    .line 12
    const-string p0, "throwable"

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast v0, Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/fragment/a;->onResponseError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/Error;

    .line 24
    .line 25
    sget p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0:I

    .line 26
    .line 27
    check-cast v0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    sget-object p0, Lcom/apple/android/music/storeapi/model/Error;->Success:Lcom/apple/android/music/storeapi/model/Error;

    .line 33
    .line 34
    if-ne p1, p0, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->g0(Lcom/apple/android/music/storeapi/model/Error;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->f0()V

    .line 41
    .line 42
    .line 43
    :goto_0
    return-void

    .line 44
    nop

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
