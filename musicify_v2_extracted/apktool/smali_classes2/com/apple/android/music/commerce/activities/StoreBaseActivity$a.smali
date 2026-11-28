.class public final Lcom/apple/android/music/commerce/activities/StoreBaseActivity$a;
.super Le/t;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/commerce/activities/StoreBaseActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity$a;->d:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Le/t;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity$a;->d:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroidx/fragment/app/G;->Q()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    sget p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0:I

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->e0()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p0, v1}, Le/t;->f(Z)V

    .line 21
    .line 22
    .line 23
    sget p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0:I

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-nez p0, :cond_1

    .line 32
    .line 33
    invoke-virtual {v0}, Le/i;->onBackPressed()V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method
