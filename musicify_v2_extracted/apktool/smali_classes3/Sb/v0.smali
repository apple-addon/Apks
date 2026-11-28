.class public final LSb/v0;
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

.field public final synthetic b:LU1/j$a;

.field public final synthetic c:LU1/j$a;

.field public final synthetic d:Z


# direct methods
.method public constructor <init>(LU1/j$b;LU1/j$a;LU1/j$a;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/v0;->a:LU1/j$b;

    .line 5
    .line 6
    iput-object p2, p0, LSb/v0;->b:LU1/j$a;

    .line 7
    .line 8
    iput-object p3, p0, LSb/v0;->c:LU1/j$a;

    .line 9
    .line 10
    iput-boolean p4, p0, LSb/v0;->d:Z

    .line 11
    .line 12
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
    iget-object p1, p0, LSb/v0;->a:LU1/j$b;

    .line 10
    .line 11
    const/4 v1, 0x6

    .line 12
    iget-object v2, v0, LU1/f;->d:LU1/t;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-static {v2, p1, v3, v1}, LU1/I;->a(LU1/I;LU1/j$b;FI)V

    .line 16
    .line 17
    .line 18
    iget-boolean p1, p0, LSb/v0;->d:Z

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    :goto_0
    move v5, v3

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    const/high16 v3, 0x3f000000    # 0.5f

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object v1, p0, LSb/v0;->b:LU1/j$a;

    .line 28
    .line 29
    iget-object v2, p0, LSb/v0;->c:LU1/j$a;

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    const/16 v6, 0x3c

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-static/range {v0 .. v6}, LU1/f;->b(LU1/f;LU1/j$a;LU1/j$a;FFFI)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
