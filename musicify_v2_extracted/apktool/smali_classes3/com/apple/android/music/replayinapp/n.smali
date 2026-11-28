.class public final Lcom/apple/android/music/replayinapp/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/replayinapp/r;

.field public final synthetic b:Lwa/B0;

.field public final synthetic c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lwa/B0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/replayinapp/r;Lwa/B0;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/replayinapp/r;",
            "Lwa/B0;",
            "Loi/l<",
            "-",
            "Lwa/B0;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/n;->a:Lcom/apple/android/music/replayinapp/r;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/replayinapp/n;->b:Lwa/B0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/replayinapp/n;->c:Loi/l;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    const-string v0, "$this$item"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    and-int/lit8 p1, p3, 0x11

    .line 17
    .line 18
    const/16 p3, 0x10

    .line 19
    .line 20
    if-ne p1, p3, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {p2}, Lz0/n;->I()V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/replayinapp/n;->a:Lcom/apple/android/music/replayinapp/r;

    .line 34
    .line 35
    check-cast p1, Lcom/apple/android/music/replayinapp/r$c;

    .line 36
    .line 37
    const/4 p3, 0x0

    .line 38
    iget-object v0, p0, Lcom/apple/android/music/replayinapp/n;->b:Lwa/B0;

    .line 39
    .line 40
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/n;->c:Loi/l;

    .line 41
    .line 42
    invoke-static {p1, v0, p0, p2, p3}, Lcom/apple/android/music/replayinapp/p;->a(Lcom/apple/android/music/replayinapp/r$c;Lwa/B0;Loi/l;Lz0/n;I)V

    .line 43
    .line 44
    .line 45
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0
.end method
