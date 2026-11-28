.class public final synthetic Lw0/C5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lk0/e;

.field public final synthetic b:LO0/i$a;

.field public final synthetic c:Z

.field public final synthetic d:Lz1/X;

.field public final synthetic e:Lw0/J5$b;

.field public final synthetic f:LH0/h;

.field public final synthetic g:Lb0/T0;

.field public final synthetic h:Lk0/d$b;

.field public final synthetic j:LK/p1;

.field public final synthetic k:LV0/f0;

.field public final synthetic l:Lw0/u5;

.field public final synthetic x:LS/T0;


# direct methods
.method public synthetic constructor <init>(Lk0/e;LO0/i$a;ZLz1/X;Lw0/J5$b;LH0/h;Lb0/T0;Lk0/d$b;LK/p1;LV0/f0;Lw0/u5;LS/T0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/C5;->a:Lk0/e;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/C5;->b:LO0/i$a;

    .line 7
    .line 8
    iput-boolean p3, p0, Lw0/C5;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lw0/C5;->d:Lz1/X;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/C5;->e:Lw0/J5$b;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/C5;->f:LH0/h;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/C5;->g:Lb0/T0;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/C5;->h:Lk0/d$b;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/C5;->j:LK/p1;

    .line 21
    .line 22
    iput-object p10, p0, Lw0/C5;->k:LV0/f0;

    .line 23
    .line 24
    iput-object p11, p0, Lw0/C5;->l:Lw0/u5;

    .line 25
    .line 26
    iput-object p12, p0, Lw0/C5;->x:LS/T0;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v12, p1

    .line 2
    check-cast v12, Lz0/n;

    .line 3
    .line 4
    move-object/from16 v0, p2

    .line 5
    .line 6
    check-cast v0, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const v0, 0xc00001

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 15
    .line 16
    .line 17
    move-result v13

    .line 18
    iget-object v6, p0, Lw0/C5;->g:Lb0/T0;

    .line 19
    .line 20
    iget-object v10, p0, Lw0/C5;->l:Lw0/u5;

    .line 21
    .line 22
    iget-object v11, p0, Lw0/C5;->x:LS/T0;

    .line 23
    .line 24
    iget-object v0, p0, Lw0/C5;->a:Lk0/e;

    .line 25
    .line 26
    iget-object v1, p0, Lw0/C5;->b:LO0/i$a;

    .line 27
    .line 28
    iget-boolean v2, p0, Lw0/C5;->c:Z

    .line 29
    .line 30
    iget-object v3, p0, Lw0/C5;->d:Lz1/X;

    .line 31
    .line 32
    iget-object v4, p0, Lw0/C5;->e:Lw0/J5$b;

    .line 33
    .line 34
    iget-object v5, p0, Lw0/C5;->f:LH0/h;

    .line 35
    .line 36
    iget-object v7, p0, Lw0/C5;->h:Lk0/d$b;

    .line 37
    .line 38
    iget-object v8, p0, Lw0/C5;->j:LK/p1;

    .line 39
    .line 40
    iget-object v9, p0, Lw0/C5;->k:LV0/f0;

    .line 41
    .line 42
    invoke-static/range {v0 .. v13}, Lw0/I5;->b(Lk0/e;LO0/i$a;ZLz1/X;Lw0/J5$b;LH0/h;Lb0/T0;Lk0/d$b;LK/p1;LV0/f0;Lw0/u5;LS/T0;Lz0/n;I)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0
.end method
