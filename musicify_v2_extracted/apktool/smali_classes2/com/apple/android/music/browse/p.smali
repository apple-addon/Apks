.class public final Lcom/apple/android/music/browse/p;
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
.field public final synthetic a:Leightbitlab/com/blurview/BlurTarget;

.field public final synthetic b:Lcom/apple/android/music/browse/TopChartsFragment;


# direct methods
.method public constructor <init>(Leightbitlab/com/blurview/BlurTarget;Lcom/apple/android/music/browse/TopChartsFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/browse/p;->a:Leightbitlab/com/blurview/BlurTarget;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/browse/p;->b:Lcom/apple/android/music/browse/TopChartsFragment;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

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
    new-instance p2, Lcom/apple/android/music/browse/o;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/music/browse/p;->b:Lcom/apple/android/music/browse/TopChartsFragment;

    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/browse/p;->a:Leightbitlab/com/blurview/BlurTarget;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-direct {p2, p0, v1, v0}, Lcom/apple/android/music/browse/o;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    const p0, -0x5f28c27a

    .line 36
    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    invoke-static {p0, v0, p2, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const/16 p2, 0x30

    .line 44
    .line 45
    invoke-static {v1, p0, p1, p2, v0}, Lbc/e;->b(ZLH0/h;Lz0/n;II)V

    .line 46
    .line 47
    .line 48
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-object p0
.end method
