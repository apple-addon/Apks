.class public LT3/b;
.super LT3/s;
.source "SourceFile"


# direct methods
.method public constructor <init>(LS3/f;LG3/d;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LT3/s;-><init>(LS3/f;LG3/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public D(LG3/d;)LT3/b;
    .locals 2

    .line 1
    iget-object v0, p0, LT3/s;->b:LG3/d;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, LT3/b;

    .line 8
    .line 9
    iget-object v1, p0, LT3/s;->a:LS3/f;

    .line 10
    .line 11
    invoke-direct {v0, v1, p1}, LT3/b;-><init>(LS3/f;LG3/d;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-object v0
.end method

.method public bridge synthetic b(LG3/d;)LS3/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LT3/b;->D(LG3/d;)LT3/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e()Lv3/F$a;
    .locals 1

    .line 1
    sget-object v0, Lv3/F$a;->c:Lv3/F$a;

    .line 2
    .line 3
    return-object v0
.end method
