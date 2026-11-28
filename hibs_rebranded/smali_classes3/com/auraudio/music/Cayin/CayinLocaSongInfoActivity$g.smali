.class public Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$g;
.super Ljava/util/TimerTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Q3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$g;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$g;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$g$a;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$g$a;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$g;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
