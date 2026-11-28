.class public final synthetic LVb/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Loi/l;

.field public final synthetic b:LSb/i5;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public synthetic constructor <init>(Loi/l;LSb/i5;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVb/f;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, LVb/f;->b:LSb/i5;

    .line 7
    .line 8
    iput-object p3, p0, LVb/f;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LVb/f;->b:LSb/i5;

    .line 2
    .line 3
    invoke-virtual {v0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LVb/f;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    :cond_0
    iget-object p0, p0, LVb/f;->a:Loi/l;

    .line 12
    .line 13
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method
