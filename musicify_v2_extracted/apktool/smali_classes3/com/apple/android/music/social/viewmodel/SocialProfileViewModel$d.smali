.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;-><init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$d;->a:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$d;->a:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$getProfileId$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "Error trying to fetch Social Profile with profile Id ("

    .line 8
    .line 9
    const-string v1, "): "

    .line 10
    .line 11
    invoke-static {v0, p0, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
