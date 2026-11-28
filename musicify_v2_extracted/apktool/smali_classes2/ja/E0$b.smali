.class public final Lja/E0$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LQj/g<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LQj/z;

.field public final synthetic b:LO2/e$a;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LQj/z;LO2/e$a;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lja/E0$b;->a:LQj/z;

    .line 5
    .line 6
    iput-object p2, p0, Lja/E0$b;->b:LO2/e$a;

    .line 7
    .line 8
    iput-object p3, p0, Lja/E0$b;->c:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Lja/E0$b$a;

    .line 2
    .line 3
    iget-object v1, p0, Lja/E0$b;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lja/E0$b;->b:LO2/e$a;

    .line 6
    .line 7
    invoke-direct {v0, p1, v2, v1}, Lja/E0$b$a;-><init>(LQj/h;LO2/e$a;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lja/E0$b;->a:LQj/z;

    .line 11
    .line 12
    invoke-virtual {p0, v0, p2}, LQj/z;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 17
    .line 18
    if-ne p0, p1, :cond_0

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0
.end method
