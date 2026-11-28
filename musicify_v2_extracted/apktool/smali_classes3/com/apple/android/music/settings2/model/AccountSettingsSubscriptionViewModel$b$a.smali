.class public final Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$b$a;->a:Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    new-instance p2, Lcom/apple/android/music/settings2/model/c$c;

    .line 4
    .line 5
    invoke-direct {p2, p1}, Lcom/apple/android/music/settings2/model/c$c;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$b$a;->a:Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 9
    .line 10
    invoke-static {p0, p2}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->access$setPendingChange(Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;Lcom/apple/android/music/settings2/model/c;)V

    .line 11
    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method
