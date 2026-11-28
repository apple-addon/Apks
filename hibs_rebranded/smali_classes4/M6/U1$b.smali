.class public LM6/U1$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/U1;->S1(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/U1;


# direct methods
.method public constructor <init>(LM6/U1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/U1$b;->a:LM6/U1;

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
    iget-object p1, p0, LM6/U1$b;->a:LM6/U1;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, LM6/U1;->A1(LM6/U1;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onLoad()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/U1$b;->a:LM6/U1;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, LM6/U1;->A1(LM6/U1;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 1

    .line 1
    iget-object p3, p0, LM6/U1$b;->a:LM6/U1;

    .line 2
    .line 3
    invoke-static {p3, p2}, LM6/U1;->C1(LM6/U1;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 4
    .line 5
    .line 6
    iget-object p3, p0, LM6/U1$b;->a:LM6/U1;

    .line 7
    .line 8
    invoke-static {p3}, LM6/U1;->G1(LM6/U1;)Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    iget-object v0, p0, LM6/U1$b;->a:LM6/U1;

    .line 13
    .line 14
    invoke-static {v0}, LM6/U1;->B1(LM6/U1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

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
    iget-object p1, p0, LM6/U1$b;->a:LM6/U1;

    .line 32
    .line 33
    invoke-static {p1}, LM6/U1;->H1(LM6/U1;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, LM6/U1$b;->a:LM6/U1;

    .line 41
    .line 42
    invoke-static {p1}, LM6/U1;->G1(LM6/U1;)Ljava/util/Map;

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
    iget-object v0, p0, LM6/U1$b;->a:LM6/U1;

    .line 67
    .line 68
    invoke-static {v0}, LM6/U1;->H1(LM6/U1;)Ljava/util/List;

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
    iget-object p1, p0, LM6/U1$b;->a:LM6/U1;

    .line 77
    .line 78
    invoke-static {p1}, LM6/U1;->H1(LM6/U1;)Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-static {p1}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, LM6/U1$b;->a:LM6/U1;

    .line 86
    .line 87
    invoke-static {p1}, LM6/U1;->H1(LM6/U1;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object p3

    .line 91
    invoke-static {p1, p3, p2}, LM6/U1;->M1(LM6/U1;Ljava/util/List;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)V

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, LM6/U1$b;->a:LM6/U1;

    .line 95
    .line 96
    const/4 p2, 0x0

    .line 97
    invoke-static {p1, p2}, LM6/U1;->A1(LM6/U1;Z)Z

    .line 98
    .line 99
    .line 100
    iget-object p1, p0, LM6/U1$b;->a:LM6/U1;

    .line 101
    .line 102
    invoke-static {p1}, LM6/U1;->H1(LM6/U1;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    iget-object p3, p0, LM6/U1$b;->a:LM6/U1;

    .line 111
    .line 112
    invoke-static {p3}, LM6/U1;->N1(LM6/U1;)I

    .line 113
    .line 114
    .line 115
    move-result p3

    .line 116
    mul-int/lit8 p3, p3, 0x3

    .line 117
    .line 118
    if-ge p1, p3, :cond_1

    .line 119
    .line 120
    iget-object p1, p0, LM6/U1$b;->a:LM6/U1;

    .line 121
    .line 122
    invoke-static {p1}, LM6/U1;->B1(LM6/U1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    iget-object p3, p0, LM6/U1$b;->a:LM6/U1;

    .line 131
    .line 132
    invoke-static {p3}, LM6/U1;->B1(LM6/U1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 133
    .line 134
    .line 135
    move-result-object p3

    .line 136
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getPages()I

    .line 137
    .line 138
    .line 139
    move-result p3

    .line 140
    if-ge p1, p3, :cond_1

    .line 141
    .line 142
    iget-object p1, p0, LM6/U1$b;->a:LM6/U1;

    .line 143
    .line 144
    invoke-static {p1}, LM6/U1;->B1(LM6/U1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 145
    .line 146
    .line 147
    move-result-object p3

    .line 148
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 149
    .line 150
    .line 151
    move-result p3

    .line 152
    add-int/lit8 p3, p3, 0x1

    .line 153
    .line 154
    invoke-static {p1, p3}, LM6/U1;->E1(LM6/U1;I)I

    .line 155
    .line 156
    .line 157
    iget-object p1, p0, LM6/U1$b;->a:LM6/U1;

    .line 158
    .line 159
    invoke-static {p1, p2}, LM6/U1;->F1(LM6/U1;Z)V

    .line 160
    .line 161
    .line 162
    :cond_1
    return-void
.end method
