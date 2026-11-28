.class public final Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$a$a;->a:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$a$a;->a:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;

    .line 4
    .line 5
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->access$get_state$p(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;)LQj/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    :cond_0
    invoke-interface {p2}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    move-object v1, v0

    .line 14
    check-cast v1, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 15
    .line 16
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->access$parseQuality(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;Ljava/lang/String;)Lcom/apple/android/music/playback/model/AudioQuality;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const/16 v3, 0x3d

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-static {v1, v2, v4, v4, v3}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;->a(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;Lcom/apple/android/music/playback/model/AudioQuality;Lcom/apple/android/music/playback/model/AudioQuality;Ljava/util/List;I)Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {p2, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0
.end method
