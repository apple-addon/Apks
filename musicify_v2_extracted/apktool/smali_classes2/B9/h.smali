.class public final LB9/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LB9/a;


# instance fields
.field public final a:Ls9/c;

.field public final b:Ljava/lang/String;

.field public final c:LNj/j0;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiSharedPreferences$SV_MediaApi_release()Ls9/c;

    move-result-object v0

    invoke-direct {p0, v0}, LB9/h;-><init>(Ls9/c;)V

    return-void
.end method

.method public constructor <init>(Ls9/c;)V
    .locals 1

    const-string v0, "mediaApiSharedPreferences"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB9/h;->a:Ls9/c;

    .line 3
    const-string p1, "MediaApiToken"

    iput-object p1, p0, LB9/h;->b:Ljava/lang/String;

    .line 4
    const-string p1, "MediaApiTokenProviderImpl"

    invoke-static {p1}, LGj/r;->h(Ljava/lang/String;)LNj/j0;

    move-result-object p1

    iput-object p1, p0, LB9/h;->c:LNj/j0;

    return-void
.end method


# virtual methods
.method public final a(Lgi/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LB9/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LB9/b;-><init>(LB9/h;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LB9/h;->c:LNj/j0;

    .line 8
    .line 9
    invoke-static {p0, v0, p1}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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

.method public final b(Lgi/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LB9/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LB9/c;-><init>(LB9/h;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LB9/h;->c:LNj/j0;

    .line 8
    .line 9
    invoke-static {p0, v0, p1}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final c(Lw9/D1;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LB9/g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LB9/g;-><init>(LB9/h;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LB9/h;->c:LNj/j0;

    .line 8
    .line 9
    invoke-static {p0, v0, p1}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
