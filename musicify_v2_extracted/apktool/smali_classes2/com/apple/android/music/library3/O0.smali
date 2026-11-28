.class public final Lcom/apple/android/music/library3/O0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LV/v;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LQ7/e;

.field public final synthetic b:LU5/x;

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/fragment/U0;

.field public final synthetic d:LX/g;


# direct methods
.method public constructor <init>(LQ7/e;LU5/x;Lcom/apple/android/music/collection/mediaapi/fragment/U0;LX/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/O0;->a:LQ7/e;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/O0;->b:LU5/x;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/O0;->c:Lcom/apple/android/music/collection/mediaapi/fragment/U0;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library3/O0;->d:LX/g;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LV/v;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "$this$item"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/library3/O0;->d:LX/g;

    .line 35
    .line 36
    iget-object v1, p0, Lcom/apple/android/music/library3/O0;->b:LU5/x;

    .line 37
    .line 38
    iget-object v2, p0, Lcom/apple/android/music/library3/O0;->c:Lcom/apple/android/music/collection/mediaapi/fragment/U0;

    .line 39
    .line 40
    iget-object v0, p0, Lcom/apple/android/music/library3/O0;->a:LQ7/e;

    .line 41
    .line 42
    const/4 v5, 0x0

    .line 43
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/library3/v0;->b(LQ7/e;LU5/x;Lcom/apple/android/music/collection/mediaapi/fragment/U0;LX/g;Lz0/n;I)V

    .line 44
    .line 45
    .line 46
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0
.end method
