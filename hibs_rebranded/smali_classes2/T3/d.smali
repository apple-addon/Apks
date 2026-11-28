.class public LT3/d;
.super LT3/a;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>(LG3/j;LS3/f;Ljava/lang/String;ZLG3/j;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, LT3/a;-><init>(LG3/j;LS3/f;Ljava/lang/String;ZLG3/j;)V

    return-void
.end method

.method public constructor <init>(LT3/d;LG3/d;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, LT3/a;-><init>(LT3/a;LG3/d;)V

    return-void
.end method


# virtual methods
.method public g(LG3/d;)LS3/e;
    .locals 1

    .line 1
    iget-object v0, p0, LT3/p;->c:LG3/d;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LT3/d;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LT3/d;-><init>(LT3/d;LG3/d;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public k()Lv3/F$a;
    .locals 1

    .line 1
    sget-object v0, Lv3/F$a;->d:Lv3/F$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public v()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method
