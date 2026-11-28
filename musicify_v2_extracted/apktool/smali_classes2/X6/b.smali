.class public final LX6/b;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.account.AccountCoordinator"
    f = "AccountCoordinator.kt"
    l = {
        0xe0,
        0x57,
        0x5e,
        0x63,
        0x73,
        0x73,
        0x73
    }
    m = "signIn"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/io/Serializable;

.field public c:Landroid/os/Bundle;

.field public d:LNj/s;

.field public e:LZj/c;

.field public f:I

.field public g:Z

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic j:LX6/e;

.field public k:I


# direct methods
.method public constructor <init>(LX6/e;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX6/b;->j:LX6/e;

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
    iput-object p1, p0, LX6/b;->h:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LX6/b;->k:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LX6/b;->k:I

    .line 9
    .line 10
    iget-object p1, p0, LX6/b;->j:LX6/e;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, p0}, LX6/e;->b(Lg7/b$a;Landroid/os/Bundle;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
