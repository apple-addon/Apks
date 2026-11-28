.class public final LSi/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:LSi/d;

.field public final b:LEi/g0;

.field public final c:LSi/a;

.field public final d:Luj/Y;

.field public final e:LUi/j;


# direct methods
.method public constructor <init>(LSi/d;LEi/g0;LSi/a;Luj/Y;LUi/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSi/c;->a:LSi/d;

    .line 5
    .line 6
    iput-object p2, p0, LSi/c;->b:LEi/g0;

    .line 7
    .line 8
    iput-object p3, p0, LSi/c;->c:LSi/a;

    .line 9
    .line 10
    iput-object p4, p0, LSi/c;->d:Luj/Y;

    .line 11
    .line 12
    iput-object p5, p0, LSi/c;->e:LUi/j;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 14

    .line 1
    iget-object v0, p0, LSi/c;->a:LSi/d;

    .line 2
    .line 3
    iget-object v0, v0, LSi/d;->d:Luj/c0;

    .line 4
    .line 5
    iget-object v1, p0, LSi/c;->d:Luj/Y;

    .line 6
    .line 7
    invoke-interface {v1}, Luj/Y;->d()LEi/h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v1}, LEi/h;->m()Luj/H;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    :goto_0
    move-object v6, v1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    goto :goto_0

    .line 21
    :goto_1
    iget-object v2, p0, LSi/c;->c:LSi/a;

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    const/16 v7, 0x1f

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    const/4 v5, 0x0

    .line 28
    invoke-static/range {v2 .. v7}, LSi/a;->a(LSi/a;LSi/b;ZLjava/util/Set;Luj/H;I)LSi/a;

    .line 29
    .line 30
    .line 31
    move-result-object v8

    .line 32
    iget-object v1, p0, LSi/c;->e:LUi/j;

    .line 33
    .line 34
    invoke-interface {v1}, LUi/j;->n()Z

    .line 35
    .line 36
    .line 37
    move-result v10

    .line 38
    const/4 v9, 0x0

    .line 39
    const/16 v13, 0x3b

    .line 40
    .line 41
    const/4 v11, 0x0

    .line 42
    const/4 v12, 0x0

    .line 43
    invoke-static/range {v8 .. v13}, LSi/a;->a(LSi/a;LSi/b;ZLjava/util/Set;Luj/H;I)LSi/a;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget-object p0, p0, LSi/c;->b:LEi/g0;

    .line 48
    .line 49
    invoke-virtual {v0, p0, v1}, Luj/c0;->b(LEi/g0;LSi/a;)Luj/z;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0
.end method
