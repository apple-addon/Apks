.class public final LK2/c0;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.datastore.core.RunOnce"
    f = "DataStoreImpl.kt"
    l = {
        0x220,
        0x1f1
    }
    m = "runIfNeeded"
.end annotation


# instance fields
.field public a:LAj/C;

.field public b:LZj/a;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LAj/C;

.field public e:I


# direct methods
.method public constructor <init>(LAj/C;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/c0;->d:LAj/C;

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
    iput-object p1, p0, LK2/c0;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LK2/c0;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LK2/c0;->e:I

    .line 9
    .line 10
    iget-object p1, p0, LK2/c0;->d:LAj/C;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, LAj/C;->i(Lgi/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
