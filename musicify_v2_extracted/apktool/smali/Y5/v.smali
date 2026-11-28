.class public final LY5/v;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LY5/b$b;",
        "LY5/b$b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LZ0/c;

.field public final synthetic b:LZ0/c;

.field public final synthetic c:LZ0/c;


# direct methods
.method public constructor <init>(LZ0/c;LZ0/c;LZ0/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY5/v;->a:LZ0/c;

    .line 2
    .line 3
    iput-object p2, p0, LY5/v;->b:LZ0/c;

    .line 4
    .line 5
    iput-object p3, p0, LY5/v;->c:LZ0/c;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LY5/b$b;

    .line 2
    .line 3
    instance-of v0, p1, LY5/b$b$c;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object p0, p0, LY5/v;->a:LZ0/c;

    .line 8
    .line 9
    check-cast p1, LY5/b$b$c;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    new-instance p1, LY5/b$b$c;

    .line 17
    .line 18
    invoke-direct {p1, p0}, LY5/b$b$c;-><init>(LZ0/c;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-object p1

    .line 22
    :cond_1
    instance-of v0, p1, LY5/b$b$b;

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    check-cast p1, LY5/b$b$b;

    .line 27
    .line 28
    iget-object v0, p1, LY5/b$b$b;->b:Li6/e;

    .line 29
    .line 30
    iget-object v1, v0, Li6/e;->c:Ljava/lang/Throwable;

    .line 31
    .line 32
    instance-of v1, v1, Li6/j;

    .line 33
    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    iget-object p0, p0, LY5/v;->b:LZ0/c;

    .line 37
    .line 38
    if-eqz p0, :cond_3

    .line 39
    .line 40
    new-instance p1, LY5/b$b$b;

    .line 41
    .line 42
    invoke-direct {p1, p0, v0}, LY5/b$b$b;-><init>(LZ0/c;Li6/e;)V

    .line 43
    .line 44
    .line 45
    return-object p1

    .line 46
    :cond_2
    iget-object p0, p0, LY5/v;->c:LZ0/c;

    .line 47
    .line 48
    if-eqz p0, :cond_3

    .line 49
    .line 50
    new-instance p1, LY5/b$b$b;

    .line 51
    .line 52
    invoke-direct {p1, p0, v0}, LY5/b$b$b;-><init>(LZ0/c;Li6/e;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    return-object p1
.end method
