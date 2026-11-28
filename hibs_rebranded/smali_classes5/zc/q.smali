.class public abstract Lzc/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJc/c;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lzc/q$a;
    }
.end annotation


# static fields
.field public static final g:Ljava/lang/Object;
    .annotation build Lac/h0;
        version = "1.1"
    .end annotation
.end field


# instance fields
.field public transient a:LJc/c;

.field public final b:Ljava/lang/Object;
    .annotation build Lac/h0;
        version = "1.1"
    .end annotation
.end field

.field public final c:Ljava/lang/Class;
    .annotation build Lac/h0;
        version = "1.4"
    .end annotation
.end field

.field public final d:Ljava/lang/String;
    .annotation build Lac/h0;
        version = "1.4"
    .end annotation
.end field

.field public final e:Ljava/lang/String;
    .annotation build Lac/h0;
        version = "1.4"
    .end annotation
.end field

.field public final f:Z
    .annotation build Lac/h0;
        version = "1.4"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lzc/q$a;->a()Lzc/q$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lzc/q;->g:Ljava/lang/Object;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 3
    sget-object v0, Lzc/q;->g:Ljava/lang/Object;

    invoke-direct {p0, v0}, Lzc/q;-><init>(Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 6
    .annotation build Lac/h0;
        version = "1.1"
    .end annotation

    .line 1
    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    .line 2
    invoke-direct/range {v0 .. v5}, Lzc/q;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0
    .annotation build Lac/h0;
        version = "1.4"
    .end annotation

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Lzc/q;->b:Ljava/lang/Object;

    .line 6
    iput-object p2, p0, Lzc/q;->c:Ljava/lang/Class;

    .line 7
    iput-object p3, p0, Lzc/q;->d:Ljava/lang/String;

    .line 8
    iput-object p4, p0, Lzc/q;->e:Ljava/lang/String;

    .line 9
    iput-boolean p5, p0, Lzc/q;->f:Z

    return-void
.end method


# virtual methods
.method public F()LJc/s;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lzc/q;->k0()LJc/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LJc/c;->F()LJc/s;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public c()Z
    .locals 1
    .annotation build Lac/h0;
        version = "1.1"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lzc/q;->k0()LJc/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LJc/c;->c()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public d()Z
    .locals 1
    .annotation build Lac/h0;
        version = "1.3"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lzc/q;->k0()LJc/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LJc/c;->d()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public f()Z
    .locals 1
    .annotation build Lac/h0;
        version = "1.1"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lzc/q;->k0()LJc/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LJc/c;->f()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public varargs g0([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lzc/q;->k0()LJc/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, LJc/c;->g0([Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public getAnnotations()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/annotation/Annotation;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lzc/q;->k0()LJc/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LJc/b;->getAnnotations()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lzc/q;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getParameters()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LJc/n;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lzc/q;->k0()LJc/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LJc/c;->getParameters()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public getTypeParameters()Ljava/util/List;
    .locals 1
    .annotation build Lac/h0;
        version = "1.1"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LJc/t;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lzc/q;->k0()LJc/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LJc/c;->getTypeParameters()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public getVisibility()LJc/w;
    .locals 1
    .annotation build Lac/h0;
        version = "1.1"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lzc/q;->k0()LJc/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LJc/c;->getVisibility()LJc/w;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public abstract h0()LJc/c;
.end method

.method public i0()Ljava/lang/Object;
    .locals 1
    .annotation build Lac/h0;
        version = "1.1"
    .end annotation

    .line 1
    iget-object v0, p0, Lzc/q;->b:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public isOpen()Z
    .locals 1
    .annotation build Lac/h0;
        version = "1.1"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lzc/q;->k0()LJc/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LJc/c;->isOpen()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public j0()LJc/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lzc/q;->c:Ljava/lang/Class;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-boolean v1, p0, Lzc/q;->f:Z

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-static {v0}, Lzc/m0;->g(Ljava/lang/Class;)LJc/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    invoke-static {v0}, Lzc/m0;->d(Ljava/lang/Class;)LJc/d;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    return-object v0
.end method

.method public k0()LJc/c;
    .locals 1
    .annotation build Lac/h0;
        version = "1.1"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lzc/q;->n()LJc/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eq v0, p0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Lxc/q;

    .line 9
    .line 10
    invoke-direct {v0}, Lxc/q;-><init>()V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public l0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lzc/q;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()LJc/c;
    .locals 1
    .annotation build Lac/h0;
        version = "1.1"
    .end annotation

    .line 1
    iget-object v0, p0, Lzc/q;->a:LJc/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lzc/q;->h0()LJc/c;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lzc/q;->a:LJc/c;

    .line 10
    .line 11
    :cond_0
    return-object v0
.end method

.method public s(Ljava/util/Map;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lzc/q;->k0()LJc/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, LJc/c;->s(Ljava/util/Map;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
