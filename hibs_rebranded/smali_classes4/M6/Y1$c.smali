.class public LM6/Y1$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/Y1;->W1(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/Y1;


# direct methods
.method public constructor <init>(LM6/Y1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/Y1$c;->a:LM6/Y1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, LM6/Y1$c;->a:LM6/Y1;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, LM6/Y1;->A1(LM6/Y1;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LM6/Y1$c;->a:LM6/Y1;

    .line 8
    .line 9
    invoke-static {p1}, LM6/Y1;->P1(LM6/Y1;)Landroid/widget/ProgressBar;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/16 v0, 0x8

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onLoad()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/Y1$c;->a:LM6/Y1;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, LM6/Y1;->A1(LM6/Y1;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 1

    .line 1
    iget-object p3, p0, LM6/Y1$c;->a:LM6/Y1;

    .line 2
    .line 3
    invoke-static {p3, p2}, LM6/Y1;->E1(LM6/Y1;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 4
    .line 5
    .line 6
    iget-object p3, p0, LM6/Y1$c;->a:LM6/Y1;

    .line 7
    .line 8
    invoke-static {p3}, LM6/Y1;->Q1(LM6/Y1;)Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    iget-object v0, p0, LM6/Y1$c;->a:LM6/Y1;

    .line 13
    .line 14
    invoke-static {v0}, LM6/Y1;->B1(LM6/Y1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast p1, Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {p3, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, LM6/Y1$c;->a:LM6/Y1;

    .line 32
    .line 33
    invoke-static {p1}, LM6/Y1;->S1(LM6/Y1;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, LM6/Y1$c;->a:LM6/Y1;

    .line 41
    .line 42
    invoke-static {p1}, LM6/Y1;->Q1(LM6/Y1;)Ljava/util/Map;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result p3

    .line 58
    if-eqz p3, :cond_0

    .line 59
    .line 60
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    check-cast p3, Ljava/util/List;

    .line 65
    .line 66
    iget-object v0, p0, LM6/Y1$c;->a:LM6/Y1;

    .line 67
    .line 68
    invoke-static {v0}, LM6/Y1;->S1(LM6/Y1;)Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-interface {v0, p3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_0
    iget-object p1, p0, LM6/Y1$c;->a:LM6/Y1;

    .line 77
    .line 78
    invoke-static {p1}, LM6/Y1;->S1(LM6/Y1;)Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object p3

    .line 82
    invoke-static {p1, p3, p2}, LM6/Y1;->C1(LM6/Y1;Ljava/util/List;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)V

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, LM6/Y1$c;->a:LM6/Y1;

    .line 86
    .line 87
    const/4 p2, 0x0

    .line 88
    invoke-static {p1, p2}, LM6/Y1;->A1(LM6/Y1;Z)Z

    .line 89
    .line 90
    .line 91
    iget-object p1, p0, LM6/Y1$c;->a:LM6/Y1;

    .line 92
    .line 93
    invoke-static {p1}, LM6/Y1;->S1(LM6/Y1;)Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    iget-object p3, p0, LM6/Y1$c;->a:LM6/Y1;

    .line 102
    .line 103
    invoke-static {p3}, LM6/Y1;->M1(LM6/Y1;)I

    .line 104
    .line 105
    .line 106
    move-result p3

    .line 107
    mul-int/lit8 p3, p3, 0x3

    .line 108
    .line 109
    if-ge p1, p3, :cond_1

    .line 110
    .line 111
    iget-object p1, p0, LM6/Y1$c;->a:LM6/Y1;

    .line 112
    .line 113
    invoke-static {p1}, LM6/Y1;->B1(LM6/Y1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    iget-object p3, p0, LM6/Y1$c;->a:LM6/Y1;

    .line 122
    .line 123
    invoke-static {p3}, LM6/Y1;->B1(LM6/Y1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 124
    .line 125
    .line 126
    move-result-object p3

    .line 127
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getPages()I

    .line 128
    .line 129
    .line 130
    move-result p3

    .line 131
    if-ge p1, p3, :cond_1

    .line 132
    .line 133
    iget-object p1, p0, LM6/Y1$c;->a:LM6/Y1;

    .line 134
    .line 135
    invoke-static {p1}, LM6/Y1;->B1(LM6/Y1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 136
    .line 137
    .line 138
    move-result-object p3

    .line 139
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 140
    .line 141
    .line 142
    move-result p3

    .line 143
    add-int/lit8 p3, p3, 0x1

    .line 144
    .line 145
    invoke-static {p1, p3}, LM6/Y1;->N1(LM6/Y1;I)I

    .line 146
    .line 147
    .line 148
    iget-object p1, p0, LM6/Y1$c;->a:LM6/Y1;

    .line 149
    .line 150
    invoke-static {p1, p2}, LM6/Y1;->O1(LM6/Y1;Z)V

    .line 151
    .line 152
    .line 153
    :cond_1
    return-void
.end method
