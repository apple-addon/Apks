.class public final Lm1/S$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm1/S;->h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lm1/b0;

.field public final synthetic b:Lm1/P;

.field public final synthetic c:I

.field public final synthetic d:Lm1/b0;


# direct methods
.method public constructor <init>(Lm1/b0;Lm1/P;ILm1/b0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lm1/S$b;->b:Lm1/P;

    .line 5
    .line 6
    iput p3, p0, Lm1/S$b;->c:I

    .line 7
    .line 8
    iput-object p4, p0, Lm1/S$b;->d:Lm1/b0;

    .line 9
    .line 10
    iput-object p1, p0, Lm1/S$b;->a:Lm1/b0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final e()I
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/S$b;->a:Lm1/b0;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/b0;->e()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/S$b;->a:Lm1/b0;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/b0;->g()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final j()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lm1/a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lm1/S$b;->a:Lm1/b0;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/b0;->j()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final n()V
    .locals 2

    .line 1
    iget-object v0, p0, Lm1/S$b;->b:Lm1/P;

    .line 2
    .line 3
    iget v1, p0, Lm1/S$b;->c:I

    .line 4
    .line 5
    iput v1, v0, Lm1/P;->d:I

    .line 6
    .line 7
    iget-object p0, p0, Lm1/S$b;->d:Lm1/b0;

    .line 8
    .line 9
    invoke-interface {p0}, Lm1/b0;->n()V

    .line 10
    .line 11
    .line 12
    iget-object p0, v0, Lm1/P;->a:Lo1/E;

    .line 13
    .line 14
    iget-object p0, p0, Lo1/E;->j:Lo1/E;

    .line 15
    .line 16
    if-nez p0, :cond_0

    .line 17
    .line 18
    iget p0, v0, Lm1/P;->d:I

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lm1/P;->h(I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final o()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Lm1/H0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lm1/S$b;->a:Lm1/b0;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/b0;->o()Loi/l;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
