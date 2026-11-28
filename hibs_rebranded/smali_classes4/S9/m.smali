.class public LS9/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<ENTITY:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x77888ea02f223ccdL


# instance fields
.field public final a:LS9/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS9/h<",
            "TENTITY;>;"
        }
    .end annotation
.end field

.field public final b:I

.field public final c:I

.field public final d:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final e:Ljava/lang/String;

.field public final f:Z

.field public final g:Z

.field public final h:Ljava/lang/String;

.field public final i:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "+",
            "Lio/objectbox/converter/PropertyConverter;",
            ">;"
        }
    .end annotation
.end field

.field public final j:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public k:Z


# direct methods
.method public constructor <init>(LS9/h;IILjava/lang/Class;Ljava/lang/String;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/h<",
            "TENTITY;>;II",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v7, p5

    .line 2
    invoke-direct/range {v0 .. v9}, LS9/m;-><init>(LS9/h;IILjava/lang/Class;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Class;Ljava/lang/Class;)V

    return-void
.end method

.method public constructor <init>(LS9/h;IILjava/lang/Class;Ljava/lang/String;Z)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/h<",
            "TENTITY;>;II",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            "Z)V"
        }
    .end annotation

    .line 3
    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    move-object v4, p4

    move-object/from16 v5, p5

    move/from16 v7, p6

    move-object/from16 v8, p5

    .line 4
    invoke-direct/range {v0 .. v10}, LS9/m;-><init>(LS9/h;IILjava/lang/Class;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/Class;Ljava/lang/Class;)V

    return-void
.end method

.method public constructor <init>(LS9/h;IILjava/lang/Class;Ljava/lang/String;ZLjava/lang/String;)V
    .locals 10
    .param p7    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/h<",
            "TENTITY;>;II",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 5
    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    move-object v4, p4

    move-object v5, p5

    move/from16 v6, p6

    move-object/from16 v7, p7

    .line 6
    invoke-direct/range {v0 .. v9}, LS9/m;-><init>(LS9/h;IILjava/lang/Class;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Class;Ljava/lang/Class;)V

    return-void
.end method

.method public constructor <init>(LS9/h;IILjava/lang/Class;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 11
    .param p7    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p8    # Ljava/lang/Class;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p9    # Ljava/lang/Class;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/h<",
            "TENTITY;>;II",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "+",
            "Lio/objectbox/converter/PropertyConverter;",
            ">;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 7
    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    move-object v4, p4

    move-object/from16 v5, p5

    move/from16 v6, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    .line 8
    invoke-direct/range {v0 .. v10}, LS9/m;-><init>(LS9/h;IILjava/lang/Class;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/Class;Ljava/lang/Class;)V

    return-void
.end method

.method public constructor <init>(LS9/h;IILjava/lang/Class;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 0
    .param p8    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p9    # Ljava/lang/Class;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p10    # Ljava/lang/Class;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/h<",
            "TENTITY;>;II",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            "ZZ",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "+",
            "Lio/objectbox/converter/PropertyConverter;",
            ">;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p1, p0, LS9/m;->a:LS9/h;

    .line 11
    iput p2, p0, LS9/m;->b:I

    .line 12
    iput p3, p0, LS9/m;->c:I

    .line 13
    iput-object p4, p0, LS9/m;->d:Ljava/lang/Class;

    .line 14
    iput-object p5, p0, LS9/m;->e:Ljava/lang/String;

    .line 15
    iput-boolean p6, p0, LS9/m;->f:Z

    .line 16
    iput-boolean p7, p0, LS9/m;->g:Z

    .line 17
    iput-object p8, p0, LS9/m;->h:Ljava/lang/String;

    .line 18
    iput-object p9, p0, LS9/m;->i:Ljava/lang/Class;

    .line 19
    iput-object p10, p0, LS9/m;->j:Ljava/lang/Class;

    return-void
.end method


# virtual methods
.method public A(Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lba/C;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lio/objectbox/query/a$o;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$o$a;->a:Lio/objectbox/query/a$o$a;

    .line 4
    .line 5
    move-object v0, v6

    .line 6
    move-object v1, p0

    .line 7
    move-object v3, p1

    .line 8
    move-object v4, p2

    .line 9
    move-object v5, p3

    .line 10
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/a$o;-><init>(LS9/m;Lio/objectbox/query/a$o$a;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    .line 11
    .line 12
    .line 13
    return-object v6
.end method

.method public A0(Ljava/lang/String;J)Lba/C;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lio/objectbox/query/a$n;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$n$a;->e:Lio/objectbox/query/a$n$a;

    .line 4
    .line 5
    move-object v0, v6

    .line 6
    move-object v1, p0

    .line 7
    move-object v3, p1

    .line 8
    move-wide v4, p2

    .line 9
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/a$n;-><init>(LS9/m;Lio/objectbox/query/a$n$a;Ljava/lang/String;J)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method

.method public B()I
    .locals 3
    .annotation build LV9/c;
    .end annotation

    .line 1
    iget v0, p0, LS9/m;->c:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v2, "Illegal property ID "

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget v2, p0, LS9/m;->c:I

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v2, " for "

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v0
.end method

.method public C(D)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(D)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$c;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$c$a;->a:Lio/objectbox/query/a$c$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$c;-><init>(LS9/m;Lio/objectbox/query/a$c$a;D)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public C0(Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lba/C;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lio/objectbox/query/a$o;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$o$a;->e:Lio/objectbox/query/a$o$a;

    .line 4
    .line 5
    move-object v0, v6

    .line 6
    move-object v1, p0

    .line 7
    move-object v3, p1

    .line 8
    move-object v4, p2

    .line 9
    move-object v5, p3

    .line 10
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/a$o;-><init>(LS9/m;Lio/objectbox/query/a$o$a;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    .line 11
    .line 12
    .line 13
    return-object v6
.end method

.method public D(I)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    int-to-long v0, p1

    .line 2
    invoke-virtual {p0, v0, v1}, LS9/m;->E(J)Lba/C;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public D0(Ljava/lang/Object;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    instance-of v0, p1, Ljava/lang/Long;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Long;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-virtual {p0, v0, v1}, LS9/m;->h0(J)Lba/C;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    instance-of v0, p1, Ljava/lang/Integer;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    check-cast p1, Ljava/lang/Integer;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-virtual {p0, p1}, LS9/m;->g0(I)Lba/C;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_1
    instance-of v0, p1, Ljava/lang/Double;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    check-cast p1, Ljava/lang/Double;

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    invoke-virtual {p0, v0, v1}, LS9/m;->f0(D)Lba/C;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1

    .line 46
    :cond_2
    instance-of v0, p1, Ljava/lang/Float;

    .line 47
    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    check-cast p1, Ljava/lang/Float;

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    float-to-double v0, p1

    .line 57
    invoke-virtual {p0, v0, v1}, LS9/m;->f0(D)Lba/C;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    return-object p1

    .line 62
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 63
    .line 64
    const-string v0, "Only LONG, INTEGER, DOUBLE or FLOAT values are supported."

    .line 65
    .line 66
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p1
.end method

.method public E(J)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$g;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$g$a;->c:Lio/objectbox/query/a$g$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$g;-><init>(LS9/m;Lio/objectbox/query/a$g$a;J)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public E0([FI)Lba/C;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([FI)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$i;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lio/objectbox/query/a$i;-><init>(LS9/m;[FI)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public F(Ljava/lang/String;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$l;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$l$a;->c:Lio/objectbox/query/a$l$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public F0(Ljava/lang/Object;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    instance-of v0, p1, Ljava/lang/Long;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Long;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-virtual {p0, v0, v1}, LS9/m;->H0(J)Lba/C;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    instance-of v0, p1, Ljava/lang/Integer;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    check-cast p1, Ljava/lang/Integer;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-virtual {p0, p1}, LS9/m;->G0(I)Lba/C;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_1
    instance-of v0, p1, Ljava/lang/String;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    check-cast p1, Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, LS9/m;->I0(Ljava/lang/String;)Lba/C;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 43
    .line 44
    const-string v0, "Only LONG, INTEGER or STRING values are supported."

    .line 45
    .line 46
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1
.end method

.method public G(Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$l;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$l$a;->c:Lio/objectbox/query/a$l$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public G0(I)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    int-to-long v0, p1

    .line 2
    invoke-virtual {p0, v0, v1}, LS9/m;->H0(J)Lba/C;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public H(Ljava/util/Date;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Date;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$g;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$g$a;->c:Lio/objectbox/query/a$g$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$g;-><init>(LS9/m;Lio/objectbox/query/a$g$a;Ljava/util/Date;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public H0(J)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$g;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$g$a;->b:Lio/objectbox/query/a$g$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$g;-><init>(LS9/m;Lio/objectbox/query/a$g$a;J)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public I(S)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(S)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    int-to-long v0, p1

    .line 2
    invoke-virtual {p0, v0, v1}, LS9/m;->E(J)Lba/C;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public I0(Ljava/lang/String;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$l;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$l$a;->b:Lio/objectbox/query/a$l$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public J0(Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$l;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$l$a;->b:Lio/objectbox/query/a$l$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public K([B)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$b;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$b$a;->b:Lio/objectbox/query/a$b$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$b;-><init>(LS9/m;Lio/objectbox/query/a$b$a;[B)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public K0(Ljava/util/Date;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Date;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$g;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$g$a;->b:Lio/objectbox/query/a$g$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$g;-><init>(LS9/m;Lio/objectbox/query/a$g$a;Ljava/util/Date;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public L(Ljava/lang/String;D)Lba/C;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "D)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lio/objectbox/query/a$m;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$m$a;->b:Lio/objectbox/query/a$m$a;

    .line 4
    .line 5
    move-object v0, v6

    .line 6
    move-object v1, p0

    .line 7
    move-object v3, p1

    .line 8
    move-wide v4, p2

    .line 9
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/a$m;-><init>(LS9/m;Lio/objectbox/query/a$m$a;Ljava/lang/String;D)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method

.method public L0(S)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(S)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    int-to-long v0, p1

    .line 2
    invoke-virtual {p0, v0, v1}, LS9/m;->H0(J)Lba/C;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public M(Ljava/lang/String;J)Lba/C;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lio/objectbox/query/a$n;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$n$a;->b:Lio/objectbox/query/a$n$a;

    .line 4
    .line 5
    move-object v0, v6

    .line 6
    move-object v1, p0

    .line 7
    move-object v3, p1

    .line 8
    move-wide v4, p2

    .line 9
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/a$n;-><init>(LS9/m;Lio/objectbox/query/a$n$a;Ljava/lang/String;J)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method

.method public M0(Z)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$g;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$g$a;->b:Lio/objectbox/query/a$g$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$g;-><init>(LS9/m;Lio/objectbox/query/a$g$a;Z)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public N(Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lba/C;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lio/objectbox/query/a$o;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$o$a;->b:Lio/objectbox/query/a$o$a;

    .line 4
    .line 5
    move-object v0, v6

    .line 6
    move-object v1, p0

    .line 7
    move-object v3, p1

    .line 8
    move-object v4, p2

    .line 9
    move-object v5, p3

    .line 10
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/a$o;-><init>(LS9/m;Lio/objectbox/query/a$o$a;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    .line 11
    .line 12
    .line 13
    return-object v6
.end method

.method public N0()Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$j;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$j$a;->b:Lio/objectbox/query/a$j$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lio/objectbox/query/a$j;-><init>(LS9/m;Lio/objectbox/query/a$j$a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public O(D)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(D)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$c;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$c$a;->b:Lio/objectbox/query/a$c$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$c;-><init>(LS9/m;Lio/objectbox/query/a$c$a;D)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public O0([I)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([I)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$e;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$e$a;->b:Lio/objectbox/query/a$e$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$e;-><init>(LS9/m;Lio/objectbox/query/a$e$a;[I)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public P(I)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    int-to-long v0, p1

    .line 2
    invoke-virtual {p0, v0, v1}, LS9/m;->Q(J)Lba/C;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public P0([J)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([J)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$f;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$f$a;->b:Lio/objectbox/query/a$f$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$f;-><init>(LS9/m;Lio/objectbox/query/a$f$a;[J)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public Q(J)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$g;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$g$a;->d:Lio/objectbox/query/a$g$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$g;-><init>(LS9/m;Lio/objectbox/query/a$g$a;J)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public Q0([Ljava/util/Date;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/util/Date;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$f;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$f$a;->b:Lio/objectbox/query/a$f$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$f;-><init>(LS9/m;Lio/objectbox/query/a$f$a;[Ljava/util/Date;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public R(Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$l;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$l$a;->d:Lio/objectbox/query/a$l$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public R0([I)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([I)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$e;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$e$a;->a:Lio/objectbox/query/a$e$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$e;-><init>(LS9/m;Lio/objectbox/query/a$e$a;[I)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public S(Ljava/util/Date;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Date;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$g;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$g$a;->d:Lio/objectbox/query/a$g$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$g;-><init>(LS9/m;Lio/objectbox/query/a$g$a;Ljava/util/Date;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public S0([J)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([J)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$f;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$f$a;->a:Lio/objectbox/query/a$f$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$f;-><init>(LS9/m;Lio/objectbox/query/a$f$a;[J)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public T(S)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(S)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    int-to-long v0, p1

    .line 2
    invoke-virtual {p0, v0, v1}, LS9/m;->Q(J)Lba/C;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public T0([Ljava/lang/String;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$k;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$k$a;->a:Lio/objectbox/query/a$k$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$k;-><init>(LS9/m;Lio/objectbox/query/a$k$a;[Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public U([B)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$b;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$b$a;->c:Lio/objectbox/query/a$b$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$b;-><init>(LS9/m;Lio/objectbox/query/a$b$a;[B)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public U0([Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$k;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$k$a;->a:Lio/objectbox/query/a$k$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$k;-><init>(LS9/m;Lio/objectbox/query/a$k$a;[Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public V(Ljava/lang/String;D)Lba/C;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "D)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lio/objectbox/query/a$m;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$m$a;->c:Lio/objectbox/query/a$m$a;

    .line 4
    .line 5
    move-object v0, v6

    .line 6
    move-object v1, p0

    .line 7
    move-object v3, p1

    .line 8
    move-wide v4, p2

    .line 9
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/a$m;-><init>(LS9/m;Lio/objectbox/query/a$m$a;Ljava/lang/String;D)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method

.method public V0([Ljava/util/Date;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/util/Date;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$f;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$f$a;->a:Lio/objectbox/query/a$f$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$f;-><init>(LS9/m;Lio/objectbox/query/a$f$a;[Ljava/util/Date;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public W(Ljava/lang/String;J)Lba/C;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lio/objectbox/query/a$n;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$n$a;->c:Lio/objectbox/query/a$n$a;

    .line 4
    .line 5
    move-object v0, v6

    .line 6
    move-object v1, p0

    .line 7
    move-object v3, p1

    .line 8
    move-wide v4, p2

    .line 9
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/a$n;-><init>(LS9/m;Lio/objectbox/query/a$n$a;Ljava/lang/String;J)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method

.method public W0(Ljava/lang/String;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$l;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$l$a;->i:Lio/objectbox/query/a$l$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public X(Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lba/C;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lio/objectbox/query/a$o;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$o$a;->c:Lio/objectbox/query/a$o$a;

    .line 4
    .line 5
    move-object v0, v6

    .line 6
    move-object v1, p0

    .line 7
    move-object v3, p1

    .line 8
    move-object v4, p2

    .line 9
    move-object v5, p3

    .line 10
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/a$o;-><init>(LS9/m;Lio/objectbox/query/a$o$a;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    .line 11
    .line 12
    .line 13
    return-object v6
.end method

.method public X0(Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$l;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$l$a;->i:Lio/objectbox/query/a$l$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public Y(Ljava/lang/Object;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    instance-of v0, p1, Ljava/lang/Long;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Long;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-virtual {p0, v0, v1}, LS9/m;->E(J)Lba/C;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    instance-of v0, p1, Ljava/lang/Integer;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    check-cast p1, Ljava/lang/Integer;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-virtual {p0, p1}, LS9/m;->D(I)Lba/C;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_1
    instance-of v0, p1, Ljava/lang/Double;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    check-cast p1, Ljava/lang/Double;

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    invoke-virtual {p0, v0, v1}, LS9/m;->C(D)Lba/C;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1

    .line 46
    :cond_2
    instance-of v0, p1, Ljava/lang/Float;

    .line 47
    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    check-cast p1, Ljava/lang/Float;

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    float-to-double v0, p1

    .line 57
    invoke-virtual {p0, v0, v1}, LS9/m;->C(D)Lba/C;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    return-object p1

    .line 62
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 63
    .line 64
    const-string v0, "Only LONG, INTEGER, DOUBLE or FLOAT values are supported."

    .line 65
    .line 66
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p1
.end method

.method public Y0()I
    .locals 1
    .annotation build LV9/c;
    .end annotation

    .line 1
    iget-object v0, p0, LS9/m;->a:LS9/h;

    .line 2
    .line 3
    invoke-interface {v0}, LS9/h;->Y0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Z(Ljava/util/Collection;)Lba/C;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Collection;->toArray()[Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LS9/m;->b0([Ljava/lang/Object;)Lba/C;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public Z0(I)V
    .locals 3

    .line 1
    iget v0, p0, LS9/m;->c:I

    .line 2
    .line 3
    if-lez v0, :cond_1

    .line 4
    .line 5
    if-ne v0, p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, LS9/m;->k:Z

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance v0, Lio/objectbox/exception/DbException;

    .line 12
    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v2, " does not match ID in DB: "

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {v0, p1}, Lio/objectbox/exception/DbException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw v0

    .line 37
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    new-instance v0, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v1, "Illegal property ID "

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget v1, p0, LS9/m;->c:I

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v1, " for "

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p1
.end method

.method public a(DD)Lba/C;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(DD)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v7, Lio/objectbox/query/a$d;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$d$a;->a:Lio/objectbox/query/a$d$a;

    .line 4
    .line 5
    move-object v0, v7

    .line 6
    move-object v1, p0

    .line 7
    move-wide v3, p1

    .line 8
    move-wide v5, p3

    .line 9
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/a$d;-><init>(LS9/m;Lio/objectbox/query/a$d$a;DD)V

    .line 10
    .line 11
    .line 12
    return-object v7
.end method

.method public b(II)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    int-to-long v0, p1

    .line 2
    int-to-long p1, p2

    .line 3
    invoke-virtual {p0, v0, v1, p1, p2}, LS9/m;->c(JJ)Lba/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public varargs b0([Ljava/lang/Object;)Lba/C;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Object;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    aget-object v1, p1, v0

    .line 3
    .line 4
    instance-of v2, v1, Ljava/lang/Long;

    .line 5
    .line 6
    if-eqz v2, :cond_1

    .line 7
    .line 8
    array-length v1, p1

    .line 9
    new-array v1, v1, [J

    .line 10
    .line 11
    :goto_0
    array-length v2, p1

    .line 12
    if-ge v0, v2, :cond_0

    .line 13
    .line 14
    aget-object v2, p1, v0

    .line 15
    .line 16
    check-cast v2, Ljava/lang/Long;

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    aput-wide v2, v1, v0

    .line 23
    .line 24
    add-int/lit8 v0, v0, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p0, v1}, LS9/m;->S0([J)Lba/C;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1

    .line 32
    :cond_1
    instance-of v1, v1, Ljava/lang/Integer;

    .line 33
    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    array-length v1, p1

    .line 37
    new-array v1, v1, [I

    .line 38
    .line 39
    :goto_1
    array-length v2, p1

    .line 40
    if-ge v0, v2, :cond_2

    .line 41
    .line 42
    aget-object v2, p1, v0

    .line 43
    .line 44
    check-cast v2, Ljava/lang/Integer;

    .line 45
    .line 46
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    aput v2, v1, v0

    .line 51
    .line 52
    add-int/lit8 v0, v0, 0x1

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    invoke-virtual {p0, v1}, LS9/m;->R0([I)Lba/C;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    return-object p1

    .line 60
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 61
    .line 62
    const-string v0, "The IN condition only supports LONG or INTEGER values."

    .line 63
    .line 64
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p1
.end method

.method public c(JJ)Lba/C;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v7, Lio/objectbox/query/a$h;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$h$a;->a:Lio/objectbox/query/a$h$a;

    .line 4
    .line 5
    move-object v0, v7

    .line 6
    move-object v1, p0

    .line 7
    move-wide v3, p1

    .line 8
    move-wide v5, p3

    .line 9
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/a$h;-><init>(LS9/m;Lio/objectbox/query/a$h$a;JJ)V

    .line 10
    .line 11
    .line 12
    return-object v7
.end method

.method public c0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LS9/m;->k:Z

    .line 2
    .line 3
    return v0
.end method

.method public d(Ljava/util/Date;Ljava/util/Date;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Date;",
            "Ljava/util/Date;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$h;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$h$a;->a:Lio/objectbox/query/a$h$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$h;-><init>(LS9/m;Lio/objectbox/query/a$h$a;Ljava/util/Date;Ljava/util/Date;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public d0()Lba/C;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LS9/m;->N0()Lba/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public e(SS)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(SS)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    int-to-long v0, p1

    .line 2
    int-to-long p1, p2

    .line 3
    invoke-virtual {p0, v0, v1, p1, p2}, LS9/m;->c(JJ)Lba/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public e0()Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$j;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$j$a;->a:Lio/objectbox/query/a$j$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lio/objectbox/query/a$j;-><init>(LS9/m;Lio/objectbox/query/a$j$a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final f()V
    .locals 2

    .line 1
    const-class v0, [Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, LS9/m;->d:Ljava/lang/Class;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    const-string v1, "For a String[] property use containsElement() instead."

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw v0
.end method

.method public f0(D)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(D)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$c;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$c$a;->c:Lio/objectbox/query/a$c$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$c;-><init>(LS9/m;Lio/objectbox/query/a$c$a;D)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public g(Ljava/lang/String;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LS9/m;->f()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lio/objectbox/query/a$l;

    .line 5
    .line 6
    sget-object v1, Lio/objectbox/query/a$l$a;->g:Lio/objectbox/query/a$l$a;

    .line 7
    .line 8
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public g0(I)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    int-to-long v0, p1

    .line 2
    invoke-virtual {p0, v0, v1}, LS9/m;->h0(J)Lba/C;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public h(Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LS9/m;->f()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lio/objectbox/query/a$l;

    .line 5
    .line 6
    sget-object v1, Lio/objectbox/query/a$l$a;->g:Lio/objectbox/query/a$l$a;

    .line 7
    .line 8
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public h0(J)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$g;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$g$a;->e:Lio/objectbox/query/a$g$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$g;-><init>(LS9/m;Lio/objectbox/query/a$g$a;J)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public i(Ljava/lang/String;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$l;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$l$a;->h:Lio/objectbox/query/a$l$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public i0(Ljava/lang/String;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$l;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$l$a;->e:Lio/objectbox/query/a$l$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public j(Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$l;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$l$a;->h:Lio/objectbox/query/a$l$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public j0(Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$l;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$l$a;->e:Lio/objectbox/query/a$l$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public k(Ljava/lang/String;Ljava/lang/String;)Lba/C;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v6, Lio/objectbox/query/a$o;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$o$a;->a:Lio/objectbox/query/a$o$a;

    .line 4
    .line 5
    sget-object v5, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 6
    .line 7
    move-object v0, v6

    .line 8
    move-object v1, p0

    .line 9
    move-object v3, p1

    .line 10
    move-object v4, p2

    .line 11
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/a$o;-><init>(LS9/m;Lio/objectbox/query/a$o$a;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    .line 12
    .line 13
    .line 14
    return-object v6
.end method

.method public k0(Ljava/util/Date;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Date;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$g;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$g$a;->e:Lio/objectbox/query/a$g$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$g;-><init>(LS9/m;Lio/objectbox/query/a$g$a;Ljava/util/Date;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public l(Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lba/C;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v6, Lio/objectbox/query/a$o;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$o$a;->a:Lio/objectbox/query/a$o$a;

    .line 4
    .line 5
    move-object v0, v6

    .line 6
    move-object v1, p0

    .line 7
    move-object v3, p1

    .line 8
    move-object v4, p2

    .line 9
    move-object v5, p3

    .line 10
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/a$o;-><init>(LS9/m;Lio/objectbox/query/a$o$a;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    .line 11
    .line 12
    .line 13
    return-object v6
.end method

.method public l0(S)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(S)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    int-to-long v0, p1

    .line 2
    invoke-virtual {p0, v0, v1}, LS9/m;->h0(J)Lba/C;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public m(Ljava/lang/String;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$l;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$l$a;->j:Lio/objectbox/query/a$l$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public m0([B)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$b;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$b$a;->d:Lio/objectbox/query/a$b$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$b;-><init>(LS9/m;Lio/objectbox/query/a$b$a;[B)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public n(Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$l;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$l$a;->j:Lio/objectbox/query/a$l$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public n0(Ljava/lang/String;D)Lba/C;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "D)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lio/objectbox/query/a$m;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$m$a;->d:Lio/objectbox/query/a$m$a;

    .line 4
    .line 5
    move-object v0, v6

    .line 6
    move-object v1, p0

    .line 7
    move-object v3, p1

    .line 8
    move-wide v4, p2

    .line 9
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/a$m;-><init>(LS9/m;Lio/objectbox/query/a$m$a;Ljava/lang/String;D)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method

.method public o(Ljava/lang/Object;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    instance-of v0, p1, Ljava/lang/Long;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Long;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-virtual {p0, v0, v1}, LS9/m;->r(J)Lba/C;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    instance-of v0, p1, Ljava/lang/Integer;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    check-cast p1, Ljava/lang/Integer;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-virtual {p0, p1}, LS9/m;->q(I)Lba/C;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_1
    instance-of v0, p1, Ljava/lang/String;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    check-cast p1, Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, LS9/m;->s(Ljava/lang/String;)Lba/C;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 43
    .line 44
    const-string v0, "Only LONG, INTEGER or STRING values are supported."

    .line 45
    .line 46
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1
.end method

.method public o0(Ljava/lang/String;J)Lba/C;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lio/objectbox/query/a$n;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$n$a;->d:Lio/objectbox/query/a$n$a;

    .line 4
    .line 5
    move-object v0, v6

    .line 6
    move-object v1, p0

    .line 7
    move-object v3, p1

    .line 8
    move-wide v4, p2

    .line 9
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/a$n;-><init>(LS9/m;Lio/objectbox/query/a$n$a;Ljava/lang/String;J)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method

.method public p(DD)Lba/C;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(DD)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v7, Lio/objectbox/query/a$d;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$d$a;->a:Lio/objectbox/query/a$d$a;

    .line 4
    .line 5
    sub-double v3, p1, p3

    .line 6
    .line 7
    add-double v5, p1, p3

    .line 8
    .line 9
    move-object v0, v7

    .line 10
    move-object v1, p0

    .line 11
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/a$d;-><init>(LS9/m;Lio/objectbox/query/a$d$a;DD)V

    .line 12
    .line 13
    .line 14
    return-object v7
.end method

.method public q(I)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    int-to-long v0, p1

    .line 2
    invoke-virtual {p0, v0, v1}, LS9/m;->r(J)Lba/C;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public q0(Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lba/C;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lio/objectbox/query/a$o;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$o$a;->d:Lio/objectbox/query/a$o$a;

    .line 4
    .line 5
    move-object v0, v6

    .line 6
    move-object v1, p0

    .line 7
    move-object v3, p1

    .line 8
    move-object v4, p2

    .line 9
    move-object v5, p3

    .line 10
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/a$o;-><init>(LS9/m;Lio/objectbox/query/a$o$a;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    .line 11
    .line 12
    .line 13
    return-object v6
.end method

.method public r(J)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$g;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$g$a;->a:Lio/objectbox/query/a$g$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$g;-><init>(LS9/m;Lio/objectbox/query/a$g$a;J)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public r0(D)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(D)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$c;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$c$a;->d:Lio/objectbox/query/a$c$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$c;-><init>(LS9/m;Lio/objectbox/query/a$c$a;D)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public s(Ljava/lang/String;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$l;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$l$a;->a:Lio/objectbox/query/a$l$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public s0(I)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    int-to-long v0, p1

    .line 2
    invoke-virtual {p0, v0, v1}, LS9/m;->u0(J)Lba/C;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public t(Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$l;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$l$a;->a:Lio/objectbox/query/a$l$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Property \""

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LS9/m;->e:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "\" (ID: "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, LS9/m;->c:I

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ")"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method

.method public u(Ljava/util/Date;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Date;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$g;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$g$a;->a:Lio/objectbox/query/a$g$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$g;-><init>(LS9/m;Lio/objectbox/query/a$g$a;Ljava/util/Date;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public u0(J)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$g;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$g$a;->f:Lio/objectbox/query/a$g$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$g;-><init>(LS9/m;Lio/objectbox/query/a$g$a;J)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public v(S)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(S)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    int-to-long v0, p1

    .line 2
    invoke-virtual {p0, v0, v1}, LS9/m;->r(J)Lba/C;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public v0(Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$l;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$l$a;->f:Lio/objectbox/query/a$l$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1, p2}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public w(Z)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$g;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$g$a;->a:Lio/objectbox/query/a$g$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$g;-><init>(LS9/m;Lio/objectbox/query/a$g$a;Z)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public w0(Ljava/util/Date;)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Date;",
            ")",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$g;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$g$a;->f:Lio/objectbox/query/a$g$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$g;-><init>(LS9/m;Lio/objectbox/query/a$g$a;Ljava/util/Date;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public x([B)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$b;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$b$a;->a:Lio/objectbox/query/a$b$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$b;-><init>(LS9/m;Lio/objectbox/query/a$b$a;[B)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public x0(S)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(S)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    int-to-long v0, p1

    .line 2
    invoke-virtual {p0, v0, v1}, LS9/m;->u0(J)Lba/C;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public y(Ljava/lang/String;D)Lba/C;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "D)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lio/objectbox/query/a$m;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$m$a;->a:Lio/objectbox/query/a$m$a;

    .line 4
    .line 5
    move-object v0, v6

    .line 6
    move-object v1, p0

    .line 7
    move-object v3, p1

    .line 8
    move-wide v4, p2

    .line 9
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/a$m;-><init>(LS9/m;Lio/objectbox/query/a$m$a;Ljava/lang/String;D)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method

.method public y0([B)Lba/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/a$b;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/a$b$a;->e:Lio/objectbox/query/a$b$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lio/objectbox/query/a$b;-><init>(LS9/m;Lio/objectbox/query/a$b$a;[B)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public z(Ljava/lang/String;J)Lba/C;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lio/objectbox/query/a$n;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$n$a;->a:Lio/objectbox/query/a$n$a;

    .line 4
    .line 5
    move-object v0, v6

    .line 6
    move-object v1, p0

    .line 7
    move-object v3, p1

    .line 8
    move-wide v4, p2

    .line 9
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/a$n;-><init>(LS9/m;Lio/objectbox/query/a$n$a;Ljava/lang/String;J)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method

.method public z0(Ljava/lang/String;D)Lba/C;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "D)",
            "Lba/C<",
            "TENTITY;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lio/objectbox/query/a$m;

    .line 2
    .line 3
    sget-object v2, Lio/objectbox/query/a$m$a;->e:Lio/objectbox/query/a$m$a;

    .line 4
    .line 5
    move-object v0, v6

    .line 6
    move-object v1, p0

    .line 7
    move-object v3, p1

    .line 8
    move-wide v4, p2

    .line 9
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/a$m;-><init>(LS9/m;Lio/objectbox/query/a$m$a;Ljava/lang/String;D)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method
