.class public Lcom/auraudio/music/onlinesource/sonyhires/a$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv9/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/a;->c2(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/a;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->F1(Lcom/auraudio/music/onlinesource/sonyhires/a;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/a;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/a;->F1(Lcom/auraudio/music/onlinesource/sonyhires/a;)Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const v0, 0x7f130158

    .line 20
    .line 21
    .line 22
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkExtraClick()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/a;

    .line 34
    .line 35
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->G1(Lcom/auraudio/music/onlinesource/sonyhires/a;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-eqz v0, :cond_5

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/a;

    .line 42
    .line 43
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->G1(Lcom/auraudio/music/onlinesource/sonyhires/a;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-gt v0, p1, :cond_2

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/a;

    .line 55
    .line 56
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->G1(Lcom/auraudio/music/onlinesource/sonyhires/a;)Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getResourceType()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const-string v1, "link"

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/a;

    .line 79
    .line 80
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getResourceUrl()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getName()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/onlinesource/sonyhires/a;->H1(Lcom/auraudio/music/onlinesource/sonyhires/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getResourceType()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    const-string v1, "album"

    .line 97
    .line 98
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_4

    .line 103
    .line 104
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/a;

    .line 105
    .line 106
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/a;->M1(Lcom/auraudio/music/onlinesource/sonyhires/a;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_4
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getResourceType()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    const-string v1, "playlist"

    .line 115
    .line 116
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_5

    .line 121
    .line 122
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/a;

    .line 123
    .line 124
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/a;->N1(Lcom/auraudio/music/onlinesource/sonyhires/a;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V

    .line 125
    .line 126
    .line 127
    :cond_5
    :goto_0
    return-void
.end method
