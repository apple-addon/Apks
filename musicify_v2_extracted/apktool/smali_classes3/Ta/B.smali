.class public final LTa/B;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.shaders.MetalShaderAnimationManager"
    f = "MetalShaderAnimationManager.kt"
    l = {
        0x176
    }
    m = "waitForAnimationToLaunch"
.end annotation


# instance fields
.field public a:J

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LTa/s;

.field public d:I


# direct methods
.method public constructor <init>(LTa/s;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LTa/B;->c:LTa/s;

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
    .locals 3

    .line 1
    iput-object p1, p0, LTa/B;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LTa/B;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LTa/B;->d:I

    .line 9
    .line 10
    sget-object p1, LTa/s;->a:LTa/s;

    .line 11
    .line 12
    const-wide/16 v0, 0x0

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    iget-object v2, p0, LTa/B;->c:LTa/s;

    .line 16
    .line 17
    invoke-virtual {v2, v0, v1, p1, p0}, LTa/s;->n(JLNj/s;Lgi/c;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
