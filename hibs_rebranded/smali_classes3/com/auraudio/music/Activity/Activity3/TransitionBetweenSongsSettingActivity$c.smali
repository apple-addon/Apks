.class public Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;->w3(Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    aget-object p1, p1, p3

    .line 8
    .line 9
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;

    .line 10
    .line 11
    invoke-static {p2, p1}, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;->x3(Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;->y3(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;->z3(Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;)Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity$b;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 24
    .line 25
    .line 26
    return-void
.end method
