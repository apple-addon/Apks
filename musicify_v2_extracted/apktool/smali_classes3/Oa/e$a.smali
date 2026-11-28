.class public final LOa/e$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LOa/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LQj/g<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LQj/l0;


# direct methods
.method public constructor <init>(LQj/l0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LOa/e$a;->a:LQj/l0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, LOa/e$a$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LOa/e$a$a;-><init>(LQj/h;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LOa/e$a;->a:LQj/l0;

    .line 7
    .line 8
    iget-object p0, p0, LQj/l0;->a:LQj/j0;

    .line 9
    .line 10
    invoke-interface {p0, v0, p2}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 15
    .line 16
    if-ne p0, p1, :cond_0

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0
.end method
