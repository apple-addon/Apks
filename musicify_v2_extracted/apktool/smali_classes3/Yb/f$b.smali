.class public final LYb/f$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LYb/f;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:LYb/f;


# direct methods
.method public constructor <init>(LYb/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LYb/f$b;->a:LYb/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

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
    sget-object p2, Lcom/apple/android/music/player/e;->g:LQj/l0;

    .line 26
    .line 27
    invoke-static {p2, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    sget-object v0, LRb/n;->g:Lz0/E1;

    .line 32
    .line 33
    iget-object p0, p0, LYb/f$b;->a:LYb/f;

    .line 34
    .line 35
    invoke-virtual {v0, p0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sget-object v1, LRb/n;->i:Lz0/E1;

    .line 40
    .line 41
    invoke-virtual {v1, p0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    sget-object v2, LRb/n;->j:Lz0/E1;

    .line 46
    .line 47
    invoke-static {p0}, LYb/f;->access$getMotionManagerRegistry$p(LYb/f;)LY7/b;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v2, v3}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    sget-object v3, LRb/n;->m:Lz0/E1;

    .line 56
    .line 57
    invoke-virtual {p0}, LYb/f;->getScrollToTopSignal()LQj/i0;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    invoke-virtual {v3, v4}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    sget-object v4, LRb/n;->k:Lz0/T;

    .line 66
    .line 67
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    check-cast p2, Lcom/apple/android/music/player/a;

    .line 72
    .line 73
    invoke-virtual {v4, p2}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    filled-new-array {v0, v1, v2, v3, p2}, [Lz0/P0;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    new-instance v0, LYb/h;

    .line 82
    .line 83
    invoke-direct {v0, p0}, LYb/h;-><init>(LYb/f;)V

    .line 84
    .line 85
    .line 86
    const p0, -0x2d6ccb07

    .line 87
    .line 88
    .line 89
    const/4 v1, 0x1

    .line 90
    invoke-static {p0, v1, v0, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    const/16 v0, 0x38

    .line 95
    .line 96
    invoke-static {p2, p0, p1, v0}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 97
    .line 98
    .line 99
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    return-object p0
.end method
