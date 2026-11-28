.class public Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x1

    .line 6
    sparse-switch p1, :sswitch_data_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :sswitch_0
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->H3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->s()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :sswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->G3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Lt5/F;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p1}, Lt5/F;->onClickSearchButton()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :sswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->G3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Lt5/F;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-interface {p1, v0}, Lt5/F;->onClickOnlineSourceButton(Z)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :sswitch_3
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->G3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Lt5/F;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-interface {p1}, Lt5/F;->onClickLocalMusicButton()V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :sswitch_4
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 51
    .line 52
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->G3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Lt5/F;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-interface {p1}, Lt5/F;->onClickSongListButton()V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :sswitch_5
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 61
    .line 62
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->G3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Lt5/F;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-interface {p1}, Lt5/F;->onClickHibyLinkButton()V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :sswitch_6
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 71
    .line 72
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->G3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Lt5/F;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-interface {p1}, Lt5/F;->onClickUserIcon()V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :sswitch_7
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 81
    .line 82
    invoke-static {p1, v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->I3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;Z)V

    .line 83
    .line 84
    .line 85
    :goto_0
    return-void

    .line 86
    nop

    .line 87
    :sswitch_data_0
    .sparse-switch
        0x7f0a0194 -> :sswitch_7
        0x7f0a0195 -> :sswitch_7
        0x7f0a01ff -> :sswitch_6
        0x7f0a051d -> :sswitch_5
        0x7f0a051f -> :sswitch_5
        0x7f0a0520 -> :sswitch_4
        0x7f0a0521 -> :sswitch_3
        0x7f0a0523 -> :sswitch_2
        0x7f0a0524 -> :sswitch_1
        0x7f0a0525 -> :sswitch_0
    .end sparse-switch
.end method
