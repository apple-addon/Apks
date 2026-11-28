.class public final synthetic Lu5/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;

.field public final synthetic b:Lcom/auraudio/music/ui/widgets/ChildViewPager;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;Lcom/auraudio/music/ui/widgets/ChildViewPager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lu5/y;->a:Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lu5/y;->b:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lu5/y;->a:Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;

    .line 2
    .line 3
    iget-object v1, p0, Lu5/y;->b:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->y3(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;Lcom/auraudio/music/ui/widgets/ChildViewPager;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
