.class public final LM3/f;
.super LM3/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM3/f$c;,
        LM3/f$a;,
        LM3/f$b;
    }
.end annotation


# static fields
.field public static final p:LM3/f;


# instance fields
.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/net/Uri;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LM3/f$c;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LM3/f$a;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LM3/f$a;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LM3/f$a;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LM3/f$a;",
            ">;"
        }
    .end annotation
.end field

.field public final j:Lz3/r;

.field public final k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz3/r;",
            ">;"
        }
    .end annotation
.end field

.field public final l:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final m:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz3/p;",
            ">;"
        }
    .end annotation
.end field

.field public final n:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LM3/f$b;",
            ">;"
        }
    .end annotation
.end field

.field public final o:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LM3/f;

    .line 2
    .line 3
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 4
    .line 5
    sget-object v2, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 6
    .line 7
    invoke-direct {v0, v1, v1}, LM3/f;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LM3/f;->p:LM3/f;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lz3/r;Ljava/util/List;ZLjava/util/Map;Ljava/util/List;Ljava/util/List;J)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "LM3/f$c;",
            ">;",
            "Ljava/util/List<",
            "LM3/f$a;",
            ">;",
            "Ljava/util/List<",
            "LM3/f$a;",
            ">;",
            "Ljava/util/List<",
            "LM3/f$a;",
            ">;",
            "Ljava/util/List<",
            "LM3/f$a;",
            ">;",
            "Lz3/r;",
            "Ljava/util/List<",
            "Lz3/r;",
            ">;Z",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Lz3/p;",
            ">;",
            "Ljava/util/List<",
            "LM3/f$b;",
            ">;J)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2, p10}, LM3/g;-><init>(Ljava/lang/String;Ljava/util/List;Z)V

    .line 3
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    const/4 p2, 0x0

    .line 4
    :goto_0
    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result p10

    if-ge p2, p10, :cond_1

    .line 5
    invoke-interface {p3, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p10

    check-cast p10, LM3/f$c;

    iget-object p10, p10, LM3/f$c;->a:Landroid/net/Uri;

    .line 6
    invoke-virtual {p1, p10}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p1, p10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    .line 8
    :cond_1
    invoke-static {p1, p4}, LM3/f;->a(Ljava/util/ArrayList;Ljava/util/List;)V

    .line 9
    invoke-static {p1, p5}, LM3/f;->a(Ljava/util/ArrayList;Ljava/util/List;)V

    .line 10
    invoke-static {p1, p6}, LM3/f;->a(Ljava/util/ArrayList;Ljava/util/List;)V

    .line 11
    invoke-static {p1, p7}, LM3/f;->a(Ljava/util/ArrayList;Ljava/util/List;)V

    .line 12
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LM3/f;->d:Ljava/util/List;

    .line 13
    invoke-static {p3}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LM3/f;->e:Ljava/util/List;

    .line 14
    invoke-static {p4}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LM3/f;->f:Ljava/util/List;

    .line 15
    invoke-static {p5}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LM3/f;->g:Ljava/util/List;

    .line 16
    invoke-static {p6}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LM3/f;->h:Ljava/util/List;

    .line 17
    invoke-static {p7}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LM3/f;->i:Ljava/util/List;

    .line 18
    iput-object p8, p0, LM3/f;->j:Lz3/r;

    if-eqz p9, :cond_2

    .line 19
    invoke-static {p9}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    goto :goto_1

    :cond_2
    const/4 p1, 0x0

    :goto_1
    iput-object p1, p0, LM3/f;->k:Ljava/util/List;

    .line 20
    invoke-static {p11}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, LM3/f;->l:Ljava/util/Map;

    .line 21
    invoke-static {p12}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LM3/f;->m:Ljava/util/List;

    .line 22
    invoke-static {p13}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LM3/f;->n:Ljava/util/List;

    move-wide p1, p14

    .line 23
    iput-wide p1, p0, LM3/f;->o:J

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Ljava/util/List;)V
    .locals 16

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    sget-object v11, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    const-wide v14, -0x7fffffffffffffffL    # -4.9E-324

    .line 1
    const-string v1, ""

    const/4 v8, 0x0

    const/4 v10, 0x0

    move-object v4, v2

    move-object v5, v2

    move-object v6, v2

    move-object v7, v2

    move-object v12, v2

    move-object v13, v2

    move-object/from16 v0, p0

    move-object/from16 v3, p1

    move-object/from16 v9, p2

    invoke-direct/range {v0 .. v15}, LM3/f;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lz3/r;Ljava/util/List;ZLjava/util/Map;Ljava/util/List;Ljava/util/List;J)V

    return-void
.end method

.method public static a(Ljava/util/ArrayList;Ljava/util/List;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_1

    .line 7
    .line 8
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, LM3/f$a;

    .line 13
    .line 14
    iget-object v1, v1, LM3/f$a;->a:Landroid/net/Uri;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method

.method public static b(Ljava/util/List;ILjava/util/List;)Ljava/util/ArrayList;
    .locals 7

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    move v2, v1

    .line 12
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-ge v2, v3, :cond_2

    .line 17
    .line 18
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    move v4, v1

    .line 23
    :goto_1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    if-ge v4, v5, :cond_1

    .line 28
    .line 29
    invoke-interface {p2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    check-cast v5, Lz3/I;

    .line 34
    .line 35
    iget v6, v5, Lz3/I;->b:I

    .line 36
    .line 37
    if-ne v6, p1, :cond_0

    .line 38
    .line 39
    iget v5, v5, Lz3/I;->c:I

    .line 40
    .line 41
    if-ne v5, v2, :cond_0

    .line 42
    .line 43
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    return-object v0
.end method


# virtual methods
.method public final copy(Ljava/util/List;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    new-instance v2, LM3/f;

    .line 6
    .line 7
    iget-object v3, v0, LM3/f;->e:Ljava/util/List;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-static {v3, v4, v1}, LM3/f;->b(Ljava/util/List;ILjava/util/List;)Ljava/util/ArrayList;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    sget-object v4, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 15
    .line 16
    iget-object v5, v0, LM3/f;->g:Ljava/util/List;

    .line 17
    .line 18
    const/4 v6, 0x1

    .line 19
    invoke-static {v5, v6, v1}, LM3/f;->b(Ljava/util/List;ILjava/util/List;)Ljava/util/ArrayList;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    iget-object v6, v0, LM3/f;->h:Ljava/util/List;

    .line 24
    .line 25
    const/4 v7, 0x2

    .line 26
    invoke-static {v6, v7, v1}, LM3/f;->b(Ljava/util/List;ILjava/util/List;)Ljava/util/ArrayList;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    iget-object v13, v0, LM3/f;->n:Ljava/util/List;

    .line 31
    .line 32
    iget-wide v14, v0, LM3/f;->o:J

    .line 33
    .line 34
    iget-object v1, v0, LM3/g;->a:Ljava/lang/String;

    .line 35
    .line 36
    move-object v7, v2

    .line 37
    iget-object v2, v0, LM3/g;->b:Ljava/util/List;

    .line 38
    .line 39
    iget-object v8, v0, LM3/f;->j:Lz3/r;

    .line 40
    .line 41
    iget-object v9, v0, LM3/f;->k:Ljava/util/List;

    .line 42
    .line 43
    iget-boolean v10, v0, LM3/g;->c:Z

    .line 44
    .line 45
    iget-object v11, v0, LM3/f;->l:Ljava/util/Map;

    .line 46
    .line 47
    iget-object v12, v0, LM3/f;->m:Ljava/util/List;

    .line 48
    .line 49
    move-object v0, v7

    .line 50
    move-object v7, v4

    .line 51
    invoke-direct/range {v0 .. v15}, LM3/f;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lz3/r;Ljava/util/List;ZLjava/util/Map;Ljava/util/List;Ljava/util/List;J)V

    .line 52
    .line 53
    .line 54
    return-object v0
.end method
