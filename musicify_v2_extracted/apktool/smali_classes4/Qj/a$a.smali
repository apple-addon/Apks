.class public final LQj/a$a;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQj/a;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "kotlinx.coroutines.flow.AbstractFlow"
    f = "Flow.kt"
    l = {
        0xe2
    }
    m = "collect"
.end annotation


# instance fields
.field public a:LRj/w;

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LQj/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/a<",
            "TT;>;"
        }
    .end annotation
.end field

.field public d:I


# direct methods
.method public constructor <init>(LQj/a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQj/a<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LQj/a$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LQj/a$a;->c:LQj/a;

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
    iput-object p1, p0, LQj/a$a;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LQj/a$a;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LQj/a$a;->d:I

    .line 9
    .line 10
    iget-object p1, p0, LQj/a$a;->c:LQj/a;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LQj/a;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
