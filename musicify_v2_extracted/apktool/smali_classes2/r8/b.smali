.class public final Lr8/b;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.diagnostics.FpdiHealthProbe"
    f = "FpdiHealthProbe.kt"
    l = {
        0x9d
    }
    m = "probeKeyAttestation"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lr8/a;

.field public c:I


# direct methods
.method public constructor <init>(Lr8/a;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr8/b;->b:Lr8/a;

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
    iput-object p1, p0, Lr8/b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lr8/b;->c:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lr8/b;->c:I

    .line 9
    .line 10
    sget-object p1, Lr8/a;->a:Lr8/a;

    .line 11
    .line 12
    iget-object p1, p0, Lr8/b;->b:Lr8/a;

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Lr8/a;->c(Lgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
