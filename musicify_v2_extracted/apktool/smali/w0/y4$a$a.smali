.class public final Lw0/y4$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw0/y4$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "LQ/j;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LM0/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM0/q<",
            "LQ/j;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/y4$a$a;->a:LM0/q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQ/j;

    .line 2
    .line 3
    instance-of p2, p1, LQ/m$b;

    .line 4
    .line 5
    iget-object p0, p0, Lw0/y4$a$a;->a:LM0/q;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    instance-of p2, p1, LQ/m$c;

    .line 14
    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    check-cast p1, LQ/m$c;

    .line 18
    .line 19
    iget-object p1, p1, LQ/m$c;->a:LQ/m$b;

    .line 20
    .line 21
    invoke-virtual {p0, p1}, LM0/q;->remove(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    instance-of p2, p1, LQ/m$a;

    .line 26
    .line 27
    if-eqz p2, :cond_2

    .line 28
    .line 29
    check-cast p1, LQ/m$a;

    .line 30
    .line 31
    iget-object p1, p1, LQ/m$a;->a:LQ/m$b;

    .line 32
    .line 33
    invoke-virtual {p0, p1}, LM0/q;->remove(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    instance-of p2, p1, LQ/b;

    .line 38
    .line 39
    if-eqz p2, :cond_3

    .line 40
    .line 41
    invoke-virtual {p0, p1}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_3
    instance-of p2, p1, LQ/c;

    .line 46
    .line 47
    if-eqz p2, :cond_4

    .line 48
    .line 49
    check-cast p1, LQ/c;

    .line 50
    .line 51
    iget-object p1, p1, LQ/c;->a:LQ/b;

    .line 52
    .line 53
    invoke-virtual {p0, p1}, LM0/q;->remove(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_4
    instance-of p2, p1, LQ/a;

    .line 58
    .line 59
    if-eqz p2, :cond_5

    .line 60
    .line 61
    check-cast p1, LQ/a;

    .line 62
    .line 63
    iget-object p1, p1, LQ/a;->a:LQ/b;

    .line 64
    .line 65
    invoke-virtual {p0, p1}, LM0/q;->remove(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    :cond_5
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object p0
.end method
