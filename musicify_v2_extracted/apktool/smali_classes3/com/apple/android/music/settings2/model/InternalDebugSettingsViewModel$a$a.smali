.class public final Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel$a$a;->a:Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LO2/e;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel$a$a;->a:Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 4
    .line 5
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->access$get_preferencesStateFlow$p(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;)LQj/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0, p1, p2}, LQj/i0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 14
    .line 15
    if-ne p0, p1, :cond_0

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0
.end method
