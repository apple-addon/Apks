.class public final synthetic Lcom/apple/android/music/ui/modal/F0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LNj/G;

.field public final synthetic b:Lxh/Q;

.field public final synthetic c:Loi/a;

.field public final synthetic d:Loi/a;

.field public final synthetic e:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(LNj/G;Lxh/Q;Loi/a;Loi/a;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/F0;->a:LNj/G;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/F0;->b:Lxh/Q;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/F0;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/ui/modal/F0;->d:Loi/a;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/ui/modal/F0;->e:Lz0/t0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    new-instance v0, Lcom/apple/android/music/ui/modal/M0;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/ui/modal/F0;->b:Lxh/Q;

    .line 10
    .line 11
    iget-object v4, p0, Lcom/apple/android/music/ui/modal/F0;->d:Loi/a;

    .line 12
    .line 13
    iget-object v5, p0, Lcom/apple/android/music/ui/modal/F0;->e:Lz0/t0;

    .line 14
    .line 15
    iget-object v3, p0, Lcom/apple/android/music/ui/modal/F0;->c:Loi/a;

    .line 16
    .line 17
    const/4 v6, 0x0

    .line 18
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/ui/modal/M0;-><init>(Lxh/Q;ZLoi/a;Loi/a;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x3

    .line 22
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/F0;->a:LNj/G;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
