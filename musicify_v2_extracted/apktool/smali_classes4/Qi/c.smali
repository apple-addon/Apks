.class public final LQi/c;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ltj/c;

.field public final b:LJi/d;

.field public final c:LJi/g;

.field public final d:LWi/m;

.field public final e:LOi/n$a;

.field public final f:LJi/i;

.field public final g:LOi/j$a;

.field public final h:LOi/i;

.field public final i:LW/K;

.field public final j:LJi/k;

.field public final k:Lsa/d;

.field public final l:LWi/z;

.field public final m:LEi/e0$a;

.field public final n:LMi/b;

.field public final o:LHi/N;

.field public final p:LBi/r;

.field public final q:LNi/c;

.field public final r:LVi/Y;

.field public final s:LNi/p;

.field public final t:LQi/d;

.field public final u:Lvj/o;

.field public final v:LNi/w;

.field public final w:LRe/M;

.field public final x:Llj/d;


# direct methods
.method public constructor <init>(Ltj/c;LJi/d;LJi/g;LWi/m;LOi/n$a;LJi/i;LOi/i;LW/K;LJi/k;Lsa/d;LWi/z;LEi/e0$a;LMi/b;LHi/N;LBi/r;LNi/c;LVi/Y;LNi/p;LQi/d;Lvj/o;LNi/w;LRe/M;)V
    .locals 17

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v11, p11

    move-object/from16 v12, p12

    move-object/from16 v13, p13

    move-object/from16 v14, p14

    move-object/from16 v15, p15

    sget-object v0, LOi/j;->a:LOi/j$a;

    .line 1
    sget-object v16, Llj/d;->a:Llj/d$a;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v16, v0

    .line 2
    const-string v0, "storageManager"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "finder"

    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kotlinClassFinder"

    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deserializedDescriptorResolver"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "signaturePropagator"

    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorReporter"

    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaPropertyInitializerEvaluator"

    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "samConversionResolver"

    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sourceElementFactory"

    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "moduleClassResolver"

    invoke-static {v10, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "packagePartProvider"

    invoke-static {v11, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "supertypeLoopChecker"

    invoke-static {v12, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lookupTracker"

    invoke-static {v13, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "module"

    invoke-static {v14, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reflectionTypes"

    invoke-static {v15, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "annotationTypeQualifierResolver"

    move-object/from16 v15, p16

    invoke-static {v15, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "signatureEnhancement"

    move-object/from16 v15, p17

    invoke-static {v15, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaClassesTracker"

    move-object/from16 v15, p18

    invoke-static {v15, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "settings"

    move-object/from16 v15, p19

    invoke-static {v15, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kotlinTypeChecker"

    move-object/from16 v15, p20

    invoke-static {v15, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaTypeEnhancementState"

    move-object/from16 v15, p21

    invoke-static {v15, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaModuleResolver"

    move-object/from16 v15, p22

    invoke-static {v15, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "syntheticPartsProvider"

    sget-object v15, Llj/d$a;->b:Llj/a;

    invoke-static {v15, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v0, p0

    .line 4
    iput-object v1, v0, LQi/c;->a:Ltj/c;

    .line 5
    iput-object v2, v0, LQi/c;->b:LJi/d;

    .line 6
    iput-object v3, v0, LQi/c;->c:LJi/g;

    .line 7
    iput-object v4, v0, LQi/c;->d:LWi/m;

    .line 8
    iput-object v5, v0, LQi/c;->e:LOi/n$a;

    .line 9
    iput-object v6, v0, LQi/c;->f:LJi/i;

    move-object/from16 v1, v16

    .line 10
    iput-object v1, v0, LQi/c;->g:LOi/j$a;

    .line 11
    iput-object v7, v0, LQi/c;->h:LOi/i;

    .line 12
    iput-object v8, v0, LQi/c;->i:LW/K;

    .line 13
    iput-object v9, v0, LQi/c;->j:LJi/k;

    .line 14
    iput-object v10, v0, LQi/c;->k:Lsa/d;

    .line 15
    iput-object v11, v0, LQi/c;->l:LWi/z;

    .line 16
    iput-object v12, v0, LQi/c;->m:LEi/e0$a;

    .line 17
    iput-object v13, v0, LQi/c;->n:LMi/b;

    .line 18
    iput-object v14, v0, LQi/c;->o:LHi/N;

    move-object/from16 v1, p15

    .line 19
    iput-object v1, v0, LQi/c;->p:LBi/r;

    move-object/from16 v1, p16

    .line 20
    iput-object v1, v0, LQi/c;->q:LNi/c;

    move-object/from16 v1, p17

    .line 21
    iput-object v1, v0, LQi/c;->r:LVi/Y;

    move-object/from16 v1, p18

    .line 22
    iput-object v1, v0, LQi/c;->s:LNi/p;

    move-object/from16 v1, p19

    .line 23
    iput-object v1, v0, LQi/c;->t:LQi/d;

    move-object/from16 v1, p20

    .line 24
    iput-object v1, v0, LQi/c;->u:Lvj/o;

    move-object/from16 v1, p21

    .line 25
    iput-object v1, v0, LQi/c;->v:LNi/w;

    move-object/from16 v1, p22

    .line 26
    iput-object v1, v0, LQi/c;->w:LRe/M;

    .line 27
    iput-object v15, v0, LQi/c;->x:Llj/d;

    return-void
.end method
