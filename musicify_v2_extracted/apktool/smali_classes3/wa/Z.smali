.class public final synthetic Lwa/Z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Loi/p;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Loi/p;Lcom/apple/android/music/mediaapi/models/internals/Relationship;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/Z;->a:Loi/p;

    .line 5
    .line 6
    iput-object p2, p0, Lwa/Z;->b:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 7
    .line 8
    iput p3, p0, Lwa/Z;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lwa/Z;->b:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    :cond_0
    const-string v1, ""

    .line 17
    .line 18
    :cond_1
    const-string v2, "KEY_RELATIONSHIP_TITLE"

    .line 19
    .line 20
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v1, "KEY_SHELF_INDEX"

    .line 24
    .line 25
    iget v2, p0, Lwa/Z;->c:I

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 28
    .line 29
    .line 30
    sget-object v1, Lcom/apple/android/music/replayinapp/a;->YearlyTopGenres:Lcom/apple/android/music/replayinapp/a;

    .line 31
    .line 32
    iget-object p0, p0, Lwa/Z;->a:Loi/p;

    .line 33
    .line 34
    invoke-interface {p0, v1, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0
.end method
