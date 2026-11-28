.class public Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->X1()V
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
.field public final synthetic a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$d;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;->getPath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$d;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 6
    .line 7
    invoke-static {v0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const v0, 0x7f080304

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0}, LI2/b;->y0(I)LI2/b;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    sget-object v0, LO2/c;->e:LO2/c;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v0, Lj3/d;

    .line 33
    .line 34
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-direct {v0, v1}, Lj3/d;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, LI2/b;->B0(LM2/c;)LI2/b;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    new-instance v0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$d$a;

    .line 50
    .line 51
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$d;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 52
    .line 53
    invoke-static {v1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->L3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/widget/ImageView;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$d$a;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$d;Landroid/widget/ImageView;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v0}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$d;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->L3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/widget/ImageView;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const v0, 0x7f080304

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$d;->a(Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
