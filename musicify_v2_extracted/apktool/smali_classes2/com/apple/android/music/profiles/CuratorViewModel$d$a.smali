.class public final Lcom/apple/android/music/profiles/CuratorViewModel$d$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles/CuratorViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lcom/apple/android/music/profiles/CuratorViewModel;

.field public final synthetic b:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;

.field public final synthetic c:LNj/G;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/profiles/CuratorViewModel;Lcom/apple/android/music/profiles/GenericProfileViewModel$a;LNj/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d$a;->a:Lcom/apple/android/music/profiles/CuratorViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d$a;->b:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d$a;->c:LNj/G;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    if-eqz p1, :cond_3

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->isCommandCompleted()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_3

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v2, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d$a;->a:Lcom/apple/android/music/profiles/CuratorViewModel;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    array-length v0, v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    move v0, v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    xor-int/2addr v0, v1

    .line 27
    if-ne v0, v1, :cond_1

    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d$a;->b:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;

    .line 30
    .line 31
    invoke-virtual {v2, p1, p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->handleProfileRequestResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const-string p1, "<this>"

    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d$a;->c:LNj/G;

    .line 38
    .line 39
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-static {v2, p2}, Lcom/apple/android/music/profiles/CuratorViewModel;->access$fetchAppleCuratorGrouping(Lcom/apple/android/music/profiles/CuratorViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 47
    .line 48
    if-ne p0, p1, :cond_2

    .line 49
    .line 50
    return-object p0

    .line 51
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object p0

    .line 54
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0
.end method
