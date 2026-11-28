.class public final LSb/s0;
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
.field public final synthetic a:F


# direct methods
.method public constructor <init>(F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LSb/s0;->a:F

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LU1/f;

    .line 2
    .line 3
    const-string v0, "$this$constrainAs"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, LU1/f;->c:LU1/g;

    .line 9
    .line 10
    iget-object v1, v0, LU1/g;->e:LU1/j$a;

    .line 11
    .line 12
    iget-object v2, p1, LU1/f;->e:LU1/i;

    .line 13
    .line 14
    iget p0, p0, LSb/s0;->a:F

    .line 15
    .line 16
    const/4 v3, 0x4

    .line 17
    invoke-static {v2, v1, p0, v3}, LU1/z;->b(LU1/z;LU1/j$a;FI)V

    .line 18
    .line 19
    .line 20
    iget-object v0, v0, LU1/g;->f:LU1/j$b;

    .line 21
    .line 22
    iget-object p1, p1, LU1/f;->f:LU1/t;

    .line 23
    .line 24
    invoke-static {p1, v0, p0, v3}, LU1/I;->a(LU1/I;LU1/j$b;FI)V

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method
