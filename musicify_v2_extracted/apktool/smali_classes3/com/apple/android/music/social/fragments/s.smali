.class public final Lcom/apple/android/music/social/fragments/s;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.social.fragments.SocialProfileRoomFragment$PageContent$1$1$1"
    f = "SocialProfileRoomFragment.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;

.field public final synthetic b:LN8/q;

.field public final synthetic c:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;LN8/q;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/fragments/s;->a:Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/social/fragments/s;->b:LN8/q;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/social/fragments/s;->c:Lz0/t0;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/social/fragments/s;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/s;->c:Lz0/t0;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/social/fragments/s;->a:Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/s;->b:LN8/q;

    .line 8
    .line 9
    invoke-direct {p1, v1, p0, v0, p2}, Lcom/apple/android/music/social/fragments/s;-><init>(Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;LN8/q;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/fragments/s;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/fragments/s;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/fragments/s;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/social/fragments/s;->c:Lz0/t0;

    .line 7
    .line 8
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/apple/android/music/social/viewmodel/c;

    .line 13
    .line 14
    instance-of v0, v0, Lcom/apple/android/music/social/viewmodel/c$e;

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lcom/apple/android/music/social/viewmodel/c;

    .line 23
    .line 24
    instance-of p1, p1, Lcom/apple/android/music/social/viewmodel/c$a;

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    :cond_0
    sget p1, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->c:I

    .line 29
    .line 30
    iget-object p1, p0, Lcom/apple/android/music/social/fragments/s;->a:Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/s;->b:LN8/q;

    .line 37
    .line 38
    invoke-virtual {p1, p0}, Lcom/apple/android/music/social/viewmodel/SocialPageViewModel;->logPageEventOnce(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object p0
.end method
