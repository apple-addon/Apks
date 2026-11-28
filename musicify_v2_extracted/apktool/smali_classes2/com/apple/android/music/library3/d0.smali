.class public final Lcom/apple/android/music/library3/d0;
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


# static fields
.field public static final a:Lcom/apple/android/music/library3/d0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/library3/d0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/library3/d0;->a:Lcom/apple/android/music/library3/d0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LU1/f;

    .line 2
    .line 3
    const-string p0, "$this$constrainAs"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p1, LU1/f;->c:LU1/g;

    .line 9
    .line 10
    iget-object v0, p0, LU1/g;->e:LU1/j$a;

    .line 11
    .line 12
    iget-object v1, p1, LU1/f;->e:LU1/i;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x6

    .line 16
    invoke-static {v1, v0, v2, v3}, LU1/z;->b(LU1/z;LU1/j$a;FI)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, LU1/g;->f:LU1/j$b;

    .line 20
    .line 21
    iget-object p1, p1, LU1/f;->f:LU1/t;

    .line 22
    .line 23
    invoke-static {p1, p0, v2, v3}, LU1/I;->a(LU1/I;LU1/j$b;FI)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
