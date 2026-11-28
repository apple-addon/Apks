.class public LH7/d$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH7/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public a:LH7/d$f;

.field public final synthetic b:LH7/d;


# direct methods
.method public constructor <init>(LH7/d;LH7/a;)V
    .locals 2

    .line 1
    iput-object p1, p0, LH7/d$c;->b:LH7/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, LH7/d;->t(LH7/d;)Ljava/util/HashMap;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, LH7/d$f;

    .line 15
    .line 16
    iput-object v0, p0, LH7/d$c;->a:LH7/d$f;

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    new-instance v0, LH7/d$f;

    .line 21
    .line 22
    invoke-direct {v0, p2}, LH7/d$f;-><init>(LH7/a;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, LH7/d$c;->a:LH7/d$f;

    .line 26
    .line 27
    invoke-static {p1}, LH7/d;->t(LH7/d;)Ljava/util/HashMap;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, LH7/d$c;->a:LH7/d$f;

    .line 32
    .line 33
    invoke-virtual {v0, p2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    invoke-static {p1}, LH7/d;->w(LH7/d;)Ljava/util/ArrayList;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object p2, p0, LH7/d$c;->a:LH7/d$f;

    .line 41
    .line 42
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
.end method


# virtual methods
.method public a(J)LH7/d$c;
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [F

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, LH7/q;->W([F)LH7/q;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p1, p2}, LH7/q;->f0(J)LH7/q;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, LH7/d$c;->b(LH7/a;)LH7/d$c;

    .line 15
    .line 16
    .line 17
    return-object p0

    .line 18
    nop

    .line 19
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public b(LH7/a;)LH7/d$c;
    .locals 2

    .line 1
    iget-object v0, p0, LH7/d$c;->b:LH7/d;

    .line 2
    .line 3
    invoke-static {v0}, LH7/d;->t(LH7/d;)Ljava/util/HashMap;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LH7/d$f;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, LH7/d$f;

    .line 16
    .line 17
    invoke-direct {v0, p1}, LH7/d$f;-><init>(LH7/a;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, LH7/d$c;->b:LH7/d;

    .line 21
    .line 22
    invoke-static {v1}, LH7/d;->t(LH7/d;)Ljava/util/HashMap;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, LH7/d$c;->b:LH7/d;

    .line 30
    .line 31
    invoke-static {p1}, LH7/d;->w(LH7/d;)Ljava/util/ArrayList;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    :cond_0
    new-instance p1, LH7/d$d;

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    invoke-direct {p1, v0, v1}, LH7/d$d;-><init>(LH7/d$f;I)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, LH7/d$c;->a:LH7/d$f;

    .line 45
    .line 46
    invoke-virtual {v0, p1}, LH7/d$f;->a(LH7/d$d;)V

    .line 47
    .line 48
    .line 49
    return-object p0
.end method

.method public c(LH7/a;)LH7/d$c;
    .locals 3

    .line 1
    iget-object v0, p0, LH7/d$c;->b:LH7/d;

    .line 2
    .line 3
    invoke-static {v0}, LH7/d;->t(LH7/d;)Ljava/util/HashMap;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LH7/d$f;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, LH7/d$f;

    .line 16
    .line 17
    invoke-direct {v0, p1}, LH7/d$f;-><init>(LH7/a;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, LH7/d$c;->b:LH7/d;

    .line 21
    .line 22
    invoke-static {v1}, LH7/d;->t(LH7/d;)Ljava/util/HashMap;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, LH7/d$c;->b:LH7/d;

    .line 30
    .line 31
    invoke-static {p1}, LH7/d;->w(LH7/d;)Ljava/util/ArrayList;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    :cond_0
    new-instance p1, LH7/d$d;

    .line 39
    .line 40
    iget-object v1, p0, LH7/d$c;->a:LH7/d$f;

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    invoke-direct {p1, v1, v2}, LH7/d$d;-><init>(LH7/d$f;I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p1}, LH7/d$f;->a(LH7/d$d;)V

    .line 47
    .line 48
    .line 49
    return-object p0
.end method

.method public d(LH7/a;)LH7/d$c;
    .locals 3

    .line 1
    iget-object v0, p0, LH7/d$c;->b:LH7/d;

    .line 2
    .line 3
    invoke-static {v0}, LH7/d;->t(LH7/d;)Ljava/util/HashMap;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LH7/d$f;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, LH7/d$f;

    .line 16
    .line 17
    invoke-direct {v0, p1}, LH7/d$f;-><init>(LH7/a;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, LH7/d$c;->b:LH7/d;

    .line 21
    .line 22
    invoke-static {v1}, LH7/d;->t(LH7/d;)Ljava/util/HashMap;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, LH7/d$c;->b:LH7/d;

    .line 30
    .line 31
    invoke-static {p1}, LH7/d;->w(LH7/d;)Ljava/util/ArrayList;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    :cond_0
    new-instance p1, LH7/d$d;

    .line 39
    .line 40
    iget-object v1, p0, LH7/d$c;->a:LH7/d$f;

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    invoke-direct {p1, v1, v2}, LH7/d$d;-><init>(LH7/d$f;I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p1}, LH7/d$f;->a(LH7/d$d;)V

    .line 47
    .line 48
    .line 49
    return-object p0
.end method
