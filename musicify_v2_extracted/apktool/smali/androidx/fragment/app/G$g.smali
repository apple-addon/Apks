.class public final Landroidx/fragment/app/G$g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/A;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/G;->h0(Ljava/lang/String;Landroidx/lifecycle/C;Landroidx/fragment/app/M;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Landroidx/fragment/app/M;

.field public final synthetic c:Landroidx/lifecycle/u;

.field public final synthetic d:Landroidx/fragment/app/G;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/G;Ljava/lang/String;Landroidx/fragment/app/M;Landroidx/lifecycle/u;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/fragment/app/G$g;->d:Landroidx/fragment/app/G;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/fragment/app/G$g;->a:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/fragment/app/G$g;->b:Landroidx/fragment/app/M;

    .line 9
    .line 10
    iput-object p4, p0, Landroidx/fragment/app/G$g;->c:Landroidx/lifecycle/u;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
    .locals 3

    .line 1
    sget-object p1, Landroidx/lifecycle/u$a;->ON_START:Landroidx/lifecycle/u$a;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/fragment/app/G$g;->d:Landroidx/fragment/app/G;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/fragment/app/G$g;->a:Ljava/lang/String;

    .line 6
    .line 7
    if-ne p2, p1, :cond_0

    .line 8
    .line 9
    iget-object p1, v0, Landroidx/fragment/app/G;->k:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroid/os/Bundle;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget-object v2, p0, Landroidx/fragment/app/G$g;->b:Landroidx/fragment/app/M;

    .line 20
    .line 21
    invoke-interface {v2, v1, p1}, Landroidx/fragment/app/M;->b(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, v0, Landroidx/fragment/app/G;->k:Ljava/util/Map;

    .line 25
    .line 26
    invoke-interface {p1, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x2

    .line 30
    invoke-static {p1}, Landroidx/fragment/app/G;->M(I)Z

    .line 31
    .line 32
    .line 33
    :cond_0
    sget-object p1, Landroidx/lifecycle/u$a;->ON_DESTROY:Landroidx/lifecycle/u$a;

    .line 34
    .line 35
    if-ne p2, p1, :cond_1

    .line 36
    .line 37
    iget-object p1, p0, Landroidx/fragment/app/G$g;->c:Landroidx/lifecycle/u;

    .line 38
    .line 39
    invoke-virtual {p1, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 40
    .line 41
    .line 42
    iget-object p0, v0, Landroidx/fragment/app/G;->l:Ljava/util/Map;

    .line 43
    .line 44
    invoke-interface {p0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    :cond_1
    return-void
.end method
