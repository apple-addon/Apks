.class public final LSb/x0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "LU1/f;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LU1/j$a;

.field public final synthetic b:LU1/j$a;

.field public final synthetic c:F

.field public final synthetic d:LU1/j$b;

.field public final synthetic e:LU1/j$b;

.field public final synthetic f:F


# direct methods
.method public constructor <init>(LU1/j$a;LU1/j$a;FLU1/j$b;LU1/j$b;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/x0;->a:LU1/j$a;

    .line 5
    .line 6
    iput-object p2, p0, LSb/x0;->b:LU1/j$a;

    .line 7
    .line 8
    iput p3, p0, LSb/x0;->c:F

    .line 9
    .line 10
    iput-object p4, p0, LSb/x0;->d:LU1/j$b;

    .line 11
    .line 12
    iput-object p5, p0, LSb/x0;->e:LU1/j$b;

    .line 13
    .line 14
    iput p6, p0, LSb/x0;->f:F

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LU1/f;

    .line 3
    .line 4
    const-string p1, "$this$constrainAs"

    .line 5
    .line 6
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object v2, p0, LSb/x0;->b:LU1/j$a;

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    const/16 v6, 0x78

    .line 13
    .line 14
    iget-object v1, p0, LSb/x0;->a:LU1/j$a;

    .line 15
    .line 16
    iget v3, p0, LSb/x0;->c:F

    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    invoke-static/range {v0 .. v6}, LU1/f;->b(LU1/f;LU1/j$a;LU1/j$a;FFFI)V

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, LSb/x0;->e:LU1/j$b;

    .line 23
    .line 24
    const/16 v5, 0x78

    .line 25
    .line 26
    iget-object v1, p0, LSb/x0;->d:LU1/j$b;

    .line 27
    .line 28
    iget v3, p0, LSb/x0;->f:F

    .line 29
    .line 30
    invoke-static/range {v0 .. v5}, LU1/f;->c(LU1/f;LU1/j$b;LU1/j$b;FFI)V

    .line 31
    .line 32
    .line 33
    new-instance p0, LU1/w;

    .line 34
    .line 35
    const-string p1, "spread"

    .line 36
    .line 37
    invoke-direct {p0, p1}, LU1/w;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, p0}, LU1/f;->d(LU1/w;)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0
.end method
