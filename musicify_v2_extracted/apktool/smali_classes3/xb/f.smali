.class public final Lxb/f;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.protocolactions.engine.ProtocolActionsExecutor"
    f = "ProtocolActionsExecutor.kt"
    l = {
        0x11
    }
    m = "execute"
.end annotation


# instance fields
.field public a:Lxb/g;

.field public b:Ljava/util/List;

.field public c:Lxb/a;

.field public d:Lkotlin/jvm/internal/B;

.field public e:Ljava/util/Iterator;

.field public f:Lxb/d;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lxb/g;

.field public j:I


# direct methods
.method public constructor <init>(Lxb/g;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxb/f;->h:Lxb/g;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, Lxb/f;->g:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lxb/f;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lxb/f;->j:I

    .line 9
    .line 10
    iget-object p1, p0, Lxb/f;->h:Lxb/g;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, p0}, Lxb/g;->a(Ljava/util/ArrayList;Lxb/a;Lgi/c;)Ljava/lang/Enum;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
