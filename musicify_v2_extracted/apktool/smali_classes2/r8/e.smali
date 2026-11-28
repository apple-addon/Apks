.class public final Lr8/e;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.diagnostics.FpdiHealthProbe"
    f = "FpdiHealthProbe.kt"
    l = {
        0x6c,
        0x70
    }
    m = "run"
.end annotation


# instance fields
.field public a:Lr8/a;

.field public b:Landroid/content/Context;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public f:J

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lr8/a;

.field public j:I


# direct methods
.method public constructor <init>(Lr8/a;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr8/e;->h:Lr8/a;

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
    iput-object p1, p0, Lr8/e;->g:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lr8/e;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lr8/e;->j:I

    .line 9
    .line 10
    iget-object p1, p0, Lr8/e;->h:Lr8/a;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, v0, p0}, Lr8/a;->a(Lr8/a;Landroid/content/Context;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
