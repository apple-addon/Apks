.class public final LYj/e;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "kotlinx.coroutines.selects.SelectImplementation"
    f = "Select.kt"
    l = {
        0x1c5,
        0x1c8
    }
    m = "doSelectSuspend"
.end annotation


# instance fields
.field public a:LYj/d;

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LYj/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LYj/d<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public d:I


# direct methods
.method public constructor <init>(LYj/d;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LYj/e;->c:LYj/d;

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
    iput-object p1, p0, LYj/e;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LYj/e;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LYj/e;->d:I

    .line 9
    .line 10
    sget-object p1, LYj/d;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 11
    .line 12
    iget-object p1, p0, LYj/e;->c:LYj/d;

    .line 13
    .line 14
    invoke-virtual {p1, p0}, LYj/d;->f(Lgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
