.class public final synthetic Lw0/k1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lui/f;

.field public final synthetic b:Lx0/M;

.field public final synthetic c:Lx0/P;

.field public final synthetic d:Ljava/lang/Long;

.field public final synthetic e:Ljava/lang/Long;

.field public final synthetic f:Loi/l;

.field public final synthetic g:Lx0/L;

.field public final synthetic h:Lw0/H0;

.field public final synthetic j:Lw0/Z3;

.field public final synthetic k:Lw0/F0;

.field public final synthetic l:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Lui/f;Lx0/M;Lx0/P;Ljava/lang/Long;Ljava/lang/Long;Loi/l;Lx0/L;Lw0/H0;Lw0/Z3;Lw0/F0;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/k1;->a:Lui/f;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/k1;->b:Lx0/M;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/k1;->c:Lx0/P;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/k1;->d:Ljava/lang/Long;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/k1;->e:Ljava/lang/Long;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/k1;->f:Loi/l;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/k1;->g:Lx0/L;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/k1;->h:Lw0/H0;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/k1;->j:Lw0/Z3;

    .line 21
    .line 22
    iput-object p10, p0, Lw0/k1;->k:Lw0/F0;

    .line 23
    .line 24
    iput-object p11, p0, Lw0/k1;->l:Ljava/util/List;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    check-cast p1, LU/E;

    .line 2
    .line 3
    sget v0, Lw0/U0;->a:F

    .line 4
    .line 5
    iget-object v0, p0, Lw0/k1;->a:Lui/f;

    .line 6
    .line 7
    iget v1, v0, Lui/d;->b:I

    .line 8
    .line 9
    iget v0, v0, Lui/d;->a:I

    .line 10
    .line 11
    sub-int/2addr v1, v0

    .line 12
    const/4 v0, 0x1

    .line 13
    add-int/2addr v1, v0

    .line 14
    mul-int/lit8 v1, v1, 0xc

    .line 15
    .line 16
    new-instance v2, Lw0/m1;

    .line 17
    .line 18
    iget-object v11, p0, Lw0/k1;->k:Lw0/F0;

    .line 19
    .line 20
    iget-object v12, p0, Lw0/k1;->l:Ljava/util/List;

    .line 21
    .line 22
    iget-object v3, p0, Lw0/k1;->b:Lx0/M;

    .line 23
    .line 24
    iget-object v4, p0, Lw0/k1;->c:Lx0/P;

    .line 25
    .line 26
    iget-object v5, p0, Lw0/k1;->d:Ljava/lang/Long;

    .line 27
    .line 28
    iget-object v6, p0, Lw0/k1;->e:Ljava/lang/Long;

    .line 29
    .line 30
    iget-object v7, p0, Lw0/k1;->f:Loi/l;

    .line 31
    .line 32
    iget-object v8, p0, Lw0/k1;->g:Lx0/L;

    .line 33
    .line 34
    iget-object v9, p0, Lw0/k1;->h:Lw0/H0;

    .line 35
    .line 36
    iget-object v10, p0, Lw0/k1;->j:Lw0/Z3;

    .line 37
    .line 38
    invoke-direct/range {v2 .. v12}, Lw0/m1;-><init>(Lx0/M;Lx0/P;Ljava/lang/Long;Ljava/lang/Long;Loi/l;Lx0/L;Lw0/H0;Lw0/Z3;Lw0/F0;Ljava/util/List;)V

    .line 39
    .line 40
    .line 41
    new-instance p0, LH0/h;

    .line 42
    .line 43
    const v3, 0x28ab97da

    .line 44
    .line 45
    .line 46
    invoke-direct {p0, v3, v2, v0}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 47
    .line 48
    .line 49
    const/4 v0, 0x6

    .line 50
    const/4 v2, 0x0

    .line 51
    invoke-static {p1, v1, v2, p0, v0}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 52
    .line 53
    .line 54
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0
.end method
