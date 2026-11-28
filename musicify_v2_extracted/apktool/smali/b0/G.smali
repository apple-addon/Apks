.class public final synthetic Lb0/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Ll0/m1;

.field public final synthetic b:Lb0/b1;

.field public final synthetic c:Lm0/q;

.field public final synthetic d:Ld1/a;

.field public final synthetic e:Lp1/l0;

.field public final synthetic f:Lb0/I;

.field public final synthetic g:LO1/c;

.field public final synthetic h:Z

.field public final synthetic j:Z


# direct methods
.method public synthetic constructor <init>(Ll0/m1;Lb0/b1;Lm0/q;Ld1/a;Lp1/l0;Lb0/I;LO1/c;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/G;->a:Ll0/m1;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/G;->b:Lb0/b1;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/G;->c:Lm0/q;

    .line 9
    .line 10
    iput-object p4, p0, Lb0/G;->d:Ld1/a;

    .line 11
    .line 12
    iput-object p5, p0, Lb0/G;->e:Lp1/l0;

    .line 13
    .line 14
    iput-object p6, p0, Lb0/G;->f:Lb0/I;

    .line 15
    .line 16
    iput-object p7, p0, Lb0/G;->g:LO1/c;

    .line 17
    .line 18
    iput-boolean p8, p0, Lb0/G;->h:Z

    .line 19
    .line 20
    iput-boolean p9, p0, Lb0/G;->j:Z

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lb0/G;->a:Ll0/m1;

    .line 2
    .line 3
    iget-object v1, p0, Lb0/G;->b:Lb0/b1;

    .line 4
    .line 5
    iput-object v1, v0, Ll0/m1;->b:Lb0/b1;

    .line 6
    .line 7
    iget-object v0, p0, Lb0/G;->c:Lm0/q;

    .line 8
    .line 9
    iget-boolean v1, p0, Lb0/G;->h:Z

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    iget-object v2, v0, Lm0/q;->f:Lh0/q;

    .line 14
    .line 15
    invoke-virtual {v2}, Lh0/q;->a()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v2, p0, Lb0/G;->d:Ld1/a;

    .line 19
    .line 20
    iput-object v2, v0, Lm0/q;->k:Ld1/a;

    .line 21
    .line 22
    iget-object v2, p0, Lb0/G;->e:Lp1/l0;

    .line 23
    .line 24
    iput-object v2, v0, Lm0/q;->i:Lp1/l0;

    .line 25
    .line 26
    iget-object v2, p0, Lb0/G;->g:LO1/c;

    .line 27
    .line 28
    iput-object v2, v0, Lm0/q;->c:LO1/c;

    .line 29
    .line 30
    iput-boolean v1, v0, Lm0/q;->j:Z

    .line 31
    .line 32
    iget-boolean p0, p0, Lb0/G;->j:Z

    .line 33
    .line 34
    iput-boolean p0, v0, Lm0/q;->e:Z

    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
