.class Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->updateUserCover(Lcom/auraudio/music/smartplayer/user/HibyUser;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$1;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v0, "tag-n debug 3-23 updateUserCover onError"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$1;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$1;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 17
    .line 18
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$1;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 30
    .line 31
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {p1}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const v0, 0x7f080304

    .line 40
    .line 41
    .line 42
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p1, v0}, LI2/q;->t(Ljava/lang/Integer;)LI2/g;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    sget-object v0, LO2/c;->f:LO2/c;

    .line 55
    .line 56
    invoke-virtual {p1, v0}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    new-instance v0, Lj3/d;

    .line 61
    .line 62
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-direct {v0, v1}, Lj3/d;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v0}, LI2/b;->B0(LM2/c;)LI2/b;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$1$2;

    .line 78
    .line 79
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$1;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 80
    .line 81
    invoke-static {v1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$000(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Landroid/widget/ImageView;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$1$2;-><init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$1;Landroid/widget/ImageView;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v0}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 89
    .line 90
    .line 91
    :cond_1
    :goto_0
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;)V
    .locals 2

    .line 2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;->getPath()Ljava/lang/String;

    move-result-object p1

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$1;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    invoke-static {v0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    move-result-object v0

    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    move-result-object p1

    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    move-result-object p1

    const v0, 0x7f080304

    invoke-virtual {p1, v0}, LI2/b;->o0(I)LI2/b;

    move-result-object p1

    sget-object v0, LO2/c;->e:LO2/c;

    invoke-virtual {p1, v0}, LI2/b;->j0(LO2/c;)LI2/b;

    move-result-object p1

    new-instance v0, Lj3/d;

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lj3/d;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, LI2/b;->B0(LM2/c;)LI2/b;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$1$1;

    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$1;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    invoke-static {v1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$000(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Landroid/widget/ImageView;

    move-result-object v1

    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$1$1;-><init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$1;Landroid/widget/ImageView;)V

    invoke-virtual {p1, v0}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$1;->onSuccess(Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;)V

    return-void
.end method
