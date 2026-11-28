.class public final Lcom/apple/android/music/social/activities/a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/activities/a;->a(Landroid/net/Uri;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Lcom/apple/android/music/model/BaseResponse;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/activities/a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/activities/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/social/activities/a$a;->a:Lcom/apple/android/music/social/activities/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/music/model/BaseResponse;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseResponse;->isSuccess()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    new-instance p1, Landroid/content/Intent;

    .line 10
    .line 11
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/social/activities/a$a;->a:Lcom/apple/android/music/social/activities/a;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/social/activities/a;->a:Lcom/apple/android/music/social/activities/SocialWebActivity;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/apple/android/music/social/activities/SocialWebActivity;->W0:Ljava/lang/String;

    .line 19
    .line 20
    const-string v1, "intent_key_social_network"

    .line 21
    .line 22
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 23
    .line 24
    .line 25
    const/4 v0, -0x1

    .line 26
    iget-object p0, p0, Lcom/apple/android/music/social/activities/a;->a:Lcom/apple/android/music/social/activities/SocialWebActivity;

    .line 27
    .line 28
    invoke-virtual {p0, v0, p1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->finish()V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method
