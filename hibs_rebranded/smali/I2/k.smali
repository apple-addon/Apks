.class public LI2/k;
.super LI2/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<ModelType:",
        "Ljava/lang/Object;",
        ">",
        "LI2/j<",
        "TModelType;>;"
    }
.end annotation


# instance fields
.field public final H:LT2/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/l<",
            "TModelType;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation
.end field

.field public final I:LI2/q$e;


# direct methods
.method public constructor <init>(LI2/h;LT2/l;LI2/q$e;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/h<",
            "TModelType;***>;",
            "LT2/l<",
            "TModelType;",
            "Ljava/io/InputStream;",
            ">;",
            "LI2/q$e;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p1, LI2/h;->c:LI2/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-class v2, Lb3/b;

    .line 5
    .line 6
    invoke-static {v0, p2, v2, v1}, LI2/k;->L0(LI2/l;LT2/l;Ljava/lang/Class;Ld3/f;)Lg3/e;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-direct {p0, v0, v2, p1}, LI2/j;-><init>(Lg3/f;Ljava/lang/Class;LI2/h;)V

    .line 11
    .line 12
    .line 13
    iput-object p2, p0, LI2/k;->H:LT2/l;

    .line 14
    .line 15
    iput-object p3, p0, LI2/k;->I:LI2/q$e;

    .line 16
    .line 17
    invoke-virtual {p0}, LI2/j;->f0()LI2/j;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static L0(LI2/l;LT2/l;Ljava/lang/Class;Ld3/f;)Lg3/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "LI2/l;",
            "LT2/l<",
            "TA;",
            "Ljava/io/InputStream;",
            ">;",
            "Ljava/lang/Class<",
            "TR;>;",
            "Ld3/f<",
            "Lb3/b;",
            "TR;>;)",
            "Lg3/e<",
            "TA;",
            "Ljava/io/InputStream;",
            "Lb3/b;",
            "TR;>;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    const-class v0, Lb3/b;

    .line 6
    .line 7
    if-nez p3, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0, v0, p2}, LI2/l;->i(Ljava/lang/Class;Ljava/lang/Class;)Ld3/f;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    :cond_1
    const-class p2, Ljava/io/InputStream;

    .line 14
    .line 15
    invoke-virtual {p0, p2, v0}, LI2/l;->a(Ljava/lang/Class;Ljava/lang/Class;)Lg3/b;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    new-instance p2, Lg3/e;

    .line 20
    .line 21
    invoke-direct {p2, p1, p3, p0}, Lg3/e;-><init>(LT2/l;Ld3/f;Lg3/b;)V

    .line 22
    .line 23
    .line 24
    return-object p2
.end method


# virtual methods
.method public M0()LI2/h;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/h<",
            "TModelType;",
            "Ljava/io/InputStream;",
            "Lb3/b;",
            "[B>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ld3/d;

    .line 2
    .line 3
    invoke-direct {v0}, Ld3/d;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, [B

    .line 7
    .line 8
    invoke-virtual {p0, v0, v1}, LI2/k;->N0(Ld3/f;Ljava/lang/Class;)LI2/h;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public N0(Ld3/f;Ljava/lang/Class;)LI2/h;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ld3/f<",
            "Lb3/b;",
            "TR;>;",
            "Ljava/lang/Class<",
            "TR;>;)",
            "LI2/h<",
            "TModelType;",
            "Ljava/io/InputStream;",
            "Lb3/b;",
            "TR;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/h;->c:LI2/l;

    .line 2
    .line 3
    iget-object v1, p0, LI2/k;->H:LT2/l;

    .line 4
    .line 5
    invoke-static {v0, v1, p2, p1}, LI2/k;->L0(LI2/l;LT2/l;Ljava/lang/Class;Ld3/f;)Lg3/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, LI2/k;->I:LI2/q$e;

    .line 10
    .line 11
    new-instance v1, LI2/h;

    .line 12
    .line 13
    invoke-direct {v1, p1, p2, p0}, LI2/h;-><init>(Lg3/f;Ljava/lang/Class;LI2/h;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, LI2/q$e;->a(LI2/h;)LI2/h;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
