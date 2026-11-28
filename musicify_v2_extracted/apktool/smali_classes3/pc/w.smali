.class public final synthetic Lpc/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lmc/a;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Lmc/a;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/w;->a:Lmc/a;

    .line 5
    .line 6
    iput-boolean p2, p0, Lpc/w;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lpc/w;->a:Lmc/a;

    .line 2
    .line 3
    sget-object v1, Lmc/O;->a:Lmc/O;

    .line 4
    .line 5
    invoke-interface {v0}, Lmc/a;->a()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v2, 0x2

    .line 10
    iget-boolean p0, p0, Lpc/w;->b:Z

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-static {v1, v0, v3, p0, v2}, Lmc/O;->k(Lmc/O;Lcom/apple/android/music/mediaapi/models/MediaEntity;IZI)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method
