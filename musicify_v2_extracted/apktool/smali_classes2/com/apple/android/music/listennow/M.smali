.class public final Lcom/apple/android/music/listennow/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowFragment;

.field public final synthetic b:Lq8/L4;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/listennow/ListenNowFragment;Lq8/L4;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/M;->a:Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/M;->b:Lq8/L4;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 p2, p2, 0x3

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p2, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    sget-object p2, LRb/n;->i:Lz0/E1;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/music/listennow/M;->a:Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 28
    .line 29
    invoke-virtual {p2, v0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    sget-object v0, LRb/n;->a:Lz0/E1;

    .line 34
    .line 35
    iget-object p0, p0, Lcom/apple/android/music/listennow/M;->b:Lq8/L4;

    .line 36
    .line 37
    iget-object p0, p0, Lq8/L4;->X:Leightbitlab/com/blurview/BlurTarget;

    .line 38
    .line 39
    invoke-virtual {v0, p0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    filled-new-array {p2, p0}, [Lz0/P0;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    sget-object p2, Lcom/apple/android/music/listennow/a;->a:LH0/h;

    .line 48
    .line 49
    const/16 v0, 0x38

    .line 50
    .line 51
    invoke-static {p0, p2, p1, v0}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 52
    .line 53
    .line 54
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0
.end method
