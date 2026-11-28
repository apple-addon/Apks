.class public LI2/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<ModelType:",
        "Ljava/lang/Object;",
        "DataType:",
        "Ljava/lang/Object;",
        "ResourceType:",
        "Ljava/lang/Object;",
        "TranscodeType:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/lang/Cloneable;"
    }
.end annotation


# instance fields
.field public C:Z

.field public D:Landroid/graphics/drawable/Drawable;

.field public E:I

.field public final a:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TModelType;>;"
        }
    .end annotation
.end field

.field public final b:Landroid/content/Context;

.field public final c:LI2/l;

.field public final d:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TTranscodeType;>;"
        }
    .end annotation
.end field

.field public final e:Le3/m;

.field public final f:Le3/g;

.field public g:Lg3/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg3/a<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation
.end field

.field public h:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TModelType;"
        }
    .end annotation
.end field

.field public i:LM2/c;

.field public j:Z

.field public k:I

.field public l:I

.field public m:Lh3/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh3/f<",
            "-TModelType;TTranscodeType;>;"
        }
    .end annotation
.end field

.field public n:Ljava/lang/Float;

.field public o:LI2/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI2/h<",
            "***TTranscodeType;>;"
        }
    .end annotation
.end field

.field public p:Ljava/lang/Float;

.field public q:Landroid/graphics/drawable/Drawable;

.field public r:Landroid/graphics/drawable/Drawable;

.field public s:LI2/p;

.field public t:Z

.field public u:Li3/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li3/d<",
            "TTranscodeType;>;"
        }
    .end annotation
.end field

.field public v:I

.field public w:I

.field public x:LO2/c;

.field public y:LM2/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/g<",
            "TResourceType;>;"
        }
    .end annotation
.end field

.field public z:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/Class;Lg3/f;Ljava/lang/Class;LI2/l;Le3/m;Le3/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/Class<",
            "TModelType;>;",
            "Lg3/f<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;",
            "Ljava/lang/Class<",
            "TTranscodeType;>;",
            "LI2/l;",
            "Le3/m;",
            "Le3/g;",
            ")V"
        }
    .end annotation

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    invoke-static {}, Lj3/b;->b()Lj3/b;

    move-result-object v0

    iput-object v0, p0, LI2/h;->i:LM2/c;

    const/high16 v0, 0x3f800000    # 1.0f

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    iput-object v0, p0, LI2/h;->p:Ljava/lang/Float;

    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, LI2/h;->s:LI2/p;

    const/4 v1, 0x1

    .line 11
    iput-boolean v1, p0, LI2/h;->t:Z

    .line 12
    invoke-static {}, Li3/e;->d()Li3/d;

    move-result-object v1

    iput-object v1, p0, LI2/h;->u:Li3/d;

    const/4 v1, -0x1

    .line 13
    iput v1, p0, LI2/h;->v:I

    .line 14
    iput v1, p0, LI2/h;->w:I

    .line 15
    sget-object v1, LO2/c;->f:LO2/c;

    iput-object v1, p0, LI2/h;->x:LO2/c;

    .line 16
    invoke-static {}, LW2/e;->a()LW2/e;

    move-result-object v1

    iput-object v1, p0, LI2/h;->y:LM2/g;

    .line 17
    iput-object p1, p0, LI2/h;->b:Landroid/content/Context;

    .line 18
    iput-object p2, p0, LI2/h;->a:Ljava/lang/Class;

    .line 19
    iput-object p4, p0, LI2/h;->d:Ljava/lang/Class;

    .line 20
    iput-object p5, p0, LI2/h;->c:LI2/l;

    .line 21
    iput-object p6, p0, LI2/h;->e:Le3/m;

    .line 22
    iput-object p7, p0, LI2/h;->f:Le3/g;

    if-eqz p3, :cond_0

    .line 23
    new-instance v0, Lg3/a;

    invoke-direct {v0, p3}, Lg3/a;-><init>(Lg3/f;)V

    :cond_0
    iput-object v0, p0, LI2/h;->g:Lg3/a;

    if-eqz p1, :cond_3

    if-eqz p2, :cond_2

    if-eqz p3, :cond_1

    goto :goto_0

    .line 24
    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "LoadProvider must not be null"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    :goto_0
    return-void

    .line 25
    :cond_3
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "Context can\'t be null"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Lg3/f;Ljava/lang/Class;LI2/h;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg3/f<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;",
            "Ljava/lang/Class<",
            "TTranscodeType;>;",
            "LI2/h<",
            "TModelType;***>;)V"
        }
    .end annotation

    .line 1
    iget-object v1, p3, LI2/h;->b:Landroid/content/Context;

    iget-object v2, p3, LI2/h;->a:Ljava/lang/Class;

    iget-object v5, p3, LI2/h;->c:LI2/l;

    iget-object v6, p3, LI2/h;->e:Le3/m;

    iget-object v7, p3, LI2/h;->f:Le3/g;

    move-object v0, p0

    move-object v3, p1

    move-object v4, p2

    invoke-direct/range {v0 .. v7}, LI2/h;-><init>(Landroid/content/Context;Ljava/lang/Class;Lg3/f;Ljava/lang/Class;LI2/l;Le3/m;Le3/g;)V

    .line 2
    iget-object p1, p3, LI2/h;->h:Ljava/lang/Object;

    iput-object p1, p0, LI2/h;->h:Ljava/lang/Object;

    .line 3
    iget-boolean p1, p3, LI2/h;->j:Z

    iput-boolean p1, p0, LI2/h;->j:Z

    .line 4
    iget-object p1, p3, LI2/h;->i:LM2/c;

    iput-object p1, p0, LI2/h;->i:LM2/c;

    .line 5
    iget-object p1, p3, LI2/h;->x:LO2/c;

    iput-object p1, p0, LI2/h;->x:LO2/c;

    .line 6
    iget-boolean p1, p3, LI2/h;->t:Z

    iput-boolean p1, p0, LI2/h;->t:Z

    return-void
.end method


# virtual methods
.method public A(I)LI2/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iput p1, p0, LI2/h;->E:I

    .line 2
    .line 3
    return-object p0
.end method

.method public B(Landroid/graphics/drawable/Drawable;)LI2/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            ")",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/h;->D:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final C()LI2/p;
    .locals 2

    .line 1
    iget-object v0, p0, LI2/h;->s:LI2/p;

    .line 2
    .line 3
    sget-object v1, LI2/p;->d:LI2/p;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    sget-object v0, LI2/p;->c:LI2/p;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object v1, LI2/p;->c:LI2/p;

    .line 11
    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    sget-object v0, LI2/p;->b:LI2/p;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    sget-object v0, LI2/p;->a:LI2/p;

    .line 18
    .line 19
    :goto_0
    return-object v0
.end method

.method public E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/ImageView;",
            ")",
            "Lcom/bumptech/glide/request/target/m<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_3

    .line 5
    .line 6
    iget-boolean v0, p0, LI2/h;->z:Z

    .line 7
    .line 8
    if-nez v0, :cond_2

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/widget/ImageView;->getScaleType()Landroid/widget/ImageView$ScaleType;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    sget-object v0, LI2/h$b;->a:[I

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/widget/ImageView;->getScaleType()Landroid/widget/ImageView$ScaleType;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    aget v0, v0, v1

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    if-eq v0, v1, :cond_1

    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    if-eq v0, v1, :cond_0

    .line 33
    .line 34
    const/4 v1, 0x3

    .line 35
    if-eq v0, v1, :cond_0

    .line 36
    .line 37
    const/4 v1, 0x4

    .line 38
    if-eq v0, v1, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {p0}, LI2/h;->n()V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {p0}, LI2/h;->m()V

    .line 46
    .line 47
    .line 48
    :cond_2
    :goto_0
    iget-object v0, p0, LI2/h;->c:LI2/l;

    .line 49
    .line 50
    iget-object v1, p0, LI2/h;->d:Ljava/lang/Class;

    .line 51
    .line 52
    invoke-virtual {v0, p1, v1}, LI2/l;->d(Landroid/widget/ImageView;Ljava/lang/Class;)Lcom/bumptech/glide/request/target/m;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p0, p1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    return-object p1

    .line 61
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 62
    .line 63
    const-string v0, "You must pass in a non null View"

    .line 64
    .line 65
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p1
.end method

.method public F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Y::",
            "Lcom/bumptech/glide/request/target/m<",
            "TTranscodeType;>;>(TY;)TY;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_2

    .line 5
    .line 6
    iget-boolean v0, p0, LI2/h;->j:Z

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-interface {p1}, Lcom/bumptech/glide/request/target/m;->getRequest()Lh3/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {v0}, Lh3/c;->clear()V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, LI2/h;->e:Le3/m;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Le3/m;->e(Lh3/c;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0}, Lh3/c;->a()V

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-virtual {p0, p1}, LI2/h;->o(Lcom/bumptech/glide/request/target/m;)Lh3/c;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {p1, v0}, Lcom/bumptech/glide/request/target/m;->setRequest(Lh3/c;)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, LI2/h;->f:Le3/g;

    .line 35
    .line 36
    invoke-interface {v1, p1}, Le3/g;->a(Le3/h;)V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, LI2/h;->e:Le3/m;

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Le3/m;->h(Lh3/c;)V

    .line 42
    .line 43
    .line 44
    return-object p1

    .line 45
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 46
    .line 47
    const-string v0, "You must first set a model (try #load())"

    .line 48
    .line 49
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p1

    .line 53
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 54
    .line 55
    const-string v0, "You must pass in a non null Target"

    .line 56
    .line 57
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p1
.end method

.method public G(II)Lh3/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lh3/a<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lh3/e;

    .line 2
    .line 3
    iget-object v1, p0, LI2/h;->c:LI2/l;

    .line 4
    .line 5
    invoke-virtual {v1}, LI2/l;->x()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1, p1, p2}, Lh3/e;-><init>(Landroid/os/Handler;II)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LI2/h;->c:LI2/l;

    .line 13
    .line 14
    invoke-virtual {p1}, LI2/l;->x()Landroid/os/Handler;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    new-instance p2, LI2/h$a;

    .line 19
    .line 20
    invoke-direct {p2, p0, v0}, LI2/h$a;-><init>(LI2/h;Lh3/e;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public H(Lh3/f;)LI2/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh3/f<",
            "-TModelType;TTranscodeType;>;)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/h;->m:Lh3/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public I(Ljava/lang/Object;)LI2/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TModelType;)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/h;->h:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, LI2/h;->j:Z

    .line 5
    .line 6
    return-object p0
.end method

.method public final J(Lcom/bumptech/glide/request/target/m;FLI2/p;Lh3/d;)Lh3/c;
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/request/target/m<",
            "TTranscodeType;>;F",
            "LI2/p;",
            "Lh3/d;",
            ")",
            "Lh3/c;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    move/from16 v7, p2

    .line 6
    .line 7
    move-object/from16 v5, p3

    .line 8
    .line 9
    move-object/from16 v15, p4

    .line 10
    .line 11
    iget-object v1, v0, LI2/h;->g:Lg3/a;

    .line 12
    .line 13
    iget-object v2, v0, LI2/h;->h:Ljava/lang/Object;

    .line 14
    .line 15
    iget-object v3, v0, LI2/h;->i:LM2/c;

    .line 16
    .line 17
    iget-object v4, v0, LI2/h;->b:Landroid/content/Context;

    .line 18
    .line 19
    iget-object v8, v0, LI2/h;->q:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    iget v9, v0, LI2/h;->k:I

    .line 22
    .line 23
    iget-object v10, v0, LI2/h;->r:Landroid/graphics/drawable/Drawable;

    .line 24
    .line 25
    iget v11, v0, LI2/h;->l:I

    .line 26
    .line 27
    iget-object v12, v0, LI2/h;->D:Landroid/graphics/drawable/Drawable;

    .line 28
    .line 29
    iget v13, v0, LI2/h;->E:I

    .line 30
    .line 31
    iget-object v14, v0, LI2/h;->m:Lh3/f;

    .line 32
    .line 33
    move-object/from16 p1, v1

    .line 34
    .line 35
    iget-object v1, v0, LI2/h;->c:LI2/l;

    .line 36
    .line 37
    invoke-virtual {v1}, LI2/l;->v()LO2/d;

    .line 38
    .line 39
    .line 40
    move-result-object v16

    .line 41
    iget-object v1, v0, LI2/h;->y:LM2/g;

    .line 42
    .line 43
    move-object/from16 v17, v1

    .line 44
    .line 45
    iget-object v1, v0, LI2/h;->d:Ljava/lang/Class;

    .line 46
    .line 47
    move-object/from16 v18, v1

    .line 48
    .line 49
    iget-boolean v1, v0, LI2/h;->t:Z

    .line 50
    .line 51
    move/from16 v19, v1

    .line 52
    .line 53
    iget-object v1, v0, LI2/h;->u:Li3/d;

    .line 54
    .line 55
    move-object/from16 v20, v1

    .line 56
    .line 57
    iget v1, v0, LI2/h;->w:I

    .line 58
    .line 59
    move/from16 v21, v1

    .line 60
    .line 61
    iget v1, v0, LI2/h;->v:I

    .line 62
    .line 63
    move/from16 v22, v1

    .line 64
    .line 65
    iget-object v1, v0, LI2/h;->x:LO2/c;

    .line 66
    .line 67
    move-object/from16 v23, v1

    .line 68
    .line 69
    move-object/from16 v1, p1

    .line 70
    .line 71
    invoke-static/range {v1 .. v23}, Lh3/b;->u(Lg3/f;Ljava/lang/Object;LM2/c;Landroid/content/Context;LI2/p;Lcom/bumptech/glide/request/target/m;FLandroid/graphics/drawable/Drawable;ILandroid/graphics/drawable/Drawable;ILandroid/graphics/drawable/Drawable;ILh3/f;Lh3/d;LO2/d;LM2/g;Ljava/lang/Class;ZLi3/d;IILO2/c;)Lh3/b;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    return-object v1
.end method

.method public K(II)LI2/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, Lk3/i;->m(II)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, LI2/h;->w:I

    .line 8
    .line 9
    iput p2, p0, LI2/h;->v:I

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    const-string p2, "Width and height must be Target#SIZE_ORIGINAL or > 0"

    .line 15
    .line 16
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1
.end method

.method public L(I)LI2/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iput p1, p0, LI2/h;->k:I

    .line 2
    .line 3
    return-object p0
.end method

.method public M(Landroid/graphics/drawable/Drawable;)LI2/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            ")",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/h;->q:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public N()Lcom/bumptech/glide/request/target/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/bumptech/glide/request/target/m<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    invoke-virtual {p0, v0, v0}, LI2/h;->O(II)Lcom/bumptech/glide/request/target/m;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public O(II)Lcom/bumptech/glide/request/target/m;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lcom/bumptech/glide/request/target/m<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, Lcom/bumptech/glide/request/target/i;->a(II)Lcom/bumptech/glide/request/target/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public P(LI2/p;)LI2/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/p;",
            ")",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/h;->s:LI2/p;

    .line 2
    .line 3
    return-object p0
.end method

.method public Q(LM2/c;)LI2/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/c;",
            ")",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, LI2/h;->i:LM2/c;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 7
    .line 8
    const-string v0, "Signature must not be null"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public R(F)LI2/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p1, v0

    .line 3
    .line 4
    if-ltz v0, :cond_0

    .line 5
    .line 6
    const/high16 v0, 0x3f800000    # 1.0f

    .line 7
    .line 8
    cmpl-float v0, p1, v0

    .line 9
    .line 10
    if-gtz v0, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, LI2/h;->p:Ljava/lang/Float;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 20
    .line 21
    const-string v0, "sizeMultiplier must be between 0 and 1"

    .line 22
    .line 23
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p1
.end method

.method public S(Z)LI2/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    xor-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    iput-boolean p1, p0, LI2/h;->t:Z

    .line 4
    .line 5
    return-object p0
.end method

.method public T(LM2/b;)LI2/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/b<",
            "TDataType;>;)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/h;->g:Lg3/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lg3/a;->k(LM2/b;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-object p0
.end method

.method public U(F)LI2/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p1, v0

    .line 3
    .line 4
    if-ltz v0, :cond_0

    .line 5
    .line 6
    const/high16 v0, 0x3f800000    # 1.0f

    .line 7
    .line 8
    cmpl-float v0, p1, v0

    .line 9
    .line 10
    if-gtz v0, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, LI2/h;->n:Ljava/lang/Float;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 20
    .line 21
    const-string v0, "sizeMultiplier must be between 0 and 1"

    .line 22
    .line 23
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p1
.end method

.method public V(LI2/h;)LI2/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/h<",
            "***TTranscodeType;>;)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iput-object p1, p0, LI2/h;->o:LI2/h;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string v0, "You cannot set a request as a thumbnail for itself. Consider using clone() on the request you are passing to thumbnail()"

    .line 13
    .line 14
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1
.end method

.method public W(Ld3/f;)LI2/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld3/f<",
            "TResourceType;TTranscodeType;>;)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/h;->g:Lg3/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lg3/a;->l(Ld3/f;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-object p0
.end method

.method public varargs Y([LM2/g;)LI2/h;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LM2/g<",
            "TResourceType;>;)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LI2/h;->z:Z

    .line 3
    .line 4
    array-length v1, p1

    .line 5
    if-ne v1, v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    aget-object p1, p1, v0

    .line 9
    .line 10
    iput-object p1, p0, LI2/h;->y:LM2/g;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v0, LM2/d;

    .line 14
    .line 15
    invoke-direct {v0, p1}, LM2/d;-><init>([LM2/g;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, LI2/h;->y:LM2/g;

    .line 19
    .line 20
    :goto_0
    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI2/h;->s()LI2/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public i(I)LI2/h;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Li3/g;

    .line 2
    .line 3
    iget-object v1, p0, LI2/h;->b:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1}, Li3/g;-><init>(Landroid/content/Context;I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, LI2/h;->k(Li3/d;)LI2/h;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public j(Landroid/view/animation/Animation;)LI2/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/animation/Animation;",
            ")",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, Li3/g;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Li3/g;-><init>(Landroid/view/animation/Animation;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LI2/h;->k(Li3/d;)LI2/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public k(Li3/d;)LI2/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li3/d<",
            "TTranscodeType;>;)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, LI2/h;->u:Li3/d;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 7
    .line 8
    const-string v0, "Animation factory must not be null!"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public l(Li3/h$a;)LI2/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li3/h$a;",
            ")",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Li3/i;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Li3/i;-><init>(Li3/h$a;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LI2/h;->k(Li3/d;)LI2/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public m()V
    .locals 0

    .line 1
    return-void
.end method

.method public n()V
    .locals 0

    .line 1
    return-void
.end method

.method public final o(Lcom/bumptech/glide/request/target/m;)Lh3/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/request/target/m<",
            "TTranscodeType;>;)",
            "Lh3/c;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/h;->s:LI2/p;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LI2/p;->c:LI2/p;

    .line 6
    .line 7
    iput-object v0, p0, LI2/h;->s:LI2/p;

    .line 8
    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p0, p1, v0}, LI2/h;->q(Lcom/bumptech/glide/request/target/m;Lh3/h;)Lh3/c;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final q(Lcom/bumptech/glide/request/target/m;Lh3/h;)Lh3/c;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/request/target/m<",
            "TTranscodeType;>;",
            "Lh3/h;",
            ")",
            "Lh3/c;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/h;->o:LI2/h;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    iget-boolean v1, p0, LI2/h;->C:Z

    .line 6
    .line 7
    if-nez v1, :cond_3

    .line 8
    .line 9
    iget-object v0, v0, LI2/h;->u:Li3/d;

    .line 10
    .line 11
    invoke-static {}, Li3/e;->d()Li3/d;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, LI2/h;->o:LI2/h;

    .line 22
    .line 23
    iget-object v1, p0, LI2/h;->u:Li3/d;

    .line 24
    .line 25
    iput-object v1, v0, LI2/h;->u:Li3/d;

    .line 26
    .line 27
    :cond_0
    iget-object v0, p0, LI2/h;->o:LI2/h;

    .line 28
    .line 29
    iget-object v1, v0, LI2/h;->s:LI2/p;

    .line 30
    .line 31
    if-nez v1, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, LI2/h;->C()LI2/p;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iput-object v1, v0, LI2/h;->s:LI2/p;

    .line 38
    .line 39
    :cond_1
    iget v0, p0, LI2/h;->w:I

    .line 40
    .line 41
    iget v1, p0, LI2/h;->v:I

    .line 42
    .line 43
    invoke-static {v0, v1}, Lk3/i;->m(II)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    iget-object v0, p0, LI2/h;->o:LI2/h;

    .line 50
    .line 51
    iget v1, v0, LI2/h;->w:I

    .line 52
    .line 53
    iget v0, v0, LI2/h;->v:I

    .line 54
    .line 55
    invoke-static {v1, v0}, Lk3/i;->m(II)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-nez v0, :cond_2

    .line 60
    .line 61
    iget-object v0, p0, LI2/h;->o:LI2/h;

    .line 62
    .line 63
    iget v1, p0, LI2/h;->w:I

    .line 64
    .line 65
    iget v2, p0, LI2/h;->v:I

    .line 66
    .line 67
    invoke-virtual {v0, v1, v2}, LI2/h;->K(II)LI2/h;

    .line 68
    .line 69
    .line 70
    :cond_2
    new-instance v0, Lh3/h;

    .line 71
    .line 72
    invoke-direct {v0, p2}, Lh3/h;-><init>(Lh3/d;)V

    .line 73
    .line 74
    .line 75
    iget-object p2, p0, LI2/h;->p:Ljava/lang/Float;

    .line 76
    .line 77
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    iget-object v1, p0, LI2/h;->s:LI2/p;

    .line 82
    .line 83
    invoke-virtual {p0, p1, p2, v1, v0}, LI2/h;->J(Lcom/bumptech/glide/request/target/m;FLI2/p;Lh3/d;)Lh3/c;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    const/4 v1, 0x1

    .line 88
    iput-boolean v1, p0, LI2/h;->C:Z

    .line 89
    .line 90
    iget-object v1, p0, LI2/h;->o:LI2/h;

    .line 91
    .line 92
    invoke-virtual {v1, p1, v0}, LI2/h;->q(Lcom/bumptech/glide/request/target/m;Lh3/h;)Lh3/c;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    const/4 v1, 0x0

    .line 97
    iput-boolean v1, p0, LI2/h;->C:Z

    .line 98
    .line 99
    invoke-virtual {v0, p2, p1}, Lh3/h;->m(Lh3/c;Lh3/c;)V

    .line 100
    .line 101
    .line 102
    return-object v0

    .line 103
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 104
    .line 105
    const-string p2, "You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()"

    .line 106
    .line 107
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw p1

    .line 111
    :cond_4
    iget-object v0, p0, LI2/h;->n:Ljava/lang/Float;

    .line 112
    .line 113
    if-eqz v0, :cond_5

    .line 114
    .line 115
    new-instance v0, Lh3/h;

    .line 116
    .line 117
    invoke-direct {v0, p2}, Lh3/h;-><init>(Lh3/d;)V

    .line 118
    .line 119
    .line 120
    iget-object p2, p0, LI2/h;->p:Ljava/lang/Float;

    .line 121
    .line 122
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 123
    .line 124
    .line 125
    move-result p2

    .line 126
    iget-object v1, p0, LI2/h;->s:LI2/p;

    .line 127
    .line 128
    invoke-virtual {p0, p1, p2, v1, v0}, LI2/h;->J(Lcom/bumptech/glide/request/target/m;FLI2/p;Lh3/d;)Lh3/c;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    iget-object v1, p0, LI2/h;->n:Ljava/lang/Float;

    .line 133
    .line 134
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    invoke-virtual {p0}, LI2/h;->C()LI2/p;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    invoke-virtual {p0, p1, v1, v2, v0}, LI2/h;->J(Lcom/bumptech/glide/request/target/m;FLI2/p;Lh3/d;)Lh3/c;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {v0, p2, p1}, Lh3/h;->m(Lh3/c;Lh3/c;)V

    .line 147
    .line 148
    .line 149
    return-object v0

    .line 150
    :cond_5
    iget-object v0, p0, LI2/h;->p:Ljava/lang/Float;

    .line 151
    .line 152
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    iget-object v1, p0, LI2/h;->s:LI2/p;

    .line 157
    .line 158
    invoke-virtual {p0, p1, v0, v1, p2}, LI2/h;->J(Lcom/bumptech/glide/request/target/m;FLI2/p;Lh3/d;)Lh3/c;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    return-object p1
.end method

.method public r(LM2/e;)LI2/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/e<",
            "Ljava/io/File;",
            "TResourceType;>;)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/h;->g:Lg3/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lg3/a;->h(LM2/e;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-object p0
.end method

.method public s()LI2/h;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LI2/h;

    .line 6
    .line 7
    iget-object v1, p0, LI2/h;->g:Lg3/a;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Lg3/a;->g()Lg3/a;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception v0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    iput-object v1, v0, LI2/h;->g:Lg3/a;
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    return-object v0

    .line 22
    :goto_1
    new-instance v1, Ljava/lang/RuntimeException;

    .line 23
    .line 24
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    throw v1
.end method

.method public t(LM2/e;)LI2/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/e<",
            "TDataType;TResourceType;>;)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/h;->g:Lg3/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lg3/a;->j(LM2/e;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-object p0
.end method

.method public u(LO2/c;)LI2/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/c;",
            ")",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/h;->x:LO2/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public v()LI2/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Li3/e;->d()Li3/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LI2/h;->k(Li3/d;)LI2/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public w()LI2/h;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, LW2/e;->a()LW2/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    new-array v1, v1, [LM2/g;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    aput-object v0, v1, v2

    .line 10
    .line 11
    invoke-virtual {p0, v1}, LI2/h;->Y([LM2/g;)LI2/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public x(LM2/f;)LI2/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/f<",
            "TResourceType;>;)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/h;->g:Lg3/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lg3/a;->i(LM2/f;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-object p0
.end method

.method public y(I)LI2/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iput p1, p0, LI2/h;->l:I

    .line 2
    .line 3
    return-object p0
.end method

.method public z(Landroid/graphics/drawable/Drawable;)LI2/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            ")",
            "LI2/h<",
            "TModelType;TDataType;TResourceType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/h;->r:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method
