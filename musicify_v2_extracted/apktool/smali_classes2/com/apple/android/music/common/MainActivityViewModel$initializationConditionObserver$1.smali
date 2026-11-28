.class public final Lcom/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/MainActivityViewModel;-><init>(Landroid/app/Application;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1",
        "Landroidx/lifecycle/K;",
        "",
        "value",
        "",
        "onChanged",
        "(Z)V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/common/MainActivityViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/MainActivityViewModel;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1;->this$0:Lcom/apple/android/music/common/MainActivityViewModel;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1;->onChanged(Z)V

    return-void
.end method

.method public onChanged(Z)V
    .locals 2

    .line 2
    iget-object p1, p0, Lcom/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1;->this$0:Lcom/apple/android/music/common/MainActivityViewModel;

    invoke-static {p1}, Lcom/apple/android/music/common/MainActivityViewModel;->access$getInitializationConditions$p(Lcom/apple/android/music/common/MainActivityViewModel;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/lifecycle/H;

    .line 3
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    .line 4
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1;->this$0:Lcom/apple/android/music/common/MainActivityViewModel;

    const/4 v0, 0x1

    invoke-static {p1, v0}, Lcom/apple/android/music/common/MainActivityViewModel;->access$setInitializationComplete$p(Lcom/apple/android/music/common/MainActivityViewModel;Z)V

    .line 5
    iget-object p1, p0, Lcom/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1;->this$0:Lcom/apple/android/music/common/MainActivityViewModel;

    invoke-static {p1}, Lcom/apple/android/music/common/MainActivityViewModel;->access$getInitializationConditions$p(Lcom/apple/android/music/common/MainActivityViewModel;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/lifecycle/H;

    .line 6
    invoke-virtual {v0, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    goto :goto_0

    :cond_2
    :goto_1
    return-void
.end method
