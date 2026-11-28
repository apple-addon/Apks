.class public final LSb/w0;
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
.field public final synthetic a:LU1/j$b;

.field public final synthetic b:LU1/g;

.field public final synthetic c:F

.field public final synthetic d:Z

.field public final synthetic e:F

.field public final synthetic f:LU1/j$a;

.field public final synthetic g:LU1/j$a;


# direct methods
.method public constructor <init>(LU1/j$b;LU1/g;FZFLU1/j$a;LU1/j$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/w0;->a:LU1/j$b;

    .line 5
    .line 6
    iput-object p2, p0, LSb/w0;->b:LU1/g;

    .line 7
    .line 8
    iput p3, p0, LSb/w0;->c:F

    .line 9
    .line 10
    iput-boolean p4, p0, LSb/w0;->d:Z

    .line 11
    .line 12
    iput p5, p0, LSb/w0;->e:F

    .line 13
    .line 14
    iput-object p6, p0, LSb/w0;->f:LU1/j$a;

    .line 15
    .line 16
    iput-object p7, p0, LSb/w0;->g:LU1/j$a;

    .line 17
    .line 18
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
    iget-object p1, p0, LSb/w0;->b:LU1/g;

    .line 10
    .line 11
    iget-boolean v1, p0, LSb/w0;->d:Z

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget v1, p0, LSb/w0;->e:F

    .line 16
    .line 17
    :goto_0
    move v4, v1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    int-to-float v1, v1

    .line 21
    goto :goto_0

    .line 22
    :goto_1
    iget v3, p0, LSb/w0;->c:F

    .line 23
    .line 24
    const/16 v5, 0x70

    .line 25
    .line 26
    iget-object v1, p0, LSb/w0;->a:LU1/j$b;

    .line 27
    .line 28
    iget-object v2, p1, LU1/g;->d:LU1/j$b;

    .line 29
    .line 30
    invoke-static/range {v0 .. v5}, LU1/f;->c(LU1/f;LU1/j$b;LU1/j$b;FFI)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, LSb/w0;->f:LU1/j$a;

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    const/16 v6, 0x3c

    .line 37
    .line 38
    iget-object v2, p0, LSb/w0;->g:LU1/j$a;

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    const/4 v5, 0x0

    .line 42
    invoke-static/range {v0 .. v6}, LU1/f;->b(LU1/f;LU1/j$a;LU1/j$a;FFFI)V

    .line 43
    .line 44
    .line 45
    new-instance p0, LU1/w;

    .line 46
    .line 47
    const-string p1, "spread"

    .line 48
    .line 49
    invoke-direct {p0, p1}, LU1/w;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, p0}, LU1/f;->d(LU1/w;)V

    .line 53
    .line 54
    .line 55
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0
.end method
