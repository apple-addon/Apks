.class public LW3/d;
.super LW3/o;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime LH3/a;
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L

.field public static final t:Ljava/lang/Object;


# instance fields
.field public final c:LA3/m;

.field public final d:LG3/y;

.field public final e:LG3/j;

.field public final f:LG3/j;

.field public g:LG3/j;

.field public final transient h:La4/b;

.field public final i:LO3/h;

.field public transient j:Ljava/lang/reflect/Method;

.field public transient k:Ljava/lang/reflect/Field;

.field public l:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public m:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public n:LS3/h;

.field public transient o:LX3/k;

.field public final p:Z

.field public final q:Ljava/lang/Object;

.field public final r:[Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public transient s:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lv3/u$a;->d:Lv3/u$a;

    .line 2
    .line 3
    sput-object v0, LW3/d;->t:Ljava/lang/Object;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 25
    sget-object v0, LG3/x;->j:LG3/x;

    invoke-direct {p0, v0}, LW3/o;-><init>(LG3/x;)V

    const/4 v0, 0x0

    .line 26
    iput-object v0, p0, LW3/d;->i:LO3/h;

    .line 27
    iput-object v0, p0, LW3/d;->h:La4/b;

    .line 28
    iput-object v0, p0, LW3/d;->c:LA3/m;

    .line 29
    iput-object v0, p0, LW3/d;->d:LG3/y;

    .line 30
    iput-object v0, p0, LW3/d;->r:[Ljava/lang/Class;

    .line 31
    iput-object v0, p0, LW3/d;->e:LG3/j;

    .line 32
    iput-object v0, p0, LW3/d;->l:LG3/o;

    .line 33
    iput-object v0, p0, LW3/d;->o:LX3/k;

    .line 34
    iput-object v0, p0, LW3/d;->n:LS3/h;

    .line 35
    iput-object v0, p0, LW3/d;->f:LG3/j;

    .line 36
    iput-object v0, p0, LW3/d;->j:Ljava/lang/reflect/Method;

    .line 37
    iput-object v0, p0, LW3/d;->k:Ljava/lang/reflect/Field;

    const/4 v1, 0x0

    .line 38
    iput-boolean v1, p0, LW3/d;->p:Z

    .line 39
    iput-object v0, p0, LW3/d;->q:Ljava/lang/Object;

    .line 40
    iput-object v0, p0, LW3/d;->m:LG3/o;

    return-void
.end method

.method public constructor <init>(LO3/s;LO3/h;La4/b;LG3/j;LG3/o;LS3/h;LG3/j;ZLjava/lang/Object;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/s;",
            "LO3/h;",
            "La4/b;",
            "LG3/j;",
            "LG3/o<",
            "*>;",
            "LS3/h;",
            "LG3/j;",
            "Z",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v10, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move/from16 v8, p8

    move-object/from16 v9, p9

    .line 2
    invoke-direct/range {v0 .. v10}, LW3/d;-><init>(LO3/s;LO3/h;La4/b;LG3/j;LG3/o;LS3/h;LG3/j;ZLjava/lang/Object;[Ljava/lang/Class;)V

    return-void
.end method

.method public constructor <init>(LO3/s;LO3/h;La4/b;LG3/j;LG3/o;LS3/h;LG3/j;ZLjava/lang/Object;[Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/s;",
            "LO3/h;",
            "La4/b;",
            "LG3/j;",
            "LG3/o<",
            "*>;",
            "LS3/h;",
            "LG3/j;",
            "Z",
            "Ljava/lang/Object;",
            "[",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1}, LW3/o;-><init>(LO3/s;)V

    .line 4
    iput-object p2, p0, LW3/d;->i:LO3/h;

    .line 5
    iput-object p3, p0, LW3/d;->h:La4/b;

    .line 6
    new-instance p3, LA3/m;

    invoke-virtual {p1}, LO3/s;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p3, v0}, LA3/m;-><init>(Ljava/lang/String;)V

    iput-object p3, p0, LW3/d;->c:LA3/m;

    .line 7
    invoke-virtual {p1}, LO3/s;->i()LG3/y;

    move-result-object p1

    iput-object p1, p0, LW3/d;->d:LG3/y;

    .line 8
    iput-object p4, p0, LW3/d;->e:LG3/j;

    .line 9
    iput-object p5, p0, LW3/d;->l:LG3/o;

    const/4 p1, 0x0

    if-nez p5, :cond_0

    .line 10
    invoke-static {}, LX3/k;->c()LX3/k;

    move-result-object p3

    goto :goto_0

    :cond_0
    move-object p3, p1

    :goto_0
    iput-object p3, p0, LW3/d;->o:LX3/k;

    .line 11
    iput-object p6, p0, LW3/d;->n:LS3/h;

    .line 12
    iput-object p7, p0, LW3/d;->f:LG3/j;

    .line 13
    instance-of p3, p2, LO3/f;

    if-eqz p3, :cond_1

    .line 14
    iput-object p1, p0, LW3/d;->j:Ljava/lang/reflect/Method;

    .line 15
    invoke-virtual {p2}, LO3/h;->q()Ljava/lang/reflect/Member;

    move-result-object p2

    check-cast p2, Ljava/lang/reflect/Field;

    iput-object p2, p0, LW3/d;->k:Ljava/lang/reflect/Field;

    goto :goto_1

    .line 16
    :cond_1
    instance-of p3, p2, LO3/i;

    if-eqz p3, :cond_2

    .line 17
    invoke-virtual {p2}, LO3/h;->q()Ljava/lang/reflect/Member;

    move-result-object p2

    check-cast p2, Ljava/lang/reflect/Method;

    iput-object p2, p0, LW3/d;->j:Ljava/lang/reflect/Method;

    .line 18
    iput-object p1, p0, LW3/d;->k:Ljava/lang/reflect/Field;

    goto :goto_1

    .line 19
    :cond_2
    iput-object p1, p0, LW3/d;->j:Ljava/lang/reflect/Method;

    .line 20
    iput-object p1, p0, LW3/d;->k:Ljava/lang/reflect/Field;

    .line 21
    :goto_1
    iput-boolean p8, p0, LW3/d;->p:Z

    .line 22
    iput-object p9, p0, LW3/d;->q:Ljava/lang/Object;

    .line 23
    iput-object p1, p0, LW3/d;->m:LG3/o;

    .line 24
    iput-object p10, p0, LW3/d;->r:[Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(LW3/d;)V
    .locals 1

    .line 41
    iget-object v0, p1, LW3/d;->c:LA3/m;

    invoke-direct {p0, p1, v0}, LW3/d;-><init>(LW3/d;LA3/m;)V

    return-void
.end method

.method public constructor <init>(LW3/d;LA3/m;)V
    .locals 1

    .line 61
    invoke-direct {p0, p1}, LW3/o;-><init>(LW3/o;)V

    .line 62
    iput-object p2, p0, LW3/d;->c:LA3/m;

    .line 63
    iget-object p2, p1, LW3/d;->d:LG3/y;

    iput-object p2, p0, LW3/d;->d:LG3/y;

    .line 64
    iget-object p2, p1, LW3/d;->i:LO3/h;

    iput-object p2, p0, LW3/d;->i:LO3/h;

    .line 65
    iget-object p2, p1, LW3/d;->h:La4/b;

    iput-object p2, p0, LW3/d;->h:La4/b;

    .line 66
    iget-object p2, p1, LW3/d;->e:LG3/j;

    iput-object p2, p0, LW3/d;->e:LG3/j;

    .line 67
    iget-object p2, p1, LW3/d;->j:Ljava/lang/reflect/Method;

    iput-object p2, p0, LW3/d;->j:Ljava/lang/reflect/Method;

    .line 68
    iget-object p2, p1, LW3/d;->k:Ljava/lang/reflect/Field;

    iput-object p2, p0, LW3/d;->k:Ljava/lang/reflect/Field;

    .line 69
    iget-object p2, p1, LW3/d;->l:LG3/o;

    iput-object p2, p0, LW3/d;->l:LG3/o;

    .line 70
    iget-object p2, p1, LW3/d;->m:LG3/o;

    iput-object p2, p0, LW3/d;->m:LG3/o;

    .line 71
    iget-object p2, p1, LW3/d;->s:Ljava/util/HashMap;

    if-eqz p2, :cond_0

    .line 72
    new-instance p2, Ljava/util/HashMap;

    iget-object v0, p1, LW3/d;->s:Ljava/util/HashMap;

    invoke-direct {p2, v0}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    iput-object p2, p0, LW3/d;->s:Ljava/util/HashMap;

    .line 73
    :cond_0
    iget-object p2, p1, LW3/d;->f:LG3/j;

    iput-object p2, p0, LW3/d;->f:LG3/j;

    .line 74
    iget-object p2, p1, LW3/d;->o:LX3/k;

    iput-object p2, p0, LW3/d;->o:LX3/k;

    .line 75
    iget-boolean p2, p1, LW3/d;->p:Z

    iput-boolean p2, p0, LW3/d;->p:Z

    .line 76
    iget-object p2, p1, LW3/d;->q:Ljava/lang/Object;

    iput-object p2, p0, LW3/d;->q:Ljava/lang/Object;

    .line 77
    iget-object p2, p1, LW3/d;->r:[Ljava/lang/Class;

    iput-object p2, p0, LW3/d;->r:[Ljava/lang/Class;

    .line 78
    iget-object p2, p1, LW3/d;->n:LS3/h;

    iput-object p2, p0, LW3/d;->n:LS3/h;

    .line 79
    iget-object p1, p1, LW3/d;->g:LG3/j;

    iput-object p1, p0, LW3/d;->g:LG3/j;

    return-void
.end method

.method public constructor <init>(LW3/d;LG3/y;)V
    .locals 1

    .line 42
    invoke-direct {p0, p1}, LW3/o;-><init>(LW3/o;)V

    .line 43
    new-instance v0, LA3/m;

    invoke-virtual {p2}, LG3/y;->d()Ljava/lang/String;

    move-result-object p2

    invoke-direct {v0, p2}, LA3/m;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, LW3/d;->c:LA3/m;

    .line 44
    iget-object p2, p1, LW3/d;->d:LG3/y;

    iput-object p2, p0, LW3/d;->d:LG3/y;

    .line 45
    iget-object p2, p1, LW3/d;->h:La4/b;

    iput-object p2, p0, LW3/d;->h:La4/b;

    .line 46
    iget-object p2, p1, LW3/d;->e:LG3/j;

    iput-object p2, p0, LW3/d;->e:LG3/j;

    .line 47
    iget-object p2, p1, LW3/d;->i:LO3/h;

    iput-object p2, p0, LW3/d;->i:LO3/h;

    .line 48
    iget-object p2, p1, LW3/d;->j:Ljava/lang/reflect/Method;

    iput-object p2, p0, LW3/d;->j:Ljava/lang/reflect/Method;

    .line 49
    iget-object p2, p1, LW3/d;->k:Ljava/lang/reflect/Field;

    iput-object p2, p0, LW3/d;->k:Ljava/lang/reflect/Field;

    .line 50
    iget-object p2, p1, LW3/d;->l:LG3/o;

    iput-object p2, p0, LW3/d;->l:LG3/o;

    .line 51
    iget-object p2, p1, LW3/d;->m:LG3/o;

    iput-object p2, p0, LW3/d;->m:LG3/o;

    .line 52
    iget-object p2, p1, LW3/d;->s:Ljava/util/HashMap;

    if-eqz p2, :cond_0

    .line 53
    new-instance p2, Ljava/util/HashMap;

    iget-object v0, p1, LW3/d;->s:Ljava/util/HashMap;

    invoke-direct {p2, v0}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    iput-object p2, p0, LW3/d;->s:Ljava/util/HashMap;

    .line 54
    :cond_0
    iget-object p2, p1, LW3/d;->f:LG3/j;

    iput-object p2, p0, LW3/d;->f:LG3/j;

    .line 55
    iget-object p2, p1, LW3/d;->o:LX3/k;

    iput-object p2, p0, LW3/d;->o:LX3/k;

    .line 56
    iget-boolean p2, p1, LW3/d;->p:Z

    iput-boolean p2, p0, LW3/d;->p:Z

    .line 57
    iget-object p2, p1, LW3/d;->q:Ljava/lang/Object;

    iput-object p2, p0, LW3/d;->q:Ljava/lang/Object;

    .line 58
    iget-object p2, p1, LW3/d;->r:[Ljava/lang/Class;

    iput-object p2, p0, LW3/d;->r:[Ljava/lang/Class;

    .line 59
    iget-object p2, p1, LW3/d;->n:LS3/h;

    iput-object p2, p0, LW3/d;->n:LS3/h;

    .line 60
    iget-object p1, p1, LW3/d;->g:LG3/j;

    iput-object p1, p0, LW3/d;->g:LG3/j;

    return-void
.end method


# virtual methods
.method public A(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/d;->s:Ljava/util/HashMap;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :goto_0
    return-object p1
.end method

.method public B()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LW3/d;->j:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, LW3/d;->k:Ljava/lang/reflect/Field;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0

    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    return-object v0
.end method

.method public C()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LW3/d;->f:LG3/j;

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
    invoke-virtual {v0}, LG3/j;->g()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    return-object v0
.end method

.method public D()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/d;->f:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public E()Lcom/fasterxml/jackson/core/u;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/d;->c:LA3/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public F()LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW3/d;->l:LG3/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public G()LS3/h;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/d;->n:LS3/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public H()[Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW3/d;->r:[Ljava/lang/Class;

    .line 2
    .line 3
    return-object v0
.end method

.method public I()Z
    .locals 1

    .line 1
    iget-object v0, p0, LW3/d;->m:LG3/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public K()Z
    .locals 1

    .line 1
    iget-object v0, p0, LW3/d;->l:LG3/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public L()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public M(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LW3/d;->s:Ljava/util/HashMap;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object v0, p0, LW3/d;->s:Ljava/util/HashMap;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    iput-object v1, p0, LW3/d;->s:Ljava/util/HashMap;

    .line 19
    .line 20
    :cond_0
    move-object v1, p1

    .line 21
    :cond_1
    return-object v1
.end method

.method public N(La4/s;)LW3/d;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/d;->c:LA3/m;

    .line 2
    .line 3
    invoke-virtual {v0}, LA3/m;->getValue()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, La4/s;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, LW3/d;->c:LA3/m;

    .line 12
    .line 13
    invoke-virtual {v0}, LA3/m;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    invoke-static {p1}, LG3/y;->a(Ljava/lang/String;)LG3/y;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p0, p1}, LW3/d;->t(LG3/y;)LW3/d;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

.method public O(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/d;->s:Ljava/util/HashMap;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LW3/d;->s:Ljava/util/HashMap;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LW3/d;->s:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public P(LG3/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW3/d;->g:LG3/j;

    .line 2
    .line 3
    return-void
.end method

.method public Q(La4/s;)LW3/d;
    .locals 1

    .line 1
    new-instance v0, LX3/s;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LX3/s;-><init>(LW3/d;La4/s;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public R()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LW3/d;->p:Z

    .line 2
    .line 3
    return v0
.end method

.method public S(LG3/y;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LW3/d;->d:LG3/y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LG3/y;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    iget-object v0, p0, LW3/d;->c:LA3/m;

    .line 11
    .line 12
    invoke-virtual {v0}, LA3/m;->getValue()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1, v0}, LG3/y;->g(Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, LG3/y;->e()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    :goto_0
    return p1
.end method

.method public c()LG3/y;
    .locals 2

    .line 1
    new-instance v0, LG3/y;

    .line 2
    .line 3
    iget-object v1, p0, LW3/d;->c:LA3/m;

    .line 4
    .line 5
    invoke-virtual {v1}, LA3/m;->getValue()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, LG3/y;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public e()LO3/h;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/d;->i:LO3/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public g(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "TA;>;)TA;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW3/d;->h:La4/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-interface {v0, p1}, La4/b;->get(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :goto_0
    return-object p1
.end method

.method public getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "TA;>;)TA;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW3/d;->i:LO3/h;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0, p1}, LO3/h;->d(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :goto_0
    return-object p1
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/d;->c:LA3/m;

    .line 2
    .line 3
    invoke-virtual {v0}, LA3/m;->getValue()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getType()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/d;->e:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(LQ3/l;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, LO3/v;->isRequired()Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-interface {p1, p0}, LQ3/l;->o(LG3/d;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-interface {p1, p0}, LQ3/l;->q(LG3/d;)V

    .line 14
    .line 15
    .line 16
    :cond_1
    :goto_0
    return-void
.end method

.method public i()LG3/y;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/d;->d:LG3/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public k(LV3/v;LG3/E;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LW3/d;->D()LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LW3/d;->getType()LG3/j;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {v0}, LG3/j;->g()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    check-cast v0, Ljava/lang/reflect/Type;

    .line 17
    .line 18
    invoke-virtual {p0}, LW3/d;->F()LG3/o;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, LW3/d;->getType()LG3/j;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {p2, v1, p0}, LG3/E;->g0(LG3/j;LG3/d;)LG3/o;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    :cond_1
    invoke-virtual {p0}, LO3/v;->isRequired()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    xor-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    instance-of v3, v1, LR3/c;

    .line 39
    .line 40
    if-eqz v3, :cond_2

    .line 41
    .line 42
    check-cast v1, LR3/c;

    .line 43
    .line 44
    invoke-interface {v1, p2, v0, v2}, LR3/c;->b(LG3/E;Ljava/lang/reflect/Type;Z)LG3/m;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    invoke-static {}, LR3/a;->a()LG3/m;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    :goto_1
    invoke-virtual {p0, p1, p2}, LW3/d;->q(LV3/v;LG3/m;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public m(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW3/d;->j:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, LW3/d;->k:Ljava/lang/reflect/Field;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :goto_0
    if-nez v0, :cond_2

    .line 18
    .line 19
    iget-object p1, p0, LW3/d;->m:LG3/o;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1, v1, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->n3()V

    .line 28
    .line 29
    .line 30
    :goto_1
    return-void

    .line 31
    :cond_2
    iget-object v1, p0, LW3/d;->l:LG3/o;

    .line 32
    .line 33
    if-nez v1, :cond_4

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iget-object v2, p0, LW3/d;->o:LX3/k;

    .line 40
    .line 41
    invoke-virtual {v2, v1}, LX3/k;->n(Ljava/lang/Class;)LG3/o;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    if-nez v3, :cond_3

    .line 46
    .line 47
    invoke-virtual {p0, v2, v1, p3}, LW3/d;->r(LX3/k;Ljava/lang/Class;LG3/E;)LG3/o;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    goto :goto_2

    .line 52
    :cond_3
    move-object v1, v3

    .line 53
    :cond_4
    :goto_2
    iget-object v2, p0, LW3/d;->q:Ljava/lang/Object;

    .line 54
    .line 55
    if-eqz v2, :cond_6

    .line 56
    .line 57
    sget-object v3, LW3/d;->t:Ljava/lang/Object;

    .line 58
    .line 59
    if-ne v3, v2, :cond_5

    .line 60
    .line 61
    invoke-virtual {v1, p3, v0}, LG3/o;->isEmpty(LG3/E;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_6

    .line 66
    .line 67
    invoke-virtual {p0, p1, p2, p3}, LW3/d;->p(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_5
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-eqz v2, :cond_6

    .line 76
    .line 77
    invoke-virtual {p0, p1, p2, p3}, LW3/d;->p(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_6
    if-ne v0, p1, :cond_7

    .line 82
    .line 83
    invoke-virtual {p0, p1, p2, p3, v1}, LW3/d;->s(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LG3/o;)Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_7

    .line 88
    .line 89
    return-void

    .line 90
    :cond_7
    iget-object p1, p0, LW3/d;->n:LS3/h;

    .line 91
    .line 92
    if-nez p1, :cond_8

    .line 93
    .line 94
    invoke-virtual {v1, v0, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 95
    .line 96
    .line 97
    goto :goto_3

    .line 98
    :cond_8
    invoke-virtual {v1, v0, p2, p3, p1}, LG3/o;->serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 99
    .line 100
    .line 101
    :goto_3
    return-void
.end method

.method public n(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW3/d;->j:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, LW3/d;->k:Ljava/lang/reflect/Field;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :goto_0
    if-nez v0, :cond_2

    .line 18
    .line 19
    iget-object p1, p0, LW3/d;->m:LG3/o;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    iget-object p1, p0, LW3/d;->c:LA3/m;

    .line 24
    .line 25
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->l3(Lcom/fasterxml/jackson/core/u;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, LW3/d;->m:LG3/o;

    .line 29
    .line 30
    invoke-virtual {p1, v1, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void

    .line 34
    :cond_2
    iget-object v1, p0, LW3/d;->l:LG3/o;

    .line 35
    .line 36
    if-nez v1, :cond_4

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iget-object v2, p0, LW3/d;->o:LX3/k;

    .line 43
    .line 44
    invoke-virtual {v2, v1}, LX3/k;->n(Ljava/lang/Class;)LG3/o;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    if-nez v3, :cond_3

    .line 49
    .line 50
    invoke-virtual {p0, v2, v1, p3}, LW3/d;->r(LX3/k;Ljava/lang/Class;LG3/E;)LG3/o;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    move-object v1, v3

    .line 56
    :cond_4
    :goto_1
    iget-object v2, p0, LW3/d;->q:Ljava/lang/Object;

    .line 57
    .line 58
    if-eqz v2, :cond_6

    .line 59
    .line 60
    sget-object v3, LW3/d;->t:Ljava/lang/Object;

    .line 61
    .line 62
    if-ne v3, v2, :cond_5

    .line 63
    .line 64
    invoke-virtual {v1, p3, v0}, LG3/o;->isEmpty(LG3/E;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_6

    .line 69
    .line 70
    return-void

    .line 71
    :cond_5
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-eqz v2, :cond_6

    .line 76
    .line 77
    return-void

    .line 78
    :cond_6
    if-ne v0, p1, :cond_7

    .line 79
    .line 80
    invoke-virtual {p0, p1, p2, p3, v1}, LW3/d;->s(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LG3/o;)Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_7

    .line 85
    .line 86
    return-void

    .line 87
    :cond_7
    iget-object p1, p0, LW3/d;->c:LA3/m;

    .line 88
    .line 89
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->l3(Lcom/fasterxml/jackson/core/u;)V

    .line 90
    .line 91
    .line 92
    iget-object p1, p0, LW3/d;->n:LS3/h;

    .line 93
    .line 94
    if-nez p1, :cond_8

    .line 95
    .line 96
    invoke-virtual {v1, v0, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 97
    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_8
    invoke-virtual {v1, v0, p2, p3, p1}, LG3/o;->serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 101
    .line 102
    .line 103
    :goto_2
    return-void
.end method

.method public o(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->k()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, LW3/d;->c:LA3/m;

    .line 8
    .line 9
    invoke-virtual {p1}, LA3/m;->getValue()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->H3(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public p(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LW3/d;->m:LG3/o;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->n3()V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public q(LV3/v;LG3/m;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LW3/d;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0, p2}, LV3/v;->q2(Ljava/lang/String;LG3/m;)LG3/m;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public r(LX3/k;Ljava/lang/Class;LG3/E;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX3/k;",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/E;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW3/d;->g:LG3/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p3, v0, p2}, LG3/e;->k(LG3/j;Ljava/lang/Class;)LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p1, p2, p3, p0}, LX3/k;->g(LG3/j;LG3/E;LG3/d;)LX3/k$d;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p1, p2, p3, p0}, LX3/k;->h(Ljava/lang/Class;LG3/E;LG3/d;)LX3/k$d;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    :goto_0
    iget-object p3, p2, LX3/k$d;->b:LX3/k;

    .line 19
    .line 20
    if-eq p1, p3, :cond_1

    .line 21
    .line 22
    iput-object p3, p0, LW3/d;->o:LX3/k;

    .line 23
    .line 24
    :cond_1
    iget-object p1, p2, LX3/k$d;->a:LG3/o;

    .line 25
    .line 26
    return-object p1
.end method

.method public readResolve()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LW3/d;->i:LO3/h;

    .line 2
    .line 3
    instance-of v1, v0, LO3/f;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iput-object v2, p0, LW3/d;->j:Ljava/lang/reflect/Method;

    .line 9
    .line 10
    invoke-virtual {v0}, LO3/h;->q()Ljava/lang/reflect/Member;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/reflect/Field;

    .line 15
    .line 16
    iput-object v0, p0, LW3/d;->k:Ljava/lang/reflect/Field;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    instance-of v1, v0, LO3/i;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, LO3/h;->q()Ljava/lang/reflect/Member;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/lang/reflect/Method;

    .line 28
    .line 29
    iput-object v0, p0, LW3/d;->j:Ljava/lang/reflect/Method;

    .line 30
    .line 31
    iput-object v2, p0, LW3/d;->k:Ljava/lang/reflect/Field;

    .line 32
    .line 33
    :cond_1
    :goto_0
    iget-object v0, p0, LW3/d;->l:LG3/o;

    .line 34
    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    invoke-static {}, LX3/k;->c()LX3/k;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iput-object v0, p0, LW3/d;->o:LX3/k;

    .line 42
    .line 43
    :cond_2
    return-object p0
.end method

.method public s(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LG3/o;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/fasterxml/jackson/core/i;",
            "LG3/E;",
            "LG3/o<",
            "*>;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    sget-object p1, LG3/D;->f:LG3/D;

    .line 2
    .line 3
    invoke-virtual {p3, p1}, LG3/E;->y0(LG3/D;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p4}, LG3/o;->usesObjectId()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    instance-of p1, p4, LY3/d;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, LW3/d;->getType()LG3/j;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-string p2, "Direct self-reference leading to cycle"

    .line 24
    .line 25
    invoke-virtual {p3, p1, p2}, LG3/E;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    return p1
.end method

.method public t(LG3/y;)LW3/d;
    .locals 1

    .line 1
    new-instance v0, LW3/d;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LW3/d;-><init>(LW3/d;LG3/y;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const/16 v1, 0x28

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 6
    .line 7
    .line 8
    const-string v1, "property \'"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, LW3/d;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, "\' ("

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, LW3/d;->j:Ljava/lang/reflect/Method;

    .line 26
    .line 27
    const-string v2, "#"

    .line 28
    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    const-string v1, "via method "

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, LW3/d;->j:Ljava/lang/reflect/Method;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/reflect/Method;->getDeclaringClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, LW3/d;->j:Ljava/lang/reflect/Method;

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    iget-object v1, p0, LW3/d;->k:Ljava/lang/reflect/Field;

    .line 63
    .line 64
    if-eqz v1, :cond_1

    .line 65
    .line 66
    const-string v1, "field \""

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    iget-object v1, p0, LW3/d;->k:Ljava/lang/reflect/Field;

    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/reflect/Field;->getDeclaringClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    iget-object v1, p0, LW3/d;->k:Ljava/lang/reflect/Field;

    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_1
    const-string v1, "virtual"

    .line 98
    .line 99
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    :goto_0
    iget-object v1, p0, LW3/d;->l:LG3/o;

    .line 103
    .line 104
    if-nez v1, :cond_2

    .line 105
    .line 106
    const-string v1, ", no static serializer"

    .line 107
    .line 108
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    .line 116
    .line 117
    const-string v2, ", static serializer of type "

    .line 118
    .line 119
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    iget-object v2, p0, LW3/d;->l:LG3/o;

    .line 123
    .line 124
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    :goto_1
    const/16 v1, 0x29

    .line 143
    .line 144
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    return-object v0
.end method

.method public u(LG3/o;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW3/d;->m:LG3/o;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-ne v0, p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    iget-object v1, p0, LW3/d;->m:LG3/o;

    .line 11
    .line 12
    invoke-static {v1}, La4/h;->h(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {p1}, La4/h;->h(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 v2, 0x2

    .line 21
    new-array v2, v2, [Ljava/lang/Object;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    aput-object v1, v2, v3

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    aput-object p1, v2, v1

    .line 28
    .line 29
    const-string p1, "Cannot override _nullSerializer: had a %s, trying to set to %s"

    .line 30
    .line 31
    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v0

    .line 39
    :cond_1
    :goto_0
    iput-object p1, p0, LW3/d;->m:LG3/o;

    .line 40
    .line 41
    return-void
.end method

.method public v(LG3/o;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW3/d;->l:LG3/o;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-ne v0, p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    iget-object v1, p0, LW3/d;->l:LG3/o;

    .line 11
    .line 12
    invoke-static {v1}, La4/h;->h(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {p1}, La4/h;->h(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 v2, 0x2

    .line 21
    new-array v2, v2, [Ljava/lang/Object;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    aput-object v1, v2, v3

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    aput-object p1, v2, v1

    .line 28
    .line 29
    const-string p1, "Cannot override _serializer: had a %s, trying to set to %s"

    .line 30
    .line 31
    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v0

    .line 39
    :cond_1
    :goto_0
    iput-object p1, p0, LW3/d;->l:LG3/o;

    .line 40
    .line 41
    return-void
.end method

.method public w(LS3/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW3/d;->n:LS3/h;

    .line 2
    .line 3
    return-void
.end method

.method public x(LG3/C;)V
    .locals 2

    .line 1
    iget-object v0, p0, LW3/d;->i:LO3/h;

    .line 2
    .line 3
    sget-object v1, LG3/q;->p:LG3/q;

    .line 4
    .line 5
    invoke-virtual {p1, v1}, LI3/i;->T(LG3/q;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, LO3/h;->m(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final y(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW3/d;->j:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LW3/d;->k:Ljava/lang/reflect/Field;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    :goto_0
    return-object p1
.end method

.method public z()Ljava/lang/reflect/Type;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LW3/d;->j:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getGenericReturnType()Ljava/lang/reflect/Type;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, LW3/d;->k:Ljava/lang/reflect/Field;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/reflect/Field;->getGenericType()Ljava/lang/reflect/Type;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0

    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    return-object v0
.end method
