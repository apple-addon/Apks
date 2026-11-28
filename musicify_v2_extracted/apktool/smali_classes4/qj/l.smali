.class public final Lqj/l;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ltj/c;

.field public final b:LEi/D;

.field public final c:Lqj/m;

.field public final d:Lqj/i;

.field public final e:Lqj/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqj/d<",
            "LFi/b;",
            "Lij/g<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final f:LEi/O;

.field public final g:Lqj/v;

.field public final h:Lqj/r;

.field public final i:LMi/b;

.field public final j:Lqj/s;

.field public final k:Ljava/lang/Iterable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Iterable<",
            "LGi/b;",
            ">;"
        }
    .end annotation
.end field

.field public final l:LEi/H;

.field public final m:Lqj/k$a;

.field public final n:LGi/a;

.field public final o:LGi/c;

.field public final p:Lej/f;

.field public final q:Lvj/n;

.field public final r:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Luj/V;",
            ">;"
        }
    .end annotation
.end field

.field public final s:Lqj/q;

.field public final t:Lqj/j;


# direct methods
.method public constructor <init>(Ltj/c;LEi/D;Lcom/google/android/gms/internal/cast/B0;Lqj/e;LEi/O;Ljava/lang/Iterable;LEi/H;LGi/a;LGi/c;Lej/f;Lvj/o;LW/K;I)V
    .locals 17

    sget-object v6, Lqj/r;->a:Lqj/r$a;

    sget-object v7, Lqj/s$a;->a:Lqj/s$a;

    sget-object v0, Lqj/u;->a:Lqj/u;

    const/high16 v1, 0x10000

    and-int v1, p13, v1

    if-eqz v1, :cond_0

    .line 22
    sget-object v1, Lvj/n;->b:Lvj/n$a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    sget-object v1, Lvj/n$a;->b:Lvj/o;

    move-object v13, v1

    goto :goto_0

    :cond_0
    move-object/from16 v13, p11

    .line 24
    :goto_0
    sget-object v1, Luj/m;->a:Luj/m;

    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v15

    const/high16 v1, 0x80000

    and-int v1, p13, v1

    if-eqz v1, :cond_1

    .line 25
    sget-object v0, Lqj/q$a;->a:Lqj/q$a;

    :cond_1
    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v8, p6

    move-object/from16 v9, p7

    move-object/from16 v10, p8

    move-object/from16 v11, p9

    move-object/from16 v12, p10

    move-object/from16 v14, p12

    move-object/from16 v16, v0

    move-object/from16 v0, p0

    .line 26
    invoke-direct/range {v0 .. v16}, Lqj/l;-><init>(Ltj/c;LEi/D;Lqj/i;Lqj/d;LEi/O;Lqj/r;Lqj/s;Ljava/lang/Iterable;LEi/H;LGi/a;LGi/c;Lej/f;Lvj/n;LW/K;Ljava/util/List;Lqj/q;)V

    return-void
.end method

.method public constructor <init>(Ltj/c;LEi/D;Lqj/i;Lqj/d;LEi/O;Lqj/r;Lqj/s;Ljava/lang/Iterable;LEi/H;LGi/a;LGi/c;Lej/f;Lvj/n;LW/K;Ljava/util/List;Lqj/q;)V
    .locals 11

    move-object/from16 v0, p8

    move-object/from16 v1, p10

    move-object/from16 v2, p11

    move-object/from16 v3, p12

    move-object/from16 v4, p13

    move-object/from16 v5, p16

    sget-object v6, Lqj/m;->a:Lqj/m;

    sget-object v7, Lqj/v;->a:Lqj/v;

    sget-object v8, LMi/b;->a:LMi/b;

    sget-object v9, Lqj/k;->a:Lqj/k$a;

    const-string v10, "moduleDescriptor"

    invoke-static {p2, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "fictitiousClassDescriptorFactories"

    invoke-static {v0, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "additionalClassPartsProvider"

    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "platformDependentDeclarationFilter"

    invoke-static {v2, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "extensionRegistryLite"

    invoke-static {v3, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "kotlinTypeChecker"

    invoke-static {v4, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "enumEntriesDeserializationSupport"

    invoke-static {v5, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lqj/l;->a:Ltj/c;

    .line 3
    iput-object p2, p0, Lqj/l;->b:LEi/D;

    .line 4
    iput-object v6, p0, Lqj/l;->c:Lqj/m;

    .line 5
    iput-object p3, p0, Lqj/l;->d:Lqj/i;

    .line 6
    iput-object p4, p0, Lqj/l;->e:Lqj/d;

    move-object/from16 p1, p5

    .line 7
    iput-object p1, p0, Lqj/l;->f:LEi/O;

    .line 8
    iput-object v7, p0, Lqj/l;->g:Lqj/v;

    move-object/from16 p1, p6

    .line 9
    iput-object p1, p0, Lqj/l;->h:Lqj/r;

    .line 10
    iput-object v8, p0, Lqj/l;->i:LMi/b;

    move-object/from16 p1, p7

    .line 11
    iput-object p1, p0, Lqj/l;->j:Lqj/s;

    .line 12
    iput-object v0, p0, Lqj/l;->k:Ljava/lang/Iterable;

    move-object/from16 p1, p9

    .line 13
    iput-object p1, p0, Lqj/l;->l:LEi/H;

    .line 14
    iput-object v9, p0, Lqj/l;->m:Lqj/k$a;

    .line 15
    iput-object v1, p0, Lqj/l;->n:LGi/a;

    .line 16
    iput-object v2, p0, Lqj/l;->o:LGi/c;

    .line 17
    iput-object v3, p0, Lqj/l;->p:Lej/f;

    .line 18
    iput-object v4, p0, Lqj/l;->q:Lvj/n;

    move-object/from16 p1, p15

    .line 19
    iput-object p1, p0, Lqj/l;->r:Ljava/util/List;

    .line 20
    iput-object v5, p0, Lqj/l;->s:Lqj/q;

    .line 21
    new-instance p1, Lqj/j;

    invoke-direct {p1, p0}, Lqj/j;-><init>(Lqj/l;)V

    iput-object p1, p0, Lqj/l;->t:Lqj/j;

    return-void
.end method


# virtual methods
.method public final a(LEi/I;Laj/c;Laj/g;Laj/h;Laj/a;LWi/p;)Lqj/n;
    .locals 11

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "nameResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "metadataVersion"

    .line 12
    .line 13
    move-object/from16 v7, p5

    .line 14
    .line 15
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance v1, Lqj/n;

    .line 19
    .line 20
    sget-object v10, Lbi/x;->a:Lbi/x;

    .line 21
    .line 22
    const/4 v9, 0x0

    .line 23
    move-object v2, p0

    .line 24
    move-object v4, p1

    .line 25
    move-object v3, p2

    .line 26
    move-object v5, p3

    .line 27
    move-object v6, p4

    .line 28
    move-object/from16 v8, p6

    .line 29
    .line 30
    invoke-direct/range {v1 .. v10}, Lqj/n;-><init>(Lqj/l;Laj/c;LEi/k;Laj/g;Laj/h;Laj/a;LWi/p;Lqj/N;Ljava/util/List;)V

    .line 31
    .line 32
    .line 33
    return-object v1
.end method

.method public final b(Ldj/b;)LEi/e;
    .locals 1

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lqj/j;->c:Ljava/util/Set;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iget-object p0, p0, Lqj/l;->t:Lqj/j;

    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, Lqj/j;->a(Ldj/b;Lqj/h;)LEi/e;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
