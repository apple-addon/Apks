.class public final synthetic Lcom/apple/android/music/common/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;
.implements Lcom/airbnb/epoxy/e0;


# instance fields
.field public final synthetic a:Ljava/io/Serializable;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/io/Serializable;


# direct methods
.method public synthetic constructor <init>(Ljava/io/Serializable;Ljava/lang/Object;Ljava/io/Serializable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/F;->a:Ljava/io/Serializable;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/F;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/F;->c:Ljava/io/Serializable;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, Lv6/a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/F;->a:Ljava/io/Serializable;

    .line 4
    .line 5
    check-cast v0, LM6/d;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lv6/a;->a(LM6/d;)Ljava/util/Vector;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, Lcom/apple/android/music/common/F;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/util/Vector;->size()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    new-array v2, v1, [Ljava/lang/String;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    :goto_0
    if-ge v3, v1, :cond_0

    .line 25
    .line 26
    invoke-virtual {p1, v3}, Ljava/util/Vector;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    check-cast v4, Lv6/a$a;

    .line 31
    .line 32
    iget-object v4, v4, Lv6/a$a;->b:Ljava/lang/String;

    .line 33
    .line 34
    aput-object v4, v2, v3

    .line 35
    .line 36
    add-int/lit8 v3, v3, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    new-instance p1, Landroid/util/Pair;

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, [Ljava/lang/String;

    .line 49
    .line 50
    iget-object p0, p0, Lcom/apple/android/music/common/F;->c:Ljava/io/Serializable;

    .line 51
    .line 52
    check-cast p0, Ljava/lang/String;

    .line 53
    .line 54
    invoke-direct {p1, v0, p0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    return-object p1
.end method

.method public i(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/S;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    const p1, 0x7f0a0788

    .line 6
    .line 7
    .line 8
    sget-object p2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->shelf:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 9
    .line 10
    invoke-virtual {p3, p1, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/common/F;->a:Ljava/io/Serializable;

    .line 14
    .line 15
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const/4 p2, 0x0

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitleWithoutName()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object p1, p2

    .line 36
    :goto_0
    const v0, 0x7f0a0785

    .line 37
    .line 38
    .line 39
    invoke-virtual {p3, v0, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    const p1, 0x7f0a0784

    .line 43
    .line 44
    .line 45
    invoke-virtual {p3, p1, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/apple/android/music/common/F;->b:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p1, Lcom/apple/android/music/common/S0;

    .line 51
    .line 52
    iget-object p0, p0, Lcom/apple/android/music/common/F;->c:Ljava/io/Serializable;

    .line 53
    .line 54
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 55
    .line 56
    invoke-interface {p1, p0, p3, p4, p2}, Lcom/apple/android/music/common/S0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method
