.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/l0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LNj/G;

.field public final synthetic c:LX/d;


# direct methods
.method public synthetic constructor <init>(ILNj/G;LX/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/l0;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/l0;->b:LNj/G;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/l0;->c:LX/d;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/n0;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/l0;->c:LX/d;

    .line 6
    .line 7
    iget v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/l0;->a:I

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/n0;-><init>(LX/d;ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x3

    .line 14
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/l0;->b:LNj/G;

    .line 15
    .line 16
    invoke-static {p0, v3, v3, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0
.end method
