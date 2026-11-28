.class public final synthetic LH0/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:LH0/c$a;

.field public final synthetic b:LH0/c;

.field public final synthetic c:Lkotlin/jvm/internal/D;


# direct methods
.method public synthetic constructor <init>(LH0/c$a;LH0/c;Lkotlin/jvm/internal/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH0/b;->a:LH0/c$a;

    .line 5
    .line 6
    iput-object p2, p0, LH0/b;->b:LH0/c;

    .line 7
    .line 8
    iput-object p3, p0, LH0/b;->c:Lkotlin/jvm/internal/D;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LH0/b;->a:LH0/c$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LH0/c$a;->a()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LH0/b;->b:LH0/c;

    .line 7
    .line 8
    iget-object v0, v0, LH0/c;->c:LH0/a;

    .line 9
    .line 10
    iget-object p0, p0, LH0/b;->c:Lkotlin/jvm/internal/D;

    .line 11
    .line 12
    iget p0, p0, Lkotlin/jvm/internal/D;->a:I

    .line 13
    .line 14
    :cond_0
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    ushr-int/lit8 v2, v1, 0x1b

    .line 19
    .line 20
    and-int/lit8 v2, v2, 0xf

    .line 21
    .line 22
    if-ne v2, p0, :cond_1

    .line 23
    .line 24
    add-int/lit8 v2, v1, -0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move v2, v1

    .line 28
    :goto_0
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method
