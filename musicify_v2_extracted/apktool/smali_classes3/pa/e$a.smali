.class public final Lpa/e$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lpa/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Lpa/e;


# direct methods
.method public constructor <init>(Lpa/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpa/e$a;->a:Lpa/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lsa/f$a;Lsa/f$a;)V
    .locals 5

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x0

    .line 3
    const-string v2, "oldState"

    .line 4
    .line 5
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v3, "newState"

    .line 9
    .line 10
    invoke-static {p2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lpa/e$a;->a:Lpa/e;

    .line 14
    .line 15
    iget-object v3, p0, Lpa/e;->d:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    sget-object v3, Lsa/f$a;->Negotiating:Lsa/f$a;

    .line 24
    .line 25
    if-ne p1, v3, :cond_0

    .line 26
    .line 27
    sget-object v3, Lsa/f$a;->Connected:Lsa/f$a;

    .line 28
    .line 29
    if-ne p2, v3, :cond_0

    .line 30
    .line 31
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 32
    .line 33
    sget-object v3, LXj/b;->b:LXj/b;

    .line 34
    .line 35
    invoke-static {v3}, LNj/H;->a(Lei/e;)LUj/d;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    new-instance v4, Lpa/e$a$a;

    .line 40
    .line 41
    invoke-direct {v4, p0, v1}, Lpa/e$a$a;-><init>(Lpa/e;Lkotlin/coroutines/Continuation;)V

    .line 42
    .line 43
    .line 44
    invoke-static {v3, v1, v1, v4, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 45
    .line 46
    .line 47
    :cond_0
    iget-object p0, p0, Lpa/e;->b:LY9/f;

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string p1, "state"

    .line 56
    .line 57
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    sget-object p1, Lsa/f$a;->Connected:Lsa/f$a;

    .line 61
    .line 62
    if-ne p2, p1, :cond_1

    .line 63
    .line 64
    new-instance p1, LG7/f;

    .line 65
    .line 66
    const/4 p2, 0x2

    .line 67
    invoke-direct {p1, p0, p2}, LG7/f;-><init>(Ljava/lang/Object;I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, p1}, LY9/f;->a(Loi/l;)V

    .line 71
    .line 72
    .line 73
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 74
    .line 75
    sget-object p1, LXj/b;->b:LXj/b;

    .line 76
    .line 77
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    new-instance p2, LY9/k;

    .line 82
    .line 83
    invoke-direct {p2, p0, v1}, LY9/k;-><init>(LY9/f;Lkotlin/coroutines/Continuation;)V

    .line 84
    .line 85
    .line 86
    invoke-static {p1, v1, v1, p2, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 87
    .line 88
    .line 89
    :cond_1
    return-void
.end method
