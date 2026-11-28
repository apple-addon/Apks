.class public final Lh1/I;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh1/I$a;,
        Lh1/I$b;,
        Lh1/I$c;
    }
.end annotation


# static fields
.field public static final A:I = 0xc

.field public static final B:I = 0xd

.field public static final C:I = 0xe

.field public static final D:I = 0xf

.field public static final m:Lh1/I$a;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final n:I = -0x100

.field public static final o:I = -0x200

.field public static final p:I = 0x1

.field public static final q:I = 0x2

.field public static final r:I = 0x3

.field public static final s:I = 0x4

.field public static final t:I = 0x5

.field public static final u:I = 0x6

.field public static final v:I = 0x7

.field public static final w:I = 0x8

.field public static final x:I = 0x9

.field public static final y:I = 0xa

.field public static final z:I = 0xb


# instance fields
.field public final a:Ljava/util/UUID;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:Lh1/I$c;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final c:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final d:Landroidx/work/b;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final e:Landroidx/work/b;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final f:I

.field public final g:I

.field public final h:Lh1/d;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final i:J

.field public final j:Lh1/I$b;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final k:J

.field public final l:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lh1/I$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lh1/I$a;-><init>(Lzc/w;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lh1/I;->m:Lh1/I$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;)V
    .locals 17
    .param p1    # Ljava/util/UUID;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lh1/I$c;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/util/Set;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/UUID;",
            "Lh1/I$c;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation build Lxc/i;
    .end annotation

    .line 1
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    const-string v4, "id"

    move-object/from16 v5, p1

    invoke-static {v5, v4}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "state"

    move-object/from16 v5, p2

    invoke-static {v5, v4}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "tags"

    move-object/from16 v5, p3

    invoke-static {v5, v4}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v15, 0xff8

    const/16 v16, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v0 .. v16}, Lh1/I;-><init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;IILh1/d;JLh1/I$b;JIILzc/w;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;)V
    .locals 17
    .param p1    # Ljava/util/UUID;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lh1/I$c;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/util/Set;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Landroidx/work/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/UUID;",
            "Lh1/I$c;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Landroidx/work/b;",
            ")V"
        }
    .end annotation

    .annotation build Lxc/i;
    .end annotation

    .line 2
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    const-string v5, "id"

    move-object/from16 v6, p1

    invoke-static {v6, v5}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "state"

    move-object/from16 v6, p2

    invoke-static {v6, v5}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "tags"

    move-object/from16 v6, p3

    invoke-static {v6, v5}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "outputData"

    move-object/from16 v6, p4

    invoke-static {v6, v5}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v15, 0xff0

    const/16 v16, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v0 .. v16}, Lh1/I;-><init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;IILh1/d;JLh1/I$b;JIILzc/w;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;)V
    .locals 17
    .param p1    # Ljava/util/UUID;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lh1/I$c;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/util/Set;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Landroidx/work/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Landroidx/work/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/UUID;",
            "Lh1/I$c;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Landroidx/work/b;",
            "Landroidx/work/b;",
            ")V"
        }
    .end annotation

    .annotation build Lxc/i;
    .end annotation

    .line 3
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    const-string v6, "id"

    move-object/from16 v7, p1

    invoke-static {v7, v6}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "state"

    move-object/from16 v7, p2

    invoke-static {v7, v6}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "tags"

    move-object/from16 v7, p3

    invoke-static {v7, v6}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "outputData"

    move-object/from16 v7, p4

    invoke-static {v7, v6}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "progress"

    move-object/from16 v7, p5

    invoke-static {v7, v6}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v15, 0xfe0

    const/16 v16, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v0 .. v16}, Lh1/I;-><init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;IILh1/d;JLh1/I$b;JIILzc/w;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;I)V
    .locals 17
    .param p1    # Ljava/util/UUID;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lh1/I$c;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/util/Set;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Landroidx/work/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Landroidx/work/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/UUID;",
            "Lh1/I$c;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Landroidx/work/b;",
            "Landroidx/work/b;",
            "I)V"
        }
    .end annotation

    .annotation build Lxc/i;
    .end annotation

    .line 4
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move/from16 v6, p6

    const-string v7, "id"

    move-object/from16 v8, p1

    invoke-static {v8, v7}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "state"

    move-object/from16 v8, p2

    invoke-static {v8, v7}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "tags"

    move-object/from16 v8, p3

    invoke-static {v8, v7}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "outputData"

    move-object/from16 v8, p4

    invoke-static {v8, v7}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "progress"

    move-object/from16 v8, p5

    invoke-static {v8, v7}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v15, 0xfc0

    const/16 v16, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v0 .. v16}, Lh1/I;-><init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;IILh1/d;JLh1/I$b;JIILzc/w;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;II)V
    .locals 17
    .param p1    # Ljava/util/UUID;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lh1/I$c;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/util/Set;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Landroidx/work/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Landroidx/work/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/UUID;",
            "Lh1/I$c;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Landroidx/work/b;",
            "Landroidx/work/b;",
            "II)V"
        }
    .end annotation

    .annotation build Lxc/i;
    .end annotation

    .line 5
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    const-string v8, "id"

    move-object/from16 v9, p1

    invoke-static {v9, v8}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "state"

    move-object/from16 v9, p2

    invoke-static {v9, v8}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "tags"

    move-object/from16 v9, p3

    invoke-static {v9, v8}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "outputData"

    move-object/from16 v9, p4

    invoke-static {v9, v8}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "progress"

    move-object/from16 v9, p5

    invoke-static {v9, v8}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v15, 0xf80

    const/16 v16, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v0 .. v16}, Lh1/I;-><init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;IILh1/d;JLh1/I$b;JIILzc/w;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;IILh1/d;)V
    .locals 17
    .param p1    # Ljava/util/UUID;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lh1/I$c;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/util/Set;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Landroidx/work/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Landroidx/work/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p8    # Lh1/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/UUID;",
            "Lh1/I$c;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Landroidx/work/b;",
            "Landroidx/work/b;",
            "II",
            "Lh1/d;",
            ")V"
        }
    .end annotation

    .annotation build Lxc/i;
    .end annotation

    .line 6
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    move-object/from16 v8, p8

    const-string v9, "id"

    move-object/from16 v10, p1

    invoke-static {v10, v9}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "state"

    move-object/from16 v10, p2

    invoke-static {v10, v9}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "tags"

    move-object/from16 v10, p3

    invoke-static {v10, v9}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "outputData"

    move-object/from16 v10, p4

    invoke-static {v10, v9}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "progress"

    move-object/from16 v10, p5

    invoke-static {v10, v9}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "constraints"

    move-object/from16 v10, p8

    invoke-static {v10, v9}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v15, 0xf00

    const/16 v16, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v0 .. v16}, Lh1/I;-><init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;IILh1/d;JLh1/I$b;JIILzc/w;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;IILh1/d;J)V
    .locals 17
    .param p1    # Ljava/util/UUID;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lh1/I$c;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/util/Set;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Landroidx/work/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Landroidx/work/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p8    # Lh1/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/UUID;",
            "Lh1/I$c;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Landroidx/work/b;",
            "Landroidx/work/b;",
            "II",
            "Lh1/d;",
            "J)V"
        }
    .end annotation

    .annotation build Lxc/i;
    .end annotation

    .line 7
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    move-object/from16 v8, p8

    move-wide/from16 v9, p9

    const-string v11, "id"

    move-object/from16 v12, p1

    invoke-static {v12, v11}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "state"

    move-object/from16 v12, p2

    invoke-static {v12, v11}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "tags"

    move-object/from16 v12, p3

    invoke-static {v12, v11}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "outputData"

    move-object/from16 v12, p4

    invoke-static {v12, v11}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "progress"

    move-object/from16 v12, p5

    invoke-static {v12, v11}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "constraints"

    move-object/from16 v12, p8

    invoke-static {v12, v11}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v15, 0xe00

    const/16 v16, 0x0

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v0 .. v16}, Lh1/I;-><init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;IILh1/d;JLh1/I$b;JIILzc/w;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;IILh1/d;JLh1/I$b;)V
    .locals 17
    .param p1    # Ljava/util/UUID;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lh1/I$c;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/util/Set;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Landroidx/work/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Landroidx/work/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p8    # Lh1/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p11    # Lh1/I$b;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/UUID;",
            "Lh1/I$c;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Landroidx/work/b;",
            "Landroidx/work/b;",
            "II",
            "Lh1/d;",
            "J",
            "Lh1/I$b;",
            ")V"
        }
    .end annotation

    .annotation build Lxc/i;
    .end annotation

    .line 8
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    move-object/from16 v8, p8

    move-wide/from16 v9, p9

    move-object/from16 v11, p11

    const-string v12, "id"

    move-object/from16 v13, p1

    invoke-static {v13, v12}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "state"

    move-object/from16 v13, p2

    invoke-static {v13, v12}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "tags"

    move-object/from16 v13, p3

    invoke-static {v13, v12}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "outputData"

    move-object/from16 v13, p4

    invoke-static {v13, v12}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "progress"

    move-object/from16 v13, p5

    invoke-static {v13, v12}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "constraints"

    move-object/from16 v13, p8

    invoke-static {v13, v12}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v15, 0xc00

    const/16 v16, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v0 .. v16}, Lh1/I;-><init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;IILh1/d;JLh1/I$b;JIILzc/w;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;IILh1/d;JLh1/I$b;J)V
    .locals 17
    .param p1    # Ljava/util/UUID;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lh1/I$c;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/util/Set;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Landroidx/work/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Landroidx/work/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p8    # Lh1/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p11    # Lh1/I$b;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/UUID;",
            "Lh1/I$c;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Landroidx/work/b;",
            "Landroidx/work/b;",
            "II",
            "Lh1/d;",
            "J",
            "Lh1/I$b;",
            "J)V"
        }
    .end annotation

    .annotation build Lxc/i;
    .end annotation

    .line 9
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    move-object/from16 v8, p8

    move-wide/from16 v9, p9

    move-object/from16 v11, p11

    move-wide/from16 v12, p12

    const-string v14, "id"

    move-object/from16 v15, p1

    invoke-static {v15, v14}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v14, "state"

    move-object/from16 v15, p2

    invoke-static {v15, v14}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v14, "tags"

    move-object/from16 v15, p3

    invoke-static {v15, v14}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v14, "outputData"

    move-object/from16 v15, p4

    invoke-static {v15, v14}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v14, "progress"

    move-object/from16 v15, p5

    invoke-static {v15, v14}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v14, "constraints"

    move-object/from16 v15, p8

    invoke-static {v15, v14}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v15, 0x800

    const/16 v16, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v0 .. v16}, Lh1/I;-><init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;IILh1/d;JLh1/I$b;JIILzc/w;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;IILh1/d;JLh1/I$b;JI)V
    .locals 1
    .param p1    # Ljava/util/UUID;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lh1/I$c;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/util/Set;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Landroidx/work/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Landroidx/work/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p8    # Lh1/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p11    # Lh1/I$b;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/UUID;",
            "Lh1/I$c;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Landroidx/work/b;",
            "Landroidx/work/b;",
            "II",
            "Lh1/d;",
            "J",
            "Lh1/I$b;",
            "JI)V"
        }
    .end annotation

    .annotation build Lxc/i;
    .end annotation

    .line 10
    const-string v0, "id"

    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "state"

    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tags"

    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "outputData"

    invoke-static {p4, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "progress"

    invoke-static {p5, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "constraints"

    invoke-static {p8, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    iput-object p1, p0, Lh1/I;->a:Ljava/util/UUID;

    .line 13
    iput-object p2, p0, Lh1/I;->b:Lh1/I$c;

    .line 14
    iput-object p3, p0, Lh1/I;->c:Ljava/util/Set;

    .line 15
    iput-object p4, p0, Lh1/I;->d:Landroidx/work/b;

    .line 16
    iput-object p5, p0, Lh1/I;->e:Landroidx/work/b;

    .line 17
    iput p6, p0, Lh1/I;->f:I

    .line 18
    iput p7, p0, Lh1/I;->g:I

    .line 19
    iput-object p8, p0, Lh1/I;->h:Lh1/d;

    .line 20
    iput-wide p9, p0, Lh1/I;->i:J

    .line 21
    iput-object p11, p0, Lh1/I;->j:Lh1/I$b;

    .line 22
    iput-wide p12, p0, Lh1/I;->k:J

    .line 23
    iput p14, p0, Lh1/I;->l:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;IILh1/d;JLh1/I$b;JIILzc/w;)V
    .locals 18

    .line 24
    move/from16 v0, p15

    and-int/lit8 v1, v0, 0x8

    .line 25
    const-string v2, "EMPTY"

    if-eqz v1, :cond_0

    .line 26
    sget-object v1, Landroidx/work/b;->c:Landroidx/work/b;

    invoke-static {v1, v2}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v7, v1

    goto :goto_0

    :cond_0
    move-object/from16 v7, p4

    :goto_0
    and-int/lit8 v1, v0, 0x10

    if-eqz v1, :cond_1

    .line 27
    sget-object v1, Landroidx/work/b;->c:Landroidx/work/b;

    invoke-static {v1, v2}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v8, v1

    goto :goto_1

    :cond_1
    move-object/from16 v8, p5

    :goto_1
    and-int/lit8 v1, v0, 0x20

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    const/4 v9, 0x0

    goto :goto_2

    :cond_2
    move/from16 v9, p6

    :goto_2
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_3

    const/4 v10, 0x0

    goto :goto_3

    :cond_3
    move/from16 v10, p7

    :goto_3
    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_4

    .line 28
    sget-object v1, Lh1/d;->j:Lh1/d;

    move-object v11, v1

    goto :goto_4

    :cond_4
    move-object/from16 v11, p8

    :goto_4
    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_5

    const-wide/16 v1, 0x0

    move-wide v12, v1

    goto :goto_5

    :cond_5
    move-wide/from16 v12, p9

    :goto_5
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_6

    const/4 v1, 0x0

    move-object v14, v1

    goto :goto_6

    :cond_6
    move-object/from16 v14, p11

    :goto_6
    and-int/lit16 v1, v0, 0x400

    if-eqz v1, :cond_7

    const-wide v1, 0x7fffffffffffffffL

    move-wide v15, v1

    goto :goto_7

    :cond_7
    move-wide/from16 v15, p12

    :goto_7
    and-int/lit16 v0, v0, 0x800

    if-eqz v0, :cond_8

    const/16 v0, -0x100

    const/16 v17, -0x100

    goto :goto_8

    :cond_8
    move/from16 v17, p14

    :goto_8
    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move-object/from16 v5, p2

    move-object/from16 v6, p3

    .line 29
    invoke-direct/range {v3 .. v17}, Lh1/I;-><init>(Ljava/util/UUID;Lh1/I$c;Ljava/util/Set;Landroidx/work/b;Landroidx/work/b;IILh1/d;JLh1/I$b;JI)V

    return-void
.end method


# virtual methods
.method public final a()Lh1/d;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Lh1/I;->h:Lh1/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()I
    .locals 1

    .line 1
    iget v0, p0, Lh1/I;->g:I

    .line 2
    .line 3
    return v0
.end method

.method public final c()Ljava/util/UUID;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Lh1/I;->a:Ljava/util/UUID;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lh1/I;->i:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final e()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lh1/I;->k:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 6
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_d

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-class v2, Lh1/I;

    .line 13
    .line 14
    invoke-static {v2, v1}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    check-cast p1, Lh1/I;

    .line 22
    .line 23
    iget v1, p0, Lh1/I;->f:I

    .line 24
    .line 25
    iget v2, p1, Lh1/I;->f:I

    .line 26
    .line 27
    if-eq v1, v2, :cond_2

    .line 28
    .line 29
    return v0

    .line 30
    :cond_2
    iget v1, p0, Lh1/I;->g:I

    .line 31
    .line 32
    iget v2, p1, Lh1/I;->g:I

    .line 33
    .line 34
    if-eq v1, v2, :cond_3

    .line 35
    .line 36
    return v0

    .line 37
    :cond_3
    iget-object v1, p0, Lh1/I;->a:Ljava/util/UUID;

    .line 38
    .line 39
    iget-object v2, p1, Lh1/I;->a:Ljava/util/UUID;

    .line 40
    .line 41
    invoke-static {v1, v2}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_4

    .line 46
    .line 47
    return v0

    .line 48
    :cond_4
    iget-object v1, p0, Lh1/I;->b:Lh1/I$c;

    .line 49
    .line 50
    iget-object v2, p1, Lh1/I;->b:Lh1/I$c;

    .line 51
    .line 52
    if-eq v1, v2, :cond_5

    .line 53
    .line 54
    return v0

    .line 55
    :cond_5
    iget-object v1, p0, Lh1/I;->d:Landroidx/work/b;

    .line 56
    .line 57
    iget-object v2, p1, Lh1/I;->d:Landroidx/work/b;

    .line 58
    .line 59
    invoke-static {v1, v2}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-nez v1, :cond_6

    .line 64
    .line 65
    return v0

    .line 66
    :cond_6
    iget-object v1, p0, Lh1/I;->h:Lh1/d;

    .line 67
    .line 68
    iget-object v2, p1, Lh1/I;->h:Lh1/d;

    .line 69
    .line 70
    invoke-static {v1, v2}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-nez v1, :cond_7

    .line 75
    .line 76
    return v0

    .line 77
    :cond_7
    iget-wide v1, p0, Lh1/I;->i:J

    .line 78
    .line 79
    iget-wide v3, p1, Lh1/I;->i:J

    .line 80
    .line 81
    cmp-long v5, v1, v3

    .line 82
    .line 83
    if-eqz v5, :cond_8

    .line 84
    .line 85
    return v0

    .line 86
    :cond_8
    iget-object v1, p0, Lh1/I;->j:Lh1/I$b;

    .line 87
    .line 88
    iget-object v2, p1, Lh1/I;->j:Lh1/I$b;

    .line 89
    .line 90
    invoke-static {v1, v2}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-nez v1, :cond_9

    .line 95
    .line 96
    return v0

    .line 97
    :cond_9
    iget-wide v1, p0, Lh1/I;->k:J

    .line 98
    .line 99
    iget-wide v3, p1, Lh1/I;->k:J

    .line 100
    .line 101
    cmp-long v5, v1, v3

    .line 102
    .line 103
    if-eqz v5, :cond_a

    .line 104
    .line 105
    return v0

    .line 106
    :cond_a
    iget v1, p0, Lh1/I;->l:I

    .line 107
    .line 108
    iget v2, p1, Lh1/I;->l:I

    .line 109
    .line 110
    if-eq v1, v2, :cond_b

    .line 111
    .line 112
    return v0

    .line 113
    :cond_b
    iget-object v1, p0, Lh1/I;->c:Ljava/util/Set;

    .line 114
    .line 115
    iget-object v2, p1, Lh1/I;->c:Ljava/util/Set;

    .line 116
    .line 117
    invoke-static {v1, v2}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-nez v1, :cond_c

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_c
    iget-object v0, p0, Lh1/I;->e:Landroidx/work/b;

    .line 125
    .line 126
    iget-object p1, p1, Lh1/I;->e:Landroidx/work/b;

    .line 127
    .line 128
    invoke-static {v0, p1}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    :cond_d
    :goto_0
    return v0
.end method

.method public final f()Landroidx/work/b;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Lh1/I;->d:Landroidx/work/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Lh1/I$b;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, Lh1/I;->j:Lh1/I$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()Landroidx/work/b;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Lh1/I;->e:Landroidx/work/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lh1/I;->a:Ljava/util/UUID;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/UUID;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lh1/I;->b:Lh1/I$c;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v0, v1

    .line 16
    mul-int/lit8 v0, v0, 0x1f

    .line 17
    .line 18
    iget-object v1, p0, Lh1/I;->d:Landroidx/work/b;

    .line 19
    .line 20
    invoke-virtual {v1}, Landroidx/work/b;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    add-int/2addr v0, v1

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 26
    .line 27
    iget-object v1, p0, Lh1/I;->c:Ljava/util/Set;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    add-int/2addr v0, v1

    .line 34
    mul-int/lit8 v0, v0, 0x1f

    .line 35
    .line 36
    iget-object v1, p0, Lh1/I;->e:Landroidx/work/b;

    .line 37
    .line 38
    invoke-virtual {v1}, Landroidx/work/b;->hashCode()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    add-int/2addr v0, v1

    .line 43
    mul-int/lit8 v0, v0, 0x1f

    .line 44
    .line 45
    iget v1, p0, Lh1/I;->f:I

    .line 46
    .line 47
    add-int/2addr v0, v1

    .line 48
    mul-int/lit8 v0, v0, 0x1f

    .line 49
    .line 50
    iget v1, p0, Lh1/I;->g:I

    .line 51
    .line 52
    add-int/2addr v0, v1

    .line 53
    mul-int/lit8 v0, v0, 0x1f

    .line 54
    .line 55
    iget-object v1, p0, Lh1/I;->h:Lh1/d;

    .line 56
    .line 57
    invoke-virtual {v1}, Lh1/d;->hashCode()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    add-int/2addr v0, v1

    .line 62
    mul-int/lit8 v0, v0, 0x1f

    .line 63
    .line 64
    iget-wide v1, p0, Lh1/I;->i:J

    .line 65
    .line 66
    invoke-static {v1, v2}, Lh1/H;->a(J)I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    add-int/2addr v0, v1

    .line 71
    mul-int/lit8 v0, v0, 0x1f

    .line 72
    .line 73
    iget-object v1, p0, Lh1/I;->j:Lh1/I$b;

    .line 74
    .line 75
    if-eqz v1, :cond_0

    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    goto :goto_0

    .line 82
    :cond_0
    const/4 v1, 0x0

    .line 83
    :goto_0
    add-int/2addr v0, v1

    .line 84
    mul-int/lit8 v0, v0, 0x1f

    .line 85
    .line 86
    iget-wide v1, p0, Lh1/I;->k:J

    .line 87
    .line 88
    invoke-static {v1, v2}, Lh1/H;->a(J)I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    add-int/2addr v0, v1

    .line 93
    mul-int/lit8 v0, v0, 0x1f

    .line 94
    .line 95
    iget v1, p0, Lh1/I;->l:I

    .line 96
    .line 97
    add-int/2addr v0, v1

    .line 98
    return v0
.end method

.method public final i()I
    .locals 1
    .annotation build Lf/G;
        from = 0x0L
    .end annotation

    .line 1
    iget v0, p0, Lh1/I;->f:I

    .line 2
    .line 3
    return v0
.end method

.method public final j()Lh1/I$c;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Lh1/I;->b:Lh1/I$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1
    .annotation build Lf/X;
        value = 0x1f
    .end annotation

    .line 1
    iget v0, p0, Lh1/I;->l:I

    .line 2
    .line 3
    return v0
.end method

.method public final l()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Lh1/I;->c:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "WorkInfo{id=\'"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lh1/I;->a:Ljava/util/UUID;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "\', state="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lh1/I;->b:Lh1/I$c;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", outputData="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lh1/I;->d:Landroidx/work/b;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ", tags="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lh1/I;->c:Ljava/util/Set;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, ", progress="

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lh1/I;->e:Landroidx/work/b;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v1, ", runAttemptCount="

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    iget v1, p0, Lh1/I;->f:I

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v1, ", generation="

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    iget v1, p0, Lh1/I;->g:I

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v1, ", constraints="

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    iget-object v1, p0, Lh1/I;->h:Lh1/d;

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string v1, ", initialDelayMillis="

    .line 87
    .line 88
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    iget-wide v1, p0, Lh1/I;->i:J

    .line 92
    .line 93
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string v1, ", periodicityInfo="

    .line 97
    .line 98
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    iget-object v1, p0, Lh1/I;->j:Lh1/I$b;

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string v1, ", nextScheduleTimeMillis="

    .line 107
    .line 108
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    iget-wide v1, p0, Lh1/I;->k:J

    .line 112
    .line 113
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v1, "}, stopReason="

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    iget v1, p0, Lh1/I;->l:I

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    return-object v0
.end method
