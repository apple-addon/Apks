.class public final Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$c$a;->a:Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LP9/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$c$a;->a:Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 4
    .line 5
    sget-object p1, Lcom/apple/android/music/settings2/model/c$a;->a:Lcom/apple/android/music/settings2/model/c$a;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->access$setPendingChange(Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;Lcom/apple/android/music/settings2/model/c;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method
