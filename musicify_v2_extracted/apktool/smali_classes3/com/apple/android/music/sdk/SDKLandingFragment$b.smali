.class public final Lcom/apple/android/music/sdk/SDKLandingFragment$b;
.super Le/t;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/sdk/SDKLandingFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic d:Lcom/apple/android/music/sdk/SDKLandingFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/sdk/SDKLandingFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/sdk/SDKLandingFragment$b;->d:Lcom/apple/android/music/sdk/SDKLandingFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Le/t;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 2

    .line 1
    sget-object v0, LCa/d;->USER_CANCELLED:LCa/d;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/sdk/SDKLandingFragment$b;->d:Lcom/apple/android/music/sdk/SDKLandingFragment;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/apple/android/music/sdk/SDKLandingFragment;->e1(LCa/d;)Landroid/content/Intent;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/sdk/SDKLandingFragment;->d1(ILandroid/content/Intent;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
