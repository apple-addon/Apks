.class public final Lo1/C$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo1/C;->z(J)Lm1/y0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lm1/b0;

.field public final b:I

.field public final c:I


# direct methods
.method public constructor <init>(Lm1/b0;Lo1/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo1/C$b;->a:Lm1/b0;

    .line 5
    .line 6
    iget-object p1, p2, Lo1/C;->B0:Lo1/C$a;

    .line 7
    .line 8
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget p1, p1, Lm1/y0;->a:I

    .line 12
    .line 13
    iput p1, p0, Lo1/C$b;->b:I

    .line 14
    .line 15
    iget-object p1, p2, Lo1/C;->B0:Lo1/C$a;

    .line 16
    .line 17
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget p1, p1, Lm1/y0;->b:I

    .line 21
    .line 22
    iput p1, p0, Lo1/C$b;->c:I

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, Lo1/C$b;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget p0, p0, Lo1/C$b;->b:I

    .line 2
    .line 3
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
    iget-object p0, p0, Lo1/C$b;->a:Lm1/b0;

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
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/C$b;->a:Lm1/b0;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/b0;->n()V

    .line 4
    .line 5
    .line 6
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
    iget-object p0, p0, Lo1/C$b;->a:Lm1/b0;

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
