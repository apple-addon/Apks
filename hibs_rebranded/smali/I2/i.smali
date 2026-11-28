.class public LI2/i;
.super LI2/h;
.source "SourceFile"

# interfaces
.implements LI2/d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<ModelType:",
        "Ljava/lang/Object;",
        "DataType:",
        "Ljava/lang/Object;",
        "ResourceType:",
        "Ljava/lang/Object;",
        ">",
        "LI2/h<",
        "TModelType;TDataType;TResourceType;TResourceType;>;",
        "LI2/d;"
    }
.end annotation


# instance fields
.field public final H:LT2/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/l<",
            "TModelType;TDataType;>;"
        }
    .end annotation
.end field

.field public final I:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TDataType;>;"
        }
    .end annotation
.end field

.field public final K:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TResourceType;>;"
        }
    .end annotation
.end field

.field public final L:LI2/q$e;


# direct methods
.method public constructor <init>(Landroid/content/Context;LI2/l;Ljava/lang/Class;LT2/l;Ljava/lang/Class;Ljava/lang/Class;Le3/m;Le3/g;LI2/q$e;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LI2/l;",
            "Ljava/lang/Class<",
            "TModelType;>;",
            "LT2/l<",
            "TModelType;TDataType;>;",
            "Ljava/lang/Class<",
            "TDataType;>;",
            "Ljava/lang/Class<",
            "TResourceType;>;",
            "Le3/m;",
            "Le3/g;",
            "LI2/q$e;",
            ")V"
        }
    .end annotation

    .line 1
    move-object v8, p0

    move-object/from16 v9, p4

    move-object/from16 v10, p5

    move-object/from16 v11, p6

    .line 2
    invoke-static {}, Ld3/h;->b()Ld3/f;

    move-result-object v0

    move-object v5, p2

    invoke-static {p2, v9, v10, v11, v0}, LI2/i;->Z(LI2/l;LT2/l;Ljava/lang/Class;Ljava/lang/Class;Ld3/f;)Lg3/f;

    move-result-object v3

    move-object v0, p0

    move-object v1, p1

    move-object v2, p3

    move-object/from16 v4, p6

    move-object/from16 v6, p7

    move-object/from16 v7, p8

    invoke-direct/range {v0 .. v7}, LI2/h;-><init>(Landroid/content/Context;Ljava/lang/Class;Lg3/f;Ljava/lang/Class;LI2/l;Le3/m;Le3/g;)V

    .line 3
    iput-object v9, v8, LI2/i;->H:LT2/l;

    .line 4
    iput-object v10, v8, LI2/i;->I:Ljava/lang/Class;

    .line 5
    iput-object v11, v8, LI2/i;->K:Ljava/lang/Class;

    move-object/from16 v0, p9

    .line 6
    iput-object v0, v8, LI2/i;->L:LI2/q$e;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;LI2/h;LT2/l;Ljava/lang/Class;Ljava/lang/Class;LI2/q$e;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TResourceType;>;",
            "LI2/h<",
            "TModelType;***>;",
            "LT2/l<",
            "TModelType;TDataType;>;",
            "Ljava/lang/Class<",
            "TDataType;>;",
            "Ljava/lang/Class<",
            "TResourceType;>;",
            "LI2/q$e;",
            ")V"
        }
    .end annotation

    .line 7
    iget-object v0, p2, LI2/h;->c:LI2/l;

    invoke-static {}, Ld3/h;->b()Ld3/f;

    move-result-object v1

    invoke-static {v0, p3, p4, p5, v1}, LI2/i;->Z(LI2/l;LT2/l;Ljava/lang/Class;Ljava/lang/Class;Ld3/f;)Lg3/f;

    move-result-object v0

    invoke-direct {p0, v0, p1, p2}, LI2/h;-><init>(Lg3/f;Ljava/lang/Class;LI2/h;)V

    .line 8
    iput-object p3, p0, LI2/i;->H:LT2/l;

    .line 9
    iput-object p4, p0, LI2/i;->I:Ljava/lang/Class;

    .line 10
    iput-object p5, p0, LI2/i;->K:Ljava/lang/Class;

    .line 11
    iput-object p6, p0, LI2/i;->L:LI2/q$e;

    return-void
.end method

.method public static Z(LI2/l;LT2/l;Ljava/lang/Class;Ljava/lang/Class;Ld3/f;)Lg3/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A:",
            "Ljava/lang/Object;",
            "T:",
            "Ljava/lang/Object;",
            "Z:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "LI2/l;",
            "LT2/l<",
            "TA;TT;>;",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/Class<",
            "TZ;>;",
            "Ld3/f<",
            "TZ;TR;>;)",
            "Lg3/f<",
            "TA;TT;TZ;TR;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2, p3}, LI2/l;->a(Ljava/lang/Class;Ljava/lang/Class;)Lg3/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance p2, Lg3/e;

    .line 6
    .line 7
    invoke-direct {p2, p1, p4, p0}, Lg3/e;-><init>(LT2/l;Ld3/f;Lg3/b;)V

    .line 8
    .line 9
    .line 10
    return-object p2
.end method


# virtual methods
.method public final a0()LI2/h;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/h<",
            "TModelType;TDataType;",
            "Ljava/io/File;",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Ld3/h;->b()Ld3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LI2/h;->c:LI2/l;

    .line 6
    .line 7
    iget-object v2, p0, LI2/i;->I:Ljava/lang/Class;

    .line 8
    .line 9
    const-class v3, Ljava/io/File;

    .line 10
    .line 11
    invoke-virtual {v1, v2, v3}, LI2/l;->a(Ljava/lang/Class;Ljava/lang/Class;)Lg3/b;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Lg3/e;

    .line 16
    .line 17
    iget-object v4, p0, LI2/i;->H:LT2/l;

    .line 18
    .line 19
    invoke-direct {v2, v4, v0, v1}, Lg3/e;-><init>(LT2/l;Ld3/f;Lg3/b;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, LI2/i;->L:LI2/q$e;

    .line 23
    .line 24
    new-instance v1, LI2/h;

    .line 25
    .line 26
    invoke-direct {v1, v2, v3, p0}, LI2/h;-><init>(Lg3/f;Ljava/lang/Class;LI2/h;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, LI2/q$e;->a(LI2/h;)LI2/h;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sget-object v1, LI2/p;->d:LI2/p;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, LI2/h;->P(LI2/p;)LI2/h;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sget-object v1, LO2/c;->e:LO2/c;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, LI2/h;->u(LO2/c;)LI2/h;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const/4 v1, 0x1

    .line 46
    invoke-virtual {v0, v1}, LI2/h;->S(Z)LI2/h;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    return-object v0
.end method

.method public b0(Ld3/f;Ljava/lang/Class;)LI2/h;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TranscodeType:",
            "Ljava/lang/Object;",
            ">(",
            "Ld3/f<",
            "TResourceType;TTranscodeType;>;",
            "Ljava/lang/Class<",
            "TTranscodeType;>;)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/h;->c:LI2/l;

    .line 2
    .line 3
    iget-object v1, p0, LI2/i;->H:LT2/l;

    .line 4
    .line 5
    iget-object v2, p0, LI2/i;->I:Ljava/lang/Class;

    .line 6
    .line 7
    iget-object v3, p0, LI2/i;->K:Ljava/lang/Class;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3, p1}, LI2/i;->Z(LI2/l;LT2/l;Ljava/lang/Class;Ljava/lang/Class;Ld3/f;)Lg3/f;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object v0, p0, LI2/i;->L:LI2/q$e;

    .line 14
    .line 15
    new-instance v1, LI2/h;

    .line 16
    .line 17
    invoke-direct {v1, p1, p2, p0}, LI2/h;-><init>(Lg3/f;Ljava/lang/Class;LI2/h;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, LI2/q$e;->a(LI2/h;)LI2/h;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1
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
    invoke-virtual {p0}, LI2/i;->a0()LI2/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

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
    invoke-virtual {p0}, LI2/i;->a0()LI2/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, LI2/h;->G(II)Lh3/a;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
