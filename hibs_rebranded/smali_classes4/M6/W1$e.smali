.class public LM6/W1$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/W1;->i2(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/W1;


# direct methods
.method public constructor <init>(LM6/W1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/W1$e;->a:LM6/W1;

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
    .locals 5

    .line 1
    iget-object p1, p0, LM6/W1$e;->a:LM6/W1;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, LM6/W1;->A1(LM6/W1;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LM6/W1$e;->a:LM6/W1;

    .line 8
    .line 9
    invoke-static {p1}, LM6/W1;->a2(LM6/W1;)Landroid/widget/ProgressBar;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/16 v1, 0x8

    .line 14
    .line 15
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, LM6/W1$e;->a:LM6/W1;

    .line 19
    .line 20
    invoke-static {p1}, LM6/W1;->F1(LM6/W1;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_0

    .line 29
    .line 30
    iget-object p1, p0, LM6/W1$e;->a:LM6/W1;

    .line 31
    .line 32
    iget-object v1, p1, LM6/W1;->a:Landroid/widget/TextView;

    .line 33
    .line 34
    const v2, 0x7f130648

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const/4 v3, 0x2

    .line 46
    new-array v3, v3, [Ljava/lang/Object;

    .line 47
    .line 48
    const-string v4, "\u6b4c\u66f2"

    .line 49
    .line 50
    aput-object v4, v3, v0

    .line 51
    .line 52
    const/4 v0, 0x1

    .line 53
    aput-object v2, v3, v0

    .line 54
    .line 55
    invoke-static {p1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 60
    .line 61
    .line 62
    :cond_0
    return-void
.end method

.method public onLoad()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/W1$e;->a:LM6/W1;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, LM6/W1;->A1(LM6/W1;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 1

    .line 1
    iget-object p3, p0, LM6/W1$e;->a:LM6/W1;

    .line 2
    .line 3
    invoke-static {p3, p2}, LM6/W1;->E1(LM6/W1;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 4
    .line 5
    .line 6
    iget-object p3, p0, LM6/W1$e;->a:LM6/W1;

    .line 7
    .line 8
    invoke-static {p3}, LM6/W1;->C1(LM6/W1;)Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast p1, Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {p3, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, LM6/W1$e;->a:LM6/W1;

    .line 26
    .line 27
    invoke-static {p1}, LM6/W1;->F1(LM6/W1;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, LM6/W1$e;->a:LM6/W1;

    .line 35
    .line 36
    invoke-static {p1}, LM6/W1;->C1(LM6/W1;)Ljava/util/Map;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result p3

    .line 52
    if-eqz p3, :cond_0

    .line 53
    .line 54
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    check-cast p3, Ljava/util/List;

    .line 59
    .line 60
    iget-object v0, p0, LM6/W1$e;->a:LM6/W1;

    .line 61
    .line 62
    invoke-static {v0}, LM6/W1;->F1(LM6/W1;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-interface {v0, p3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    iget-object p1, p0, LM6/W1$e;->a:LM6/W1;

    .line 71
    .line 72
    invoke-static {p1}, LM6/W1;->F1(LM6/W1;)Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    invoke-static {p1, p3, p2}, LM6/W1;->G1(LM6/W1;Ljava/util/List;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)V

    .line 77
    .line 78
    .line 79
    iget-object p1, p0, LM6/W1$e;->a:LM6/W1;

    .line 80
    .line 81
    const/4 p2, 0x0

    .line 82
    invoke-static {p1, p2}, LM6/W1;->A1(LM6/W1;Z)Z

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, LM6/W1$e;->a:LM6/W1;

    .line 86
    .line 87
    invoke-static {p1}, LM6/W1;->F1(LM6/W1;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    iget-object p3, p0, LM6/W1$e;->a:LM6/W1;

    .line 96
    .line 97
    invoke-static {p3}, LM6/W1;->T1(LM6/W1;)I

    .line 98
    .line 99
    .line 100
    move-result p3

    .line 101
    mul-int/lit8 p3, p3, 0x3

    .line 102
    .line 103
    if-ge p1, p3, :cond_1

    .line 104
    .line 105
    iget-object p1, p0, LM6/W1$e;->a:LM6/W1;

    .line 106
    .line 107
    invoke-static {p1}, LM6/W1;->B1(LM6/W1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    iget-object p3, p0, LM6/W1$e;->a:LM6/W1;

    .line 116
    .line 117
    invoke-static {p3}, LM6/W1;->B1(LM6/W1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 118
    .line 119
    .line 120
    move-result-object p3

    .line 121
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getPages()I

    .line 122
    .line 123
    .line 124
    move-result p3

    .line 125
    if-ge p1, p3, :cond_1

    .line 126
    .line 127
    iget-object p1, p0, LM6/W1$e;->a:LM6/W1;

    .line 128
    .line 129
    invoke-static {p1}, LM6/W1;->B1(LM6/W1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 130
    .line 131
    .line 132
    move-result-object p3

    .line 133
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 134
    .line 135
    .line 136
    move-result p3

    .line 137
    add-int/lit8 p3, p3, 0x1

    .line 138
    .line 139
    invoke-static {p1, p3}, LM6/W1;->X1(LM6/W1;I)I

    .line 140
    .line 141
    .line 142
    iget-object p1, p0, LM6/W1$e;->a:LM6/W1;

    .line 143
    .line 144
    invoke-static {p1, p2}, LM6/W1;->Z1(LM6/W1;Z)V

    .line 145
    .line 146
    .line 147
    :cond_1
    return-void
.end method
