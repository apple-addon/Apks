.class public final Lb0/y1;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb0/y1$a;
    }
.end annotation


# instance fields
.field public final a:Lb0/U0;

.field public final b:Lp0/p0;

.field public final c:LE1/L;

.field public final d:Z

.field public final e:Z

.field public final f:Lp0/z0;

.field public final g:LE1/B;

.field public final h:Lb0/Z1;

.field public final i:Lb0/D0;

.field public final j:Lb0/P0$a;

.field public final k:LU5/V;

.field public final l:I


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lb0/U0;Lp0/p0;LE1/L;ZZLp0/z0;LE1/B;Lb0/Z1;Lb0/D0;LU5/V;I)V
    .locals 1

    .line 1
    sget-object v0, Lb0/P0;->a:Lb0/P0$a;

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lb0/y1;->a:Lb0/U0;

    .line 4
    iput-object p2, p0, Lb0/y1;->b:Lp0/p0;

    .line 5
    iput-object p3, p0, Lb0/y1;->c:LE1/L;

    .line 6
    iput-boolean p4, p0, Lb0/y1;->d:Z

    .line 7
    iput-boolean p5, p0, Lb0/y1;->e:Z

    .line 8
    iput-object p6, p0, Lb0/y1;->f:Lp0/z0;

    .line 9
    iput-object p7, p0, Lb0/y1;->g:LE1/B;

    .line 10
    iput-object p8, p0, Lb0/y1;->h:Lb0/Z1;

    .line 11
    iput-object p9, p0, Lb0/y1;->i:Lb0/D0;

    .line 12
    iput-object v0, p0, Lb0/y1;->j:Lb0/P0$a;

    .line 13
    iput-object p10, p0, Lb0/y1;->k:LU5/V;

    .line 14
    iput p11, p0, Lb0/y1;->l:I

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LE1/j;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb0/y1;->a:Lb0/U0;

    .line 2
    .line 3
    iget-object v0, v0, Lb0/U0;->d:LE1/l;

    .line 4
    .line 5
    check-cast p1, Ljava/util/Collection;

    .line 6
    .line 7
    invoke-static {p1}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance v1, LE1/n;

    .line 12
    .line 13
    invoke-direct {v1}, LE1/n;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {p1, v2, v1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, LE1/l;->a(Ljava/util/List;)LE1/L;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object p0, p0, Lb0/y1;->k:LU5/V;

    .line 25
    .line 26
    invoke-virtual {p0, p1}, LU5/V;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    return-void
.end method
