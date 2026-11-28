.class public final synthetic LB4/f3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB4/f3;->a:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;

    .line 5
    .line 6
    iput p2, p0, LB4/f3;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LB4/f3;->a:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;

    .line 2
    .line 3
    iget v1, p0, LB4/f3;->b:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->v3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
