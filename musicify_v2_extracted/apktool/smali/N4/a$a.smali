.class public final LN4/a$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN4/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LN4/a;


# direct methods
.method public constructor <init>(LN4/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN4/a$a;->a:LN4/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LN4/i$b;LN4/g;Ljava/util/ArrayList;)V
    .locals 8

    .line 1
    iget-object v0, p0, LN4/a$a;->a:LN4/a;

    .line 2
    .line 3
    iget-object p0, v0, LN4/a;->z:LN4/i$b;

    .line 4
    .line 5
    if-ne p1, p0, :cond_1

    .line 6
    .line 7
    if-eqz p2, :cond_1

    .line 8
    .line 9
    iget-object p0, v0, LN4/a;->y:LN4/m$g;

    .line 10
    .line 11
    iget-object p0, p0, LN4/m$g;->a:LN4/m$f;

    .line 12
    .line 13
    invoke-virtual {p2}, LN4/g;->d()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v0, p0, p1}, LN4/a;->b(LN4/m$f;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    new-instance v2, LN4/m$d;

    .line 22
    .line 23
    invoke-direct {v2, p0, p1, v1}, LN4/m$d;-><init>(LN4/m$f;Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2, p2}, LN4/m$g;->i(LN4/g;)I

    .line 27
    .line 28
    .line 29
    iget-object p0, v0, LN4/a;->d:LN4/m$g;

    .line 30
    .line 31
    if-ne p0, v2, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object v3, v0, LN4/a;->z:LN4/i$b;

    .line 35
    .line 36
    iget-object v6, v0, LN4/a;->y:LN4/m$g;

    .line 37
    .line 38
    const/4 v4, 0x3

    .line 39
    const/4 v5, 0x1

    .line 40
    move-object v1, v0

    .line 41
    move-object v7, p3

    .line 42
    invoke-virtual/range {v0 .. v7}, LN4/a;->k(LN4/a;LN4/m$g;LN4/i$e;IZLN4/m$g;Ljava/util/ArrayList;)V

    .line 43
    .line 44
    .line 45
    const/4 p0, 0x0

    .line 46
    iput-object p0, v0, LN4/a;->y:LN4/m$g;

    .line 47
    .line 48
    iput-object p0, v0, LN4/a;->z:LN4/i$b;

    .line 49
    .line 50
    return-void

    .line 51
    :cond_1
    move-object v7, p3

    .line 52
    iget-object p0, v0, LN4/a;->e:LN4/i$e;

    .line 53
    .line 54
    if-ne p1, p0, :cond_3

    .line 55
    .line 56
    if-eqz p2, :cond_2

    .line 57
    .line 58
    iget-object p0, v0, LN4/a;->d:LN4/m$g;

    .line 59
    .line 60
    invoke-virtual {v0, p0, p2}, LN4/a;->q(LN4/m$g;LN4/g;)I

    .line 61
    .line 62
    .line 63
    :cond_2
    iget-object p0, v0, LN4/a;->d:LN4/m$g;

    .line 64
    .line 65
    invoke-virtual {p0}, LN4/m$g;->a()LN4/m$d;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    if-eqz p0, :cond_3

    .line 70
    .line 71
    invoke-virtual {p0, v7}, LN4/m$d;->p(Ljava/util/ArrayList;)V

    .line 72
    .line 73
    .line 74
    :cond_3
    :goto_0
    return-void
.end method
