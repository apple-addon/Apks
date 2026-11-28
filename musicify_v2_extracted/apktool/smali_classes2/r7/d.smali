.class public final synthetic Lr7/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:I

.field public final synthetic e:LN8/d;

.field public final synthetic f:Lr7/e;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;ILN8/d;Lr7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr7/d;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lr7/d;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lr7/d;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput p4, p0, Lr7/d;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lr7/d;->e:LN8/d;

    .line 13
    .line 14
    iput-object p6, p0, Lr7/d;->f:Lr7/e;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lr7/d;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    iget-object v2, v0, Lr7/d;->f:Lr7/e;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {v1}, LZb/f;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 15
    .line 16
    .line 17
    move-result v6

    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v7

    .line 22
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    iget-object v3, v0, Lr7/d;->b:Ljava/lang/String;

    .line 27
    .line 28
    const/4 v14, 0x0

    .line 29
    const/4 v15, 0x0

    .line 30
    iget v4, v0, Lr7/d;->d:I

    .line 31
    .line 32
    iget-object v9, v0, Lr7/d;->c:Ljava/lang/String;

    .line 33
    .line 34
    const/4 v10, 0x0

    .line 35
    const/4 v11, 0x0

    .line 36
    const/4 v12, 0x0

    .line 37
    iget-object v13, v0, Lr7/d;->e:LN8/d;

    .line 38
    .line 39
    const/16 v16, 0x1b80

    .line 40
    .line 41
    invoke-static/range {v3 .. v16}, LRb/I;->c(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;LN8/d;Ljava/lang/String;Ljava/lang/String;I)V

    .line 42
    .line 43
    .line 44
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object v0
.end method
