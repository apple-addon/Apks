.class public Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity;->v3(Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    check-cast p2, Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity;->w3(Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity;

    .line 18
    .line 19
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/utils/Util;->getOnlineMusicSource(Landroid/content/Context;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity;

    .line 31
    .line 32
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/utils/Util;->setOnlineMusicSource(Landroid/content/Context;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity;

    .line 36
    .line 37
    invoke-static {p1, p3}, Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity;->y3(Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity;I)I

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity;->z3(Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity;)Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity$b;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 47
    .line 48
    .line 49
    return-void
.end method
