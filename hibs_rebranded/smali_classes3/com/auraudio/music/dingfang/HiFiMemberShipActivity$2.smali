.class Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->updateUserCover()V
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
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    .line 2
    .line 3
    invoke-static {p1}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const v0, 0x7f080304

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1, v0}, LI2/q;->t(Ljava/lang/Integer;)LI2/g;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    sget-object v0, LO2/c;->f:LO2/c;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v0, Lj3/d;

    .line 29
    .line 30
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-direct {v0, v1}, Lj3/d;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, v0}, LI2/b;->B0(LM2/c;)LI2/b;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2$2;

    .line 46
    .line 47
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    .line 48
    .line 49
    invoke-static {v1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$100(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Landroid/widget/ImageView;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2$2;-><init>(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;Landroid/widget/ImageView;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v0}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;)V
    .locals 2

    .line 2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;->getPath()Ljava/lang/String;

    move-result-object p1

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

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

    .line 4
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lj3/d;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, LI2/b;->B0(LM2/c;)LI2/b;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2$1;

    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    invoke-static {v1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$100(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Landroid/widget/ImageView;

    move-result-object v1

    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2$1;-><init>(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;Landroid/widget/ImageView;)V

    invoke-virtual {p1, v0}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;->onSuccess(Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;)V

    return-void
.end method
