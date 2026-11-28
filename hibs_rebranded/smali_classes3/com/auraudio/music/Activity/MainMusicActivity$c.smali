.class public Lcom/auraudio/music/Activity/MainMusicActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/MainMusicActivity;->Y3(J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/MainMusicActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/MainMusicActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$c;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$c;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->E3(Lcom/auraudio/music/Activity/MainMusicActivity;)LI6/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$c;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/auraudio/music/Activity/MainMusicActivity;->x3(Lcom/auraudio/music/Activity/MainMusicActivity;)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {v0, v1}, LI6/a;->b(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$c;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 19
    .line 20
    sget v1, Lcom/auraudio/music/Activity/MainMusicActivity;->v:I

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
