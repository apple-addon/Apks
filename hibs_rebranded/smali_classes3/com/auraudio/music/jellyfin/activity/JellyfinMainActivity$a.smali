.class public Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->v2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/adapters3/v;

.field public final synthetic b:Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;Lcom/auraudio/music/ui/adapters3/v;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$a;->b:Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$a;->a:Lcom/auraudio/music/ui/adapters3/v;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onPageScrollStateChanged(I)V
    .locals 0

    return-void
.end method

.method public onPageScrolled(IFI)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$a;->b:Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;

    .line 2
    .line 3
    iget-object p3, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$a;->a:Lcom/auraudio/music/ui/adapters3/v;

    .line 4
    .line 5
    invoke-static {p2, p1, p3}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->C3(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;ILcom/auraudio/music/ui/adapters3/v;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onPageSelected(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$a;->b:Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$a;->a:Lcom/auraudio/music/ui/adapters3/v;

    .line 4
    .line 5
    invoke-static {v0, p1, v1}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->C3(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;ILcom/auraudio/music/ui/adapters3/v;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
