.class public LI2/g;
.super LI2/f;
.source "SourceFile"

# interfaces
.implements LI2/d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<ModelType:",
        "Ljava/lang/Object;",
        ">",
        "LI2/f<",
        "TModelType;>;",
        "LI2/d;"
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

.field public final I:LT2/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/l<",
            "TModelType;",
            "Landroid/os/ParcelFileDescriptor;",
            ">;"
        }
    .end annotation
.end field

.field public final K:LI2/q$e;


# direct methods
.method public constructor <init>(Ljava/lang/Class;LT2/l;LT2/l;Landroid/content/Context;LI2/l;Le3/m;Le3/g;LI2/q$e;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TModelType;>;",
            "LT2/l<",
            "TModelType;",
            "Ljava/io/InputStream;",
            ">;",
            "LT2/l<",
            "TModelType;",
            "Landroid/os/ParcelFileDescriptor;",
            ">;",
            "Landroid/content/Context;",
            "LI2/l;",
            "Le3/m;",
            "Le3/g;",
            "LI2/q$e;",
            ")V"
        }
    .end annotation

    .line 1
    move-object v7, p0

    .line 2
    const-class v4, LZ2/b;

    .line 3
    .line 4
    const/4 v5, 0x0

    .line 5
    const-class v3, Lc3/a;

    .line 6
    .line 7
    move-object v0, p5

    .line 8
    move-object v1, p2

    .line 9
    move-object v2, p3

    .line 10
    invoke-static/range {v0 .. v5}, LI2/g;->M0(LI2/l;LT2/l;LT2/l;Ljava/lang/Class;Ljava/lang/Class;Ld3/f;)Lg3/e;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    move-object v0, p0

    .line 15
    move-object v1, p4

    .line 16
    move-object v2, p1

    .line 17
    move-object v4, p5

    .line 18
    move-object v5, p6

    .line 19
    move-object v6, p7

    .line 20
    invoke-direct/range {v0 .. v6}, LI2/f;-><init>(Landroid/content/Context;Ljava/lang/Class;Lg3/f;LI2/l;Le3/m;Le3/g;)V

    .line 21
    .line 22
    .line 23
    move-object v0, p2

    .line 24
    iput-object v0, v7, LI2/g;->H:LT2/l;

    .line 25
    .line 26
    move-object v0, p3

    .line 27
    iput-object v0, v7, LI2/g;->I:LT2/l;

    .line 28
    .line 29
    move-object/from16 v0, p8

    .line 30
    .line 31
    iput-object v0, v7, LI2/g;->K:LI2/q$e;

    .line 32
    .line 33
    return-void
.end method

.method public static M0(LI2/l;LT2/l;LT2/l;Ljava/lang/Class;Ljava/lang/Class;Ld3/f;)Lg3/e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A:",
            "Ljava/lang/Object;",
            "Z:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "LI2/l;",
            "LT2/l<",
            "TA;",
            "Ljava/io/InputStream;",
            ">;",
            "LT2/l<",
            "TA;",
            "Landroid/os/ParcelFileDescriptor;",
            ">;",
            "Ljava/lang/Class<",
            "TZ;>;",
            "Ljava/lang/Class<",
            "TR;>;",
            "Ld3/f<",
            "TZ;TR;>;)",
            "Lg3/e<",
            "TA;",
            "LT2/g;",
            "TZ;TR;>;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    if-nez p5, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0, p3, p4}, LI2/l;->i(Ljava/lang/Class;Ljava/lang/Class;)Ld3/f;

    .line 10
    .line 11
    .line 12
    move-result-object p5

    .line 13
    :cond_1
    const-class p4, LT2/g;

    .line 14
    .line 15
    invoke-virtual {p0, p4, p3}, LI2/l;->a(Ljava/lang/Class;Ljava/lang/Class;)Lg3/b;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    new-instance p3, LT2/f;

    .line 20
    .line 21
    invoke-direct {p3, p1, p2}, LT2/f;-><init>(LT2/l;LT2/l;)V

    .line 22
    .line 23
    .line 24
    new-instance p1, Lg3/e;

    .line 25
    .line 26
    invoke-direct {p1, p3, p5, p0}, Lg3/e;-><init>(LT2/l;Ld3/f;Lg3/b;)V

    .line 27
    .line 28
    .line 29
    return-object p1
.end method


# virtual methods
.method public K0()LI2/c;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/c<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/g;->K:LI2/q$e;

    .line 2
    .line 3
    new-instance v1, LI2/c;

    .line 4
    .line 5
    iget-object v2, p0, LI2/g;->H:LT2/l;

    .line 6
    .line 7
    iget-object v3, p0, LI2/g;->I:LT2/l;

    .line 8
    .line 9
    invoke-direct {v1, p0, v2, v3, v0}, LI2/c;-><init>(LI2/h;LT2/l;LT2/l;LI2/q$e;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, LI2/q$e;->a(LI2/h;)LI2/h;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, LI2/c;

    .line 17
    .line 18
    return-object v0
.end method

.method public L0()LI2/k;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/k<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/g;->K:LI2/q$e;

    .line 2
    .line 3
    new-instance v1, LI2/k;

    .line 4
    .line 5
    iget-object v2, p0, LI2/g;->H:LT2/l;

    .line 6
    .line 7
    invoke-direct {v1, p0, v2, v0}, LI2/k;-><init>(LI2/h;LT2/l;LI2/q$e;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, LI2/q$e;->a(LI2/h;)LI2/h;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, LI2/k;

    .line 15
    .line 16
    return-object v0
.end method

.method public final N0()LI2/i;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/i<",
            "TModelType;",
            "Ljava/io/InputStream;",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v7, p0, LI2/g;->K:LI2/q$e;

    .line 2
    .line 3
    new-instance v8, LI2/i;

    .line 4
    .line 5
    iget-object v3, p0, LI2/g;->H:LT2/l;

    .line 6
    .line 7
    const-class v4, Ljava/io/InputStream;

    .line 8
    .line 9
    const-class v5, Ljava/io/File;

    .line 10
    .line 11
    const-class v1, Ljava/io/File;

    .line 12
    .line 13
    move-object v0, v8

    .line 14
    move-object v2, p0

    .line 15
    move-object v6, v7

    .line 16
    invoke-direct/range {v0 .. v6}, LI2/i;-><init>(Ljava/lang/Class;LI2/h;LT2/l;Ljava/lang/Class;Ljava/lang/Class;LI2/q$e;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v7, v8}, LI2/q$e;->a(LI2/h;)LI2/h;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, LI2/i;

    .line 24
    .line 25
    return-object v0
.end method

.method public e(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Y::",
            "Lcom/bumptech/glide/request/target/m<",
            "Ljava/io/File;",
            ">;>(TY;)TY;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI2/g;->N0()LI2/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI2/i;->e(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public f(II)Lh3/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lh3/a<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI2/g;->N0()LI2/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, LI2/i;->f(II)Lh3/a;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
