.class public final synthetic LSb/Q1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LY7/a;

.field public final synthetic d:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Loi/l;

.field public final synthetic g:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;Ljava/lang/String;LY7/a;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Ljava/lang/String;Loi/l;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/Q1;->a:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 5
    .line 6
    iput-object p2, p0, LSb/Q1;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LSb/Q1;->c:LY7/a;

    .line 9
    .line 10
    iput-object p4, p0, LSb/Q1;->d:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 11
    .line 12
    iput-object p5, p0, LSb/Q1;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, LSb/Q1;->f:Loi/l;

    .line 15
    .line 16
    iput-object p7, p0, LSb/Q1;->g:Lz0/t0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LK/n;

    .line 2
    .line 3
    const-string v0, "$this$AndroidEmbeddedExternalSurface"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, LRb/q;

    .line 9
    .line 10
    new-instance v7, LO4/z;

    .line 11
    .line 12
    iget-object v0, p0, LSb/Q1;->f:Loi/l;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-direct {v7, v0, v2}, LO4/z;-><init>(Ljava/lang/Object;I)V

    .line 16
    .line 17
    .line 18
    iget-object v6, p0, LSb/Q1;->e:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v2, p0, LSb/Q1;->a:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 21
    .line 22
    iget-object v3, p0, LSb/Q1;->b:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v4, p0, LSb/Q1;->c:LY7/a;

    .line 25
    .line 26
    iget-object v5, p0, LSb/Q1;->d:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 27
    .line 28
    invoke-direct/range {v1 .. v7}, LRb/q;-><init>(Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;Ljava/lang/String;LY7/a;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Ljava/lang/String;Loi/a;)V

    .line 29
    .line 30
    .line 31
    move-object v4, v5

    .line 32
    new-instance v2, LSb/V1$b;

    .line 33
    .line 34
    const/4 v6, 0x0

    .line 35
    iget-object v3, p0, LSb/Q1;->g:Lz0/t0;

    .line 36
    .line 37
    move-object v5, v2

    .line 38
    move-object v2, v1

    .line 39
    move-object v1, v5

    .line 40
    move-object v5, v0

    .line 41
    invoke-direct/range {v1 .. v6}, LSb/V1$b;-><init>(LRb/q;Lz0/t0;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 42
    .line 43
    .line 44
    invoke-interface {p1, v1}, LK/n;->a(LSb/V1$b;)V

    .line 45
    .line 46
    .line 47
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    .line 49
    return-object p0
.end method
