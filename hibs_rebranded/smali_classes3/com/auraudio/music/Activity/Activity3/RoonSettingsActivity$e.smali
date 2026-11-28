.class public Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/roon/util/RoonHiByAudioOutPutCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;-><init>(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)V

    return-void
.end method


# virtual methods
.method public outPutStreamFormat(II)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->R3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    div-int/lit16 p1, p1, 0x3e8

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string p1, " kHz"

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Lcom/hiby/music/sdk/SmartAv;->native_getRoonSampleBit()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 38
    .line 39
    invoke-static {p2}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->S3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    new-instance v0, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string p1, "bit"

    .line 52
    .line 53
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public updataLightValue(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->x3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/ImageView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->y3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto/16 :goto_0

    .line 18
    .line 19
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v1, "updataLightValue: light: "

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const-string v1, "RoonSettingsActivity"

    .line 37
    .line 38
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    const/4 v1, 0x0

    .line 43
    if-ne p1, v0, :cond_1

    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 46
    .line 47
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->x3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/ImageView;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 55
    .line 56
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->y3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 64
    .line 65
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->y3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    const v0, 0x7f1303cf

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    const/4 v0, 0x2

    .line 77
    if-ne p1, v0, :cond_2

    .line 78
    .line 79
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 80
    .line 81
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->x3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/ImageView;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 89
    .line 90
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->y3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 95
    .line 96
    .line 97
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 98
    .line 99
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->y3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    const v0, 0x7f1303e4

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_2
    const/4 v0, 0x3

    .line 111
    if-ne p1, v0, :cond_3

    .line 112
    .line 113
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 114
    .line 115
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->x3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/ImageView;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 123
    .line 124
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->y3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 129
    .line 130
    .line 131
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 132
    .line 133
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->y3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    const v0, 0x7f1303e2

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 141
    .line 142
    .line 143
    goto :goto_0

    .line 144
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 145
    .line 146
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->x3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/ImageView;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    const/16 v0, 0x8

    .line 151
    .line 152
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 153
    .line 154
    .line 155
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 156
    .line 157
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->y3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 162
    .line 163
    .line 164
    :cond_4
    :goto_0
    return-void
.end method

.method public updataMmqMesActive(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->x3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/ImageView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->y3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    if-eqz p1, :cond_1

    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->x3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/ImageView;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->y3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->x3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/ImageView;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const/16 v0, 0x8

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->y3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 58
    .line 59
    .line 60
    :cond_2
    :goto_0
    return-void
.end method

.method public updataOrfsStringValue(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->R3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
