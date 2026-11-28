.class public final Lxh/o$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO/e0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lxh/o;-><init>(Ljava/lang/Object;Loi/l;Loi/a;LI/l;Loi/l;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final a:Lxh/o$c$a;

.field public final synthetic b:Lxh/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lxh/o<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lxh/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lxh/o<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxh/o$c;->b:Lxh/o;

    .line 5
    .line 6
    new-instance v0, Lxh/o$c$a;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lxh/o$c$a;-><init>(Lxh/o;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lxh/o$c;->a:Lxh/o$c$a;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LK/O0;LO/c0;LO/T$b;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lxh/p;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p2, v1}, Lxh/p;-><init>(Lxh/o$c;LO/c0;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lxh/o$c;->b:Lxh/o;

    .line 8
    .line 9
    invoke-virtual {p0, p1, v0, p3}, Lxh/o;->a(LK/O0;Lxh/p;Lgi/c;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 14
    .line 15
    if-ne p0, p1, :cond_0

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0
.end method
