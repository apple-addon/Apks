.class public final Lj3/i;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.glance.session.Session"
    f = "Session.kt"
    l = {
        0x5d,
        0x5f
    }
    m = "receiveEvents"
    v = 0x1
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:Loi/l;

.field public c:LPj/j;

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lj3/j;

.field public f:I


# direct methods
.method public constructor <init>(Lj3/j;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lj3/i;->e:Lj3/j;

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
    iput-object p1, p0, Lj3/i;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lj3/i;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lj3/i;->f:I

    .line 9
    .line 10
    iget-object p1, p0, Lj3/i;->e:Lj3/j;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, p0}, Lj3/j;->g(Landroid/content/Context;Lcom/apple/android/music/social/fragments/onboarding/v;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
