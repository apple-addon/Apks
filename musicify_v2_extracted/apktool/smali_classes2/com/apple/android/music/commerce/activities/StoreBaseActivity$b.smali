.class public final Lcom/apple/android/music/commerce/activities/StoreBaseActivity$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity$b;->b:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity$b;->a:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity$b;->b:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->c0()Lcom/apple/android/music/common/views/Loader;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity$b;->a:Z

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
.end method
