.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->onStart()V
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
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$f;->a:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 10
    .line 11
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->r:LXh/b;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$f;->a:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 16
    .line 17
    invoke-static {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$getBackgroundWorkerThread$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)Lzh/l;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p1, p0}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_0
    sget-object p0, LKh/i;->a:LKh/i;

    .line 27
    .line 28
    return-object p0
.end method
