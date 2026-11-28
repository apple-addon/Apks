.class public abstract LJ4/q2$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/q2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<SessionT:",
        "LJ4/q2;",
        "BuilderT:",
        "LJ4/q2$a<",
        "TSessionT;TBuilderT;TCallbackT;>;CallbackT::",
        "LJ4/q2$b;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lz3/F;

.field public c:Ljava/lang/String;

.field public final d:LJ4/q2$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TCallbackT;"
        }
    .end annotation
.end field

.field public e:Landroid/app/PendingIntent;

.field public final f:Landroid/os/Bundle;

.field public final g:Landroid/os/Bundle;

.field public h:LC3/g;

.field public final i:Z

.field public final j:LUf/l0;

.field public final k:LUf/l0;

.field public final l:LUf/l0;

.field public final m:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/player/MediaPlaybackService;Lz3/F;LJ4/q2$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LJ4/q2$a;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, LJ4/q2$a;->b:Lz3/F;

    .line 17
    .line 18
    invoke-interface {p2}, Lz3/F;->e()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-static {p1}, LF3/m;->n(Z)V

    .line 23
    .line 24
    .line 25
    const-string p1, ""

    .line 26
    .line 27
    iput-object p1, p0, LJ4/q2$a;->c:Ljava/lang/String;

    .line 28
    .line 29
    iput-object p3, p0, LJ4/q2$a;->d:LJ4/q2$b;

    .line 30
    .line 31
    new-instance p1, Landroid/os/Bundle;

    .line 32
    .line 33
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, LJ4/q2$a;->f:Landroid/os/Bundle;

    .line 37
    .line 38
    new-instance p1, Landroid/os/Bundle;

    .line 39
    .line 40
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, LJ4/q2$a;->g:Landroid/os/Bundle;

    .line 44
    .line 45
    sget-object p1, LUf/E;->b:LUf/E$b;

    .line 46
    .line 47
    sget-object p1, LUf/l0;->e:LUf/l0;

    .line 48
    .line 49
    iput-object p1, p0, LJ4/q2$a;->j:LUf/l0;

    .line 50
    .line 51
    iput-object p1, p0, LJ4/q2$a;->k:LUf/l0;

    .line 52
    .line 53
    const/4 p2, 0x1

    .line 54
    iput-boolean p2, p0, LJ4/q2$a;->i:Z

    .line 55
    .line 56
    iput-boolean p2, p0, LJ4/q2$a;->m:Z

    .line 57
    .line 58
    iput-object p1, p0, LJ4/q2$a;->l:LUf/l0;

    .line 59
    .line 60
    return-void
.end method
