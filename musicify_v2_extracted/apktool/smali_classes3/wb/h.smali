.class public final Lwb/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lxb/d;


# instance fields
.field public final a:Lyb/c;


# direct methods
.method public constructor <init>(Lyb/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwb/h;->a:Lyb/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lxb/a;Lgi/c;)Ljava/lang/Object;
    .locals 3

    .line 1
    instance-of p1, p2, Lwb/g;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move-object p1, p2

    .line 6
    check-cast p1, Lwb/g;

    .line 7
    .line 8
    iget v0, p1, Lwb/g;->c:I

    .line 9
    .line 10
    const/high16 v1, -0x80000000

    .line 11
    .line 12
    and-int v2, v0, v1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    sub-int/2addr v0, v1

    .line 17
    iput v0, p1, Lwb/g;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, Lwb/g;

    .line 21
    .line 22
    invoke-direct {p1, p0, p2}, Lwb/g;-><init>(Lwb/h;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, p1, Lwb/g;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v0, p1, Lwb/g;->c:I

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    if-ne v0, v1, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0}, Llb/a;->e()Lnb/a;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    iput v1, p1, Lwb/g;->c:I

    .line 60
    .line 61
    invoke-virtual {p0, p1}, Lnb/a;->e(Lgi/c;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-ne p0, p2, :cond_3

    .line 66
    .line 67
    return-object p2

    .line 68
    :cond_3
    :goto_1
    check-cast p0, Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    if-eqz p0, :cond_4

    .line 75
    .line 76
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-virtual {p0}, Llb/a;->e()Lnb/a;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    sget-object p1, Lnb/a$a;->Completed:Lnb/a$a;

    .line 85
    .line 86
    invoke-virtual {p0, p1}, Lnb/a;->b(Lnb/a$a;)V

    .line 87
    .line 88
    .line 89
    sget-object p0, Lxb/d$a;->ReExecute:Lxb/d$a;

    .line 90
    .line 91
    return-object p0

    .line 92
    :cond_4
    sget-object p0, Lxb/d$a;->Failure:Lxb/d$a;

    .line 93
    .line 94
    return-object p0
.end method

.method public final type()Lxb/d$c;
    .locals 0

    .line 1
    sget-object p0, Lxb/d$c;->Authenticate:Lxb/d$c;

    .line 2
    .line 3
    return-object p0
.end method
