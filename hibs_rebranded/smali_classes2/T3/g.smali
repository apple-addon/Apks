.class public LT3/g;
.super LT3/b;
.source "SourceFile"


# instance fields
.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(LS3/f;LG3/d;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LT3/b;-><init>(LS3/f;LG3/d;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LT3/g;->c:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic D(LG3/d;)LT3/b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LT3/g;->E(LG3/d;)LT3/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public E(LG3/d;)LT3/g;
    .locals 3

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
    new-instance v0, LT3/g;

    .line 8
    .line 9
    iget-object v1, p0, LT3/s;->a:LS3/f;

    .line 10
    .line 11
    iget-object v2, p0, LT3/g;->c:Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct {v0, v1, p1, v2}, LT3/g;-><init>(LS3/f;LG3/d;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-object v0
.end method

.method public bridge synthetic b(LG3/d;)LS3/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LT3/g;->E(LG3/d;)LT3/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LT3/g;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Lv3/F$a;
    .locals 1

    .line 1
    sget-object v0, Lv3/F$a;->a:Lv3/F$a;

    .line 2
    .line 3
    return-object v0
.end method
