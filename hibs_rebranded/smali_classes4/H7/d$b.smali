.class public LH7/d$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LH7/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH7/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public a:LH7/d;

.field public final synthetic b:LH7/d;


# direct methods
.method public constructor <init>(LH7/d;LH7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH7/d$b;->b:LH7/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LH7/d$b;->a:LH7/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LH7/a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public b(LH7/a;)V
    .locals 3

    .line 1
    iget-object p1, p0, LH7/d$b;->b:LH7/d;

    .line 2
    .line 3
    iget-boolean v0, p1, LH7/d;->h:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, LH7/d;->s(LH7/d;)Ljava/util/ArrayList;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, LH7/d$b;->b:LH7/d;

    .line 18
    .line 19
    iget-object p1, p1, LH7/a;->a:Ljava/util/ArrayList;

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    const/4 v0, 0x0

    .line 28
    :goto_0
    if-ge v0, p1, :cond_0

    .line 29
    .line 30
    iget-object v1, p0, LH7/d$b;->b:LH7/d;

    .line 31
    .line 32
    iget-object v1, v1, LH7/a;->a:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, LH7/a$a;

    .line 39
    .line 40
    iget-object v2, p0, LH7/d$b;->a:LH7/d;

    .line 41
    .line 42
    invoke-interface {v1, v2}, LH7/a$a;->b(LH7/a;)V

    .line 43
    .line 44
    .line 45
    add-int/lit8 v0, v0, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    return-void
.end method

.method public c(LH7/a;)V
    .locals 5

    .line 1
    invoke-virtual {p1, p0}, LH7/a;->j(LH7/a$a;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LH7/d$b;->b:LH7/d;

    .line 5
    .line 6
    invoke-static {v0}, LH7/d;->s(LH7/d;)Ljava/util/ArrayList;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LH7/d$b;->a:LH7/d;

    .line 14
    .line 15
    invoke-static {v0}, LH7/d;->t(LH7/d;)Ljava/util/HashMap;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, LH7/d$f;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    iput-boolean v0, p1, LH7/d$f;->f:Z

    .line 27
    .line 28
    iget-object p1, p0, LH7/d$b;->b:LH7/d;

    .line 29
    .line 30
    iget-boolean p1, p1, LH7/d;->h:Z

    .line 31
    .line 32
    if-nez p1, :cond_3

    .line 33
    .line 34
    iget-object p1, p0, LH7/d$b;->a:LH7/d;

    .line 35
    .line 36
    invoke-static {p1}, LH7/d;->u(LH7/d;)Ljava/util/ArrayList;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const/4 v1, 0x0

    .line 45
    const/4 v2, 0x0

    .line 46
    :goto_0
    if-ge v2, v0, :cond_1

    .line 47
    .line 48
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    check-cast v3, LH7/d$f;

    .line 53
    .line 54
    iget-boolean v3, v3, LH7/d$f;->f:Z

    .line 55
    .line 56
    if-nez v3, :cond_0

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    iget-object p1, p0, LH7/d$b;->b:LH7/d;

    .line 63
    .line 64
    iget-object p1, p1, LH7/a;->a:Ljava/util/ArrayList;

    .line 65
    .line 66
    if-eqz p1, :cond_2

    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/util/ArrayList;->clone()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    check-cast p1, Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    const/4 v2, 0x0

    .line 79
    :goto_1
    if-ge v2, v0, :cond_2

    .line 80
    .line 81
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    check-cast v3, LH7/a$a;

    .line 86
    .line 87
    iget-object v4, p0, LH7/d$b;->a:LH7/d;

    .line 88
    .line 89
    invoke-interface {v3, v4}, LH7/a$a;->c(LH7/a;)V

    .line 90
    .line 91
    .line 92
    add-int/lit8 v2, v2, 0x1

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    iget-object p1, p0, LH7/d$b;->a:LH7/d;

    .line 96
    .line 97
    invoke-static {p1, v1}, LH7/d;->v(LH7/d;Z)Z

    .line 98
    .line 99
    .line 100
    :cond_3
    :goto_2
    return-void
.end method

.method public e(LH7/a;)V
    .locals 0

    .line 1
    return-void
.end method
