.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/T0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lz0/D1;

.field public final synthetic b:Lz0/D1;


# direct methods
.method public synthetic constructor <init>(Lz0/D1;Lz0/D1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/T0;->a:Lz0/D1;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/T0;->b:Lz0/D1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/T0;->a:Lz0/D1;

    .line 4
    .line 5
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/T0;->b:Lz0/D1;

    .line 18
    .line 19
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Ljava/lang/Boolean;

    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 35
    :goto_1
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method
