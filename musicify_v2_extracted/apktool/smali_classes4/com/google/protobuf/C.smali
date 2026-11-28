.class public final Lcom/google/protobuf/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lcom/google/protobuf/C;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/reflect/Field;

.field public final b:Lcom/google/protobuf/E;

.field public final c:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final d:I

.field public final e:Ljava/lang/reflect/Field;

.field public final f:I

.field public final g:Z

.field public final h:Z

.field public final j:Lcom/google/protobuf/r0;

.field public final k:Ljava/lang/reflect/Field;

.field public final l:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final x:Ljava/lang/Object;

.field public final y:Lcom/google/protobuf/K$e;


# direct methods
.method public constructor <init>(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/protobuf/r0;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/protobuf/K$e;Ljava/lang/reflect/Field;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Field;",
            "I",
            "Lcom/google/protobuf/E;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Field;",
            "IZZ",
            "Lcom/google/protobuf/r0;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Object;",
            "Lcom/google/protobuf/K$e;",
            "Ljava/lang/reflect/Field;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/protobuf/C;->a:Ljava/lang/reflect/Field;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/google/protobuf/C;->b:Lcom/google/protobuf/E;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/google/protobuf/C;->c:Ljava/lang/Class;

    .line 9
    .line 10
    iput p2, p0, Lcom/google/protobuf/C;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/google/protobuf/C;->e:Ljava/lang/reflect/Field;

    .line 13
    .line 14
    iput p6, p0, Lcom/google/protobuf/C;->f:I

    .line 15
    .line 16
    iput-boolean p7, p0, Lcom/google/protobuf/C;->g:Z

    .line 17
    .line 18
    iput-boolean p8, p0, Lcom/google/protobuf/C;->h:Z

    .line 19
    .line 20
    iput-object p9, p0, Lcom/google/protobuf/C;->j:Lcom/google/protobuf/r0;

    .line 21
    .line 22
    iput-object p10, p0, Lcom/google/protobuf/C;->l:Ljava/lang/Class;

    .line 23
    .line 24
    iput-object p11, p0, Lcom/google/protobuf/C;->x:Ljava/lang/Object;

    .line 25
    .line 26
    iput-object p12, p0, Lcom/google/protobuf/C;->y:Lcom/google/protobuf/K$e;

    .line 27
    .line 28
    iput-object p13, p0, Lcom/google/protobuf/C;->k:Ljava/lang/reflect/Field;

    .line 29
    .line 30
    return-void
.end method

.method public static a(I)V
    .locals 2

    .line 1
    if-lez p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 5
    .line 6
    const-string v1, "fieldNumber must be positive: "

    .line 7
    .line 8
    invoke-static {p0, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw v0
.end method

.method public static e(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Z)Lcom/google/protobuf/C;
    .locals 14

    .line 1
    move-object/from16 v3, p2

    .line 2
    .line 3
    invoke-static {p1}, Lcom/google/protobuf/C;->a(I)V

    .line 4
    .line 5
    .line 6
    const-string v0, "field"

    .line 7
    .line 8
    invoke-static {p0, v0}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "fieldType"

    .line 12
    .line 13
    invoke-static {v3, v0}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, Lcom/google/protobuf/E;->MESSAGE_LIST:Lcom/google/protobuf/E;

    .line 17
    .line 18
    if-eq v3, v0, :cond_0

    .line 19
    .line 20
    sget-object v0, Lcom/google/protobuf/E;->GROUP_LIST:Lcom/google/protobuf/E;

    .line 21
    .line 22
    if-eq v3, v0, :cond_0

    .line 23
    .line 24
    new-instance v0, Lcom/google/protobuf/C;

    .line 25
    .line 26
    const/4 v10, 0x0

    .line 27
    const/4 v11, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v5, 0x0

    .line 30
    const/4 v6, 0x0

    .line 31
    const/4 v7, 0x0

    .line 32
    const/4 v9, 0x0

    .line 33
    const/4 v12, 0x0

    .line 34
    const/4 v13, 0x0

    .line 35
    move-object v1, p0

    .line 36
    move v2, p1

    .line 37
    move/from16 v8, p3

    .line 38
    .line 39
    invoke-direct/range {v0 .. v13}, Lcom/google/protobuf/C;-><init>(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/protobuf/r0;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/protobuf/K$e;Ljava/lang/reflect/Field;)V

    .line 40
    .line 41
    .line 42
    return-object v0

    .line 43
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "Shouldn\'t be called for repeated message fields."

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0
.end method

.method public static g(Ljava/lang/reflect/Field;ILjava/lang/Object;Lcom/google/protobuf/K$e;)Lcom/google/protobuf/C;
    .locals 15

    .line 1
    const-string v0, "mapDefaultEntry"

    .line 2
    .line 3
    move-object/from16 v12, p2

    .line 4
    .line 5
    invoke-static {v12, v0}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static/range {p1 .. p1}, Lcom/google/protobuf/C;->a(I)V

    .line 9
    .line 10
    .line 11
    const-string v0, "field"

    .line 12
    .line 13
    invoke-static {p0, v0}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lcom/google/protobuf/C;

    .line 17
    .line 18
    sget-object v4, Lcom/google/protobuf/E;->MAP:Lcom/google/protobuf/E;

    .line 19
    .line 20
    const/4 v9, 0x1

    .line 21
    const/4 v10, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v6, 0x0

    .line 24
    const/4 v7, 0x0

    .line 25
    const/4 v8, 0x0

    .line 26
    const/4 v11, 0x0

    .line 27
    const/4 v14, 0x0

    .line 28
    move-object v2, p0

    .line 29
    move/from16 v3, p1

    .line 30
    .line 31
    move-object/from16 v13, p3

    .line 32
    .line 33
    invoke-direct/range {v1 .. v14}, Lcom/google/protobuf/C;-><init>(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/protobuf/r0;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/protobuf/K$e;Ljava/lang/reflect/Field;)V

    .line 34
    .line 35
    .line 36
    return-object v1
.end method

.method public static n(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Ljava/lang/reflect/Field;)Lcom/google/protobuf/C;
    .locals 14

    .line 1
    move-object/from16 v3, p2

    .line 2
    .line 3
    invoke-static {p1}, Lcom/google/protobuf/C;->a(I)V

    .line 4
    .line 5
    .line 6
    const-string v0, "field"

    .line 7
    .line 8
    invoke-static {p0, v0}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "fieldType"

    .line 12
    .line 13
    invoke-static {v3, v0}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, Lcom/google/protobuf/E;->MESSAGE_LIST:Lcom/google/protobuf/E;

    .line 17
    .line 18
    if-eq v3, v0, :cond_0

    .line 19
    .line 20
    sget-object v0, Lcom/google/protobuf/E;->GROUP_LIST:Lcom/google/protobuf/E;

    .line 21
    .line 22
    if-eq v3, v0, :cond_0

    .line 23
    .line 24
    new-instance v0, Lcom/google/protobuf/C;

    .line 25
    .line 26
    const/4 v9, 0x0

    .line 27
    const/4 v10, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v5, 0x0

    .line 30
    const/4 v6, 0x0

    .line 31
    const/4 v7, 0x0

    .line 32
    const/4 v8, 0x0

    .line 33
    const/4 v11, 0x0

    .line 34
    const/4 v12, 0x0

    .line 35
    move-object v1, p0

    .line 36
    move v2, p1

    .line 37
    move-object/from16 v13, p3

    .line 38
    .line 39
    invoke-direct/range {v0 .. v13}, Lcom/google/protobuf/C;-><init>(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/protobuf/r0;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/protobuf/K$e;Ljava/lang/reflect/Field;)V

    .line 40
    .line 41
    .line 42
    return-object v0

    .line 43
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "Shouldn\'t be called for repeated message fields."

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0
.end method

.method public static o(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Ljava/lang/Class;)Lcom/google/protobuf/C;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Field;",
            "I",
            "Lcom/google/protobuf/E;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lcom/google/protobuf/C;"
        }
    .end annotation

    .line 1
    invoke-static/range {p1 .. p1}, Lcom/google/protobuf/C;->a(I)V

    .line 2
    .line 3
    .line 4
    const-string v0, "field"

    .line 5
    .line 6
    invoke-static {p0, v0}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string v0, "fieldType"

    .line 10
    .line 11
    move-object/from16 v4, p2

    .line 12
    .line 13
    invoke-static {v4, v0}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "messageClass"

    .line 17
    .line 18
    move-object/from16 v5, p3

    .line 19
    .line 20
    invoke-static {v5, v0}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Lcom/google/protobuf/C;

    .line 24
    .line 25
    const/4 v11, 0x0

    .line 26
    const/4 v12, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v8, 0x0

    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v13, 0x0

    .line 33
    const/4 v14, 0x0

    .line 34
    move-object v2, p0

    .line 35
    move/from16 v3, p1

    .line 36
    .line 37
    invoke-direct/range {v1 .. v14}, Lcom/google/protobuf/C;-><init>(Ljava/lang/reflect/Field;ILcom/google/protobuf/E;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/protobuf/r0;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/protobuf/K$e;Ljava/lang/reflect/Field;)V

    .line 38
    .line 39
    .line 40
    return-object v1
.end method


# virtual methods
.method public final compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/google/protobuf/C;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/protobuf/C;->d:I

    .line 4
    .line 5
    iget p1, p1, Lcom/google/protobuf/C;->d:I

    .line 6
    .line 7
    sub-int/2addr p0, p1

    .line 8
    return p0
.end method
