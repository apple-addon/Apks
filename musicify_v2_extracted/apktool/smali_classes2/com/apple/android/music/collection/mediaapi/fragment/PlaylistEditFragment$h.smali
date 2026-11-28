.class public final Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$h;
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
.field public final synthetic a:Lz0/D1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/D1<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Lz0/D1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/D1<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lz0/t0;


# direct methods
.method public constructor <init>(Lz0/D1;Lz0/t0;Lz0/D1;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$h;->a:Lz0/D1;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$h;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$h;->c:Lz0/D1;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$h;->d:Lz0/t0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v6}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 27
    .line 28
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$h;->a:Lz0/D1;

    .line 29
    .line 30
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    sget-object v2, LTa/j;->a:LH/N0;

    .line 41
    .line 42
    sget-object v3, LTa/j;->b:LH/P0;

    .line 43
    .line 44
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/k1;

    .line 45
    .line 46
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$h;->b:Lz0/t0;

    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$h;->c:Lz0/D1;

    .line 49
    .line 50
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$h;->d:Lz0/t0;

    .line 51
    .line 52
    invoke-direct {p1, p2, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/k1;-><init>(Lz0/t0;Lz0/t0;Lz0/D1;)V

    .line 53
    .line 54
    .line 55
    const p0, 0xff16712

    .line 56
    .line 57
    .line 58
    const/4 p2, 0x1

    .line 59
    invoke-static {p0, p2, p1, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    const v7, 0x30d80

    .line 64
    .line 65
    .line 66
    const/16 v8, 0x12

    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    const/4 v4, 0x0

    .line 70
    invoke-static/range {v0 .. v8}, LH/S;->d(ZLO0/i;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;II)V

    .line 71
    .line 72
    .line 73
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0
.end method
