.class public Lcom/auraudio/music/emby/activity/EmbyActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/emby/activity/EmbyActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/emby/activity/EmbyActivity$c$a;
    }
.end annotation


# static fields
.field public static a:Landroid/widget/Toast;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v0

    const-string v1, ""

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    sput-object v0, Lcom/auraudio/music/emby/activity/EmbyActivity$c;->a:Landroid/widget/Toast;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/emby/activity/EmbyActivity$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/emby/activity/EmbyActivity$c;-><init>()V

    return-void
.end method

.method public static a()Lcom/auraudio/music/emby/activity/EmbyActivity$c;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/emby/activity/EmbyActivity$c$a;->a()Lcom/auraudio/music/emby/activity/EmbyActivity$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public b(Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/emby/activity/EmbyActivity$c;->a:Landroid/widget/Toast;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/Toast;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/auraudio/music/emby/activity/EmbyActivity$c;->a:Landroid/widget/Toast;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, v0}, Landroid/widget/Toast;->setDuration(I)V

    .line 10
    .line 11
    .line 12
    sget-object p1, Lcom/auraudio/music/emby/activity/EmbyActivity$c;->a:Landroid/widget/Toast;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 15
    .line 16
    .line 17
    return-void
.end method
