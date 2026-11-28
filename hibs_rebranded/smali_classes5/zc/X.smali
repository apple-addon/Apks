.class public abstract Lzc/X;
.super Lzc/b0;
.source "SourceFile"

# interfaces
.implements LJc/l;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzc/b0;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0
    .annotation build Lac/h0;
        version = "1.1"
    .end annotation

    .line 2
    invoke-direct {p0, p1}, Lzc/b0;-><init>(Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0
    .annotation build Lac/h0;
        version = "1.4"
    .end annotation

    .line 3
    invoke-direct/range {p0 .. p5}, Lzc/b0;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic a()LJc/o$c;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lzc/X;->a()LJc/q$a;

    move-result-object v0

    return-object v0
.end method

.method public a()LJc/q$a;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lzc/k0;->m0()LJc/o;

    move-result-object v0

    check-cast v0, LJc/l;

    invoke-interface {v0}, LJc/q;->a()LJc/q$a;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic b()LJc/j$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lzc/X;->b()LJc/l$a;

    move-result-object v0

    return-object v0
.end method

.method public b()LJc/l$a;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lzc/k0;->m0()LJc/o;

    move-result-object v0

    check-cast v0, LJc/l;

    invoke-interface {v0}, LJc/l;->b()LJc/l$a;

    move-result-object v0

    return-object v0
.end method

.method public h0()LJc/c;
    .locals 1

    .line 1
    invoke-static {p0}, Lzc/m0;->k(Lzc/X;)LJc/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-interface {p0, p1}, LJc/q;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public j(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation build Lac/h0;
        version = "1.1"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lzc/k0;->m0()LJc/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LJc/l;

    .line 6
    .line 7
    invoke-interface {v0, p1}, LJc/q;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
