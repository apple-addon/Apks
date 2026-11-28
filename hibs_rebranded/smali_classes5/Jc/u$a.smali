.class public final LJc/u$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJc/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lzc/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LJc/u$a;-><init>()V

    return-void
.end method

.method public static synthetic d()V
    .locals 0
    .annotation build Lac/b0;
    .end annotation

    .line 1
    return-void
.end method


# virtual methods
.method public final a(LJc/s;)LJc/u;
    .locals 2
    .param p1    # LJc/s;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation runtime Lxc/m;
    .end annotation

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LJc/u;

    .line 7
    .line 8
    sget-object v1, LJc/v;->b:LJc/v;

    .line 9
    .line 10
    invoke-direct {v0, v1, p1}, LJc/u;-><init>(LJc/v;LJc/s;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final b(LJc/s;)LJc/u;
    .locals 2
    .param p1    # LJc/s;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation runtime Lxc/m;
    .end annotation

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LJc/u;

    .line 7
    .line 8
    sget-object v1, LJc/v;->c:LJc/v;

    .line 9
    .line 10
    invoke-direct {v0, v1, p1}, LJc/u;-><init>(LJc/v;LJc/s;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final c()LJc/u;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    sget-object v0, LJc/u;->d:LJc/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e(LJc/s;)LJc/u;
    .locals 2
    .param p1    # LJc/s;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation runtime Lxc/m;
    .end annotation

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LJc/u;

    .line 7
    .line 8
    sget-object v1, LJc/v;->a:LJc/v;

    .line 9
    .line 10
    invoke-direct {v0, v1, p1}, LJc/u;-><init>(LJc/v;LJc/s;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method
