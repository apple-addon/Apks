.class public Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->initUI()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$o;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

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
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$o;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->S3(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$o;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->S3(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->isPhoneAccount()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$o;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->S3(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->isThirdPartyUser()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$o;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->T3(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method
