.class public final Lcom/apple/android/music/collection2/fragment/q;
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
.field public final synthetic a:Lv7/F;

.field public final synthetic b:LB7/c;

.field public final synthetic c:Lmh/w;

.field public final synthetic d:Lz0/t0;


# direct methods
.method public constructor <init>(Lv7/F;LB7/c;Lmh/w;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/q;->a:Lv7/F;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection2/fragment/q;->b:LB7/c;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection2/fragment/q;->c:Lmh/w;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection2/fragment/q;->d:Lz0/t0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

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
    invoke-interface {v4}, Lz0/n;->j()Z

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
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    sget p1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 27
    .line 28
    iget-object p1, p0, Lcom/apple/android/music/collection2/fragment/q;->d:Lz0/t0;

    .line 29
    .line 30
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    move-object v1, p1

    .line 35
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 36
    .line 37
    iget-object v0, p0, Lcom/apple/android/music/collection2/fragment/q;->a:Lv7/F;

    .line 38
    .line 39
    iget-object v3, p0, Lcom/apple/android/music/collection2/fragment/q;->c:Lmh/w;

    .line 40
    .line 41
    const/16 v5, 0x180

    .line 42
    .line 43
    iget-object v2, p0, Lcom/apple/android/music/collection2/fragment/q;->b:LB7/c;

    .line 44
    .line 45
    invoke-static/range {v0 .. v5}, Lv7/r;->a(Lv7/F;Lcom/apple/android/music/collection/mediaapi/viewmodel/b;LB7/c;Lmh/w;Lz0/n;I)V

    .line 46
    .line 47
    .line 48
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-object p0
.end method
