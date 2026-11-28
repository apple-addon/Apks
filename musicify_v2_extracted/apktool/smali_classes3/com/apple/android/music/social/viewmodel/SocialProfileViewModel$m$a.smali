.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$m$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$m;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/g;"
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
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$m$a;->a:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/model/RecommendedFriendsResponse;

    .line 2
    .line 3
    const-string v0, "response"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/model/RecommendedFriendsResponse;->getRootPageModule()Lcom/apple/android/music/model/PageModule;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$m$a;->a:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 13
    .line 14
    invoke-static {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$getSocialNetworks$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {v0, p0}, LXa/c;->a(Lcom/apple/android/music/model/PageModule;Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    return-object p1
.end method
