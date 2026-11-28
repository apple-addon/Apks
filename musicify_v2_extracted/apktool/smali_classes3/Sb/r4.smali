.class public final synthetic LSb/r4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LSb/r4;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/r4;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LSb/r4;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LSb/r4;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LSb/r4;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, v0, LSb/r4;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, v0, LSb/r4;->c:Ljava/lang/Object;

    .line 8
    .line 9
    iget v0, v0, LSb/r4;->a:I

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    sget v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 15
    .line 16
    check-cast v3, Lcom/apple/android/music/mediaapi/models/Album;

    .line 17
    .line 18
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Album;->getContentType()I

    .line 19
    .line 20
    .line 21
    move-result v7

    .line 22
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v9

    .line 30
    move-object v4, v2

    .line 31
    check-cast v4, Ljava/lang/String;

    .line 32
    .line 33
    const/4 v15, 0x0

    .line 34
    const/16 v16, 0x0

    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    const-string v6, "EditorialHero"

    .line 38
    .line 39
    const/4 v10, 0x0

    .line 40
    const/4 v11, 0x0

    .line 41
    const/4 v12, 0x0

    .line 42
    const/4 v13, 0x0

    .line 43
    move-object v14, v1

    .line 44
    check-cast v14, LN8/d;

    .line 45
    .line 46
    const/16 v17, 0x1bc0

    .line 47
    .line 48
    invoke-static/range {v4 .. v17}, LRb/I;->c(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;LN8/d;Ljava/lang/String;Ljava/lang/String;I)V

    .line 49
    .line 50
    .line 51
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object v0

    .line 54
    :pswitch_0
    new-instance v0, LSb/s4;

    .line 55
    .line 56
    check-cast v1, LO/p;

    .line 57
    .line 58
    const/4 v4, 0x0

    .line 59
    invoke-direct {v0, v1, v4}, LSb/s4;-><init>(LO/p;Lkotlin/coroutines/Continuation;)V

    .line 60
    .line 61
    .line 62
    const/4 v1, 0x3

    .line 63
    check-cast v2, LNj/G;

    .line 64
    .line 65
    invoke-static {v2, v4, v4, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 66
    .line 67
    .line 68
    check-cast v3, LSb/m4;

    .line 69
    .line 70
    iget-object v0, v3, LSb/m4;->b:Loi/a;

    .line 71
    .line 72
    if-eqz v0, :cond_0

    .line 73
    .line 74
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    :cond_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object v0

    .line 80
    nop

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
