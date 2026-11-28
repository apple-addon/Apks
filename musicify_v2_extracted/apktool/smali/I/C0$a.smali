.class public final LI/C0$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI/C0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI/C0$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "V:",
        "LI/s;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LI/T0;

.field public final b:Lz0/C0;

.field public final synthetic c:LI/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "TS;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LI/C0;LI/T0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI/C0$a;->c:LI/C0;

    .line 5
    .line 6
    iput-object p2, p0, LI/C0$a;->a:LI/T0;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, LI/C0$a;->b:Lz0/C0;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Loi/l;Loi/l;)LI/C0$a$a;
    .locals 8

    .line 1
    iget-object v0, p0, LI/C0$a;->b:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, LI/C0$a$a;

    .line 8
    .line 9
    iget-object v2, p0, LI/C0$a;->c:LI/C0;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, LI/C0$a$a;

    .line 14
    .line 15
    new-instance v3, LI/C0$d;

    .line 16
    .line 17
    iget-object v4, v2, LI/C0;->a:LI/b0;

    .line 18
    .line 19
    iget-object v4, v4, LI/b0;->b:Lz0/C0;

    .line 20
    .line 21
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-interface {p2, v4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    iget-object v5, v2, LI/C0;->a:LI/b0;

    .line 30
    .line 31
    iget-object v5, v5, LI/b0;->b:Lz0/C0;

    .line 32
    .line 33
    invoke-virtual {v5}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    invoke-interface {p2, v5}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    iget-object v6, p0, LI/C0$a;->a:LI/T0;

    .line 42
    .line 43
    invoke-virtual {v6}, LI/T0;->a()Loi/l;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    invoke-interface {v7, v5}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    check-cast v5, LI/s;

    .line 52
    .line 53
    invoke-virtual {v5}, LI/s;->d()V

    .line 54
    .line 55
    .line 56
    invoke-direct {v3, v2, v4, v5, v6}, LI/C0$d;-><init>(LI/C0;Ljava/lang/Object;LI/s;LI/S0;)V

    .line 57
    .line 58
    .line 59
    invoke-direct {v1, p0, v3, p1, p2}, LI/C0$a$a;-><init>(LI/C0$a;LI/C0$d;Loi/l;Loi/l;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iget-object p0, v2, LI/C0;->i:LM0/q;

    .line 66
    .line 67
    invoke-virtual {p0, v3}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    :cond_0
    check-cast p2, Lkotlin/jvm/internal/n;

    .line 71
    .line 72
    iput-object p2, v1, LI/C0$a$a;->c:Lkotlin/jvm/internal/n;

    .line 73
    .line 74
    check-cast p1, Lkotlin/jvm/internal/n;

    .line 75
    .line 76
    iput-object p1, v1, LI/C0$a$a;->b:Lkotlin/jvm/internal/n;

    .line 77
    .line 78
    invoke-virtual {v2}, LI/C0;->e()LI/C0$b;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {v1, p0}, LI/C0$a$a;->d(LI/C0$b;)V

    .line 83
    .line 84
    .line 85
    return-object v1
.end method
