.class public final Lcom/apple/android/music/library3/k0;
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


# direct methods
.method public constructor <init>(LU1/j$b;LU1/j$a;LU1/j$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/k0;->a:LU1/j$b;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/k0;->b:LU1/j$a;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/k0;->c:LU1/j$a;

    .line 9
    .line 10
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
    iget-object p1, p0, Lcom/apple/android/music/library3/k0;->a:LU1/j$b;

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
    iget-object v1, p0, Lcom/apple/android/music/library3/k0;->b:LU1/j$a;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/apple/android/music/library3/k0;->c:LU1/j$a;

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    const/16 v6, 0x3c

    .line 24
    .line 25
    const/4 v5, 0x0

    .line 26
    invoke-static/range {v0 .. v6}, LU1/f;->b(LU1/f;LU1/j$a;LU1/j$a;FFFI)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0
.end method
