.class public final LG3/w$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG3/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final d:LG3/w$b;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:LG3/j;

.field public final b:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LS3/h;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LG3/w$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, v1, v1}, LG3/w$b;-><init>(LG3/j;LG3/o;LS3/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LG3/w$b;->d:LG3/w$b;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LG3/j;LG3/o;LS3/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;",
            "LS3/h;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG3/w$b;->a:LG3/j;

    .line 5
    .line 6
    iput-object p2, p0, LG3/w$b;->b:LG3/o;

    .line 7
    .line 8
    iput-object p3, p0, LG3/w$b;->c:LS3/h;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(LG3/w;LG3/j;)LG3/w$b;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_2

    .line 3
    .line 4
    iget-object p1, p0, LG3/w$b;->a:LG3/j;

    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    iget-object p1, p0, LG3/w$b;->b:LG3/o;

    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance p1, LG3/w$b;

    .line 14
    .line 15
    invoke-direct {p1, v0, v0, v0}, LG3/w$b;-><init>(LG3/j;LG3/o;LS3/h;)V

    .line 16
    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_1
    :goto_0
    return-object p0

    .line 20
    :cond_2
    iget-object v1, p0, LG3/w$b;->a:LG3/j;

    .line 21
    .line 22
    invoke-virtual {p2, v1}, LG3/j;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_3

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_3
    invoke-virtual {p2}, LG3/j;->X()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_4

    .line 34
    .line 35
    invoke-virtual {p1}, LG3/w;->h()LW3/k;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    :try_start_0
    invoke-virtual {p1, p2}, LG3/E;->c0(LG3/j;)LS3/h;

    .line 40
    .line 41
    .line 42
    move-result-object p1
    :try_end_0
    .catch LG3/l; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    new-instance p2, LG3/w$b;

    .line 44
    .line 45
    invoke-direct {p2, v0, v0, p1}, LG3/w$b;-><init>(LG3/j;LG3/o;LS3/h;)V

    .line 46
    .line 47
    .line 48
    return-object p2

    .line 49
    :catch_0
    move-exception p1

    .line 50
    new-instance p2, LG3/A;

    .line 51
    .line 52
    invoke-direct {p2, p1}, LG3/A;-><init>(LG3/l;)V

    .line 53
    .line 54
    .line 55
    throw p2

    .line 56
    :cond_4
    sget-object v1, LG3/D;->y:LG3/D;

    .line 57
    .line 58
    invoke-virtual {p1, v1}, LG3/w;->x(LG3/D;)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_6

    .line 63
    .line 64
    invoke-virtual {p1}, LG3/w;->h()LW3/k;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    const/4 v1, 0x1

    .line 69
    :try_start_1
    invoke-virtual {p1, p2, v1, v0}, LG3/E;->d0(LG3/j;ZLG3/d;)LG3/o;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    instance-of v1, p1, LX3/q;

    .line 74
    .line 75
    if-eqz v1, :cond_5

    .line 76
    .line 77
    new-instance v1, LG3/w$b;

    .line 78
    .line 79
    check-cast p1, LX3/q;

    .line 80
    .line 81
    invoke-virtual {p1}, LX3/q;->e()LS3/h;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-direct {v1, p2, v0, p1}, LG3/w$b;-><init>(LG3/j;LG3/o;LS3/h;)V

    .line 86
    .line 87
    .line 88
    return-object v1

    .line 89
    :cond_5
    new-instance v1, LG3/w$b;

    .line 90
    .line 91
    invoke-direct {v1, p2, p1, v0}, LG3/w$b;-><init>(LG3/j;LG3/o;LS3/h;)V
    :try_end_1
    .catch LG3/l; {:try_start_1 .. :try_end_1} :catch_1

    .line 92
    .line 93
    .line 94
    return-object v1

    .line 95
    :catch_1
    :cond_6
    new-instance p1, LG3/w$b;

    .line 96
    .line 97
    iget-object v1, p0, LG3/w$b;->c:LS3/h;

    .line 98
    .line 99
    invoke-direct {p1, p2, v0, v1}, LG3/w$b;-><init>(LG3/j;LG3/o;LS3/h;)V

    .line 100
    .line 101
    .line 102
    return-object p1
.end method

.method public final b()LS3/h;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w$b;->c:LS3/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/w$b;->b:LG3/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w$b;->b:LG3/o;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LG3/w$b;->c:LS3/h;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 13
    :goto_1
    return v0
.end method

.method public e(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;LW3/k;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v5, p0, LG3/w$b;->c:LS3/h;

    .line 2
    .line 3
    if-eqz v5, :cond_0

    .line 4
    .line 5
    iget-object v3, p0, LG3/w$b;->a:LG3/j;

    .line 6
    .line 7
    iget-object v4, p0, LG3/w$b;->b:LG3/o;

    .line 8
    .line 9
    move-object v0, p3

    .line 10
    move-object v1, p1

    .line 11
    move-object v2, p2

    .line 12
    invoke-virtual/range {v0 .. v5}, LW3/k;->b1(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;LG3/j;LG3/o;LS3/h;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, LG3/w$b;->b:LG3/o;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v1, p0, LG3/w$b;->a:LG3/j;

    .line 21
    .line 22
    invoke-virtual {p3, p1, p2, v1, v0}, LW3/k;->e1(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;LG3/j;LG3/o;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-object v0, p0, LG3/w$b;->a:LG3/j;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-virtual {p3, p1, p2, v0}, LW3/k;->d1(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;LG3/j;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    invoke-virtual {p3, p1, p2}, LW3/k;->c1(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void
.end method
