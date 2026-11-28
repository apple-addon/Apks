.class public final Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->v1(Loi/l;ILz0/n;I)V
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
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:Lz0/D1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/D1<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lz0/t0;Lz0/D1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$i;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$i;->b:Lz0/D1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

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
    goto :goto_3

    .line 25
    :cond_1
    :goto_0
    sget-object p2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 26
    .line 27
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$i;->a:Lz0/t0;

    .line 28
    .line 29
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    check-cast p2, LK6/b;

    .line 34
    .line 35
    if-nez p2, :cond_2

    .line 36
    .line 37
    goto :goto_3

    .line 38
    :cond_2
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 39
    .line 40
    sget v1, Lcom/apple/android/music/ui/modal/L;->j:F

    .line 41
    .line 42
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$i;->b:Lz0/D1;

    .line 43
    .line 44
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Ljava/lang/Boolean;

    .line 49
    .line 50
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    const/4 v6, 0x0

    .line 55
    if-eqz p0, :cond_3

    .line 56
    .line 57
    int-to-float p0, v6

    .line 58
    :goto_1
    move v2, p0

    .line 59
    goto :goto_2

    .line 60
    :cond_3
    sget p0, Lcom/apple/android/music/ui/modal/L;->e:F

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :goto_2
    const/4 v4, 0x0

    .line 64
    const/16 v5, 0x8

    .line 65
    .line 66
    move v3, v1

    .line 67
    invoke-static/range {v0 .. v5}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-static {p0, p2, p1, v6}, Ls7/J;->a(LO0/i;LK6/b;Lz0/n;I)V

    .line 72
    .line 73
    .line 74
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0
.end method
