.class public Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "p"
.end annotation


# instance fields
.field public a:Z

.field public b:Lcom/hiby/music/smartlink/source/DeviceInfo;

.field public final synthetic c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;ZLcom/hiby/music/smartlink/source/DeviceInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->a:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->b:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->a:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->z3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/widget/ImageView;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->b:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/DeviceInfo;->isCharge()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v2, 0x1

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->A3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 34
    .line 35
    invoke-static {v0, v2}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->B3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;Z)Z

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const v2, 0x7f0800a2

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getMinimumWidth()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getMinimumHeight()I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    invoke-virtual {v0, v1, v1, v2, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 60
    .line 61
    .line 62
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 63
    .line 64
    invoke-static {v1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->z3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/widget/ImageView;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 72
    .line 73
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->z3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/widget/ImageView;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Landroid/graphics/drawable/AnimationDrawable;

    .line 82
    .line 83
    invoke-virtual {v0}, Landroid/graphics/drawable/AnimationDrawable;->start()V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 88
    .line 89
    invoke-static {v0, v1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->B3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;Z)Z

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->b:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 93
    .line 94
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/DeviceInfo;->getPowerState()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-ltz v0, :cond_2

    .line 99
    .line 100
    const/16 v1, 0xa

    .line 101
    .line 102
    if-gt v0, v1, :cond_2

    .line 103
    .line 104
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 105
    .line 106
    invoke-static {v1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->z3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/widget/ImageView;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 111
    .line 112
    invoke-static {v2}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->C3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)[I

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    aget v0, v2, v0

    .line 117
    .line 118
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 123
    .line 124
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->z3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/widget/ImageView;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 129
    .line 130
    invoke-static {v1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->C3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)[I

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    iget-object v3, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 135
    .line 136
    invoke-static {v3}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->C3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)[I

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    array-length v3, v3

    .line 141
    sub-int/2addr v3, v2

    .line 142
    aget v1, v1, v3

    .line 143
    .line 144
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 149
    .line 150
    invoke-static {v0, v1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->B3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;Z)Z

    .line 151
    .line 152
    .line 153
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 154
    .line 155
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->z3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/widget/ImageView;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    const/16 v1, 0x8

    .line 160
    .line 161
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 162
    .line 163
    .line 164
    :goto_0
    return-void
.end method
