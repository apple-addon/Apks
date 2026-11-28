.class public final Lcom/apple/android/music/library3/z0;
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

.field public final synthetic b:LU1/j$b;

.field public final synthetic c:LU1/g;

.field public final synthetic d:LU1/j$a;


# direct methods
.method public constructor <init>(LU1/g;LU1/j$a;LU1/j$b;LU1/j$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/library3/z0;->a:LU1/j$b;

    .line 5
    .line 6
    iput-object p4, p0, Lcom/apple/android/music/library3/z0;->b:LU1/j$b;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/apple/android/music/library3/z0;->c:LU1/g;

    .line 9
    .line 10
    iput-object p2, p0, Lcom/apple/android/music/library3/z0;->d:LU1/j$a;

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
    iget-object v1, p0, Lcom/apple/android/music/library3/z0;->a:LU1/j$b;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/library3/z0;->b:LU1/j$b;

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    const/16 v5, 0x7c

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-static/range {v0 .. v5}, LU1/f;->c(LU1/f;LU1/j$b;LU1/j$b;FFI)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/apple/android/music/library3/z0;->c:LU1/g;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/apple/android/music/library3/z0;->d:LU1/j$a;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    const/16 v6, 0x7c

    .line 26
    .line 27
    iget-object v1, p1, LU1/g;->g:LU1/j$a;

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    const/4 v5, 0x0

    .line 31
    invoke-static/range {v0 .. v6}, LU1/f;->b(LU1/f;LU1/j$a;LU1/j$a;FFFI)V

    .line 32
    .line 33
    .line 34
    new-instance p0, LU1/w;

    .line 35
    .line 36
    const-string p1, "spread"

    .line 37
    .line 38
    invoke-direct {p0, p1}, LU1/w;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p0}, LU1/f;->d(LU1/w;)V

    .line 42
    .line 43
    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0
.end method
