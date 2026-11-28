.class public final Lnk/h;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Ljava/util/List<",
        "+",
        "Ljava/security/cert/Certificate;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljk/g;

.field public final synthetic b:Ljk/s;

.field public final synthetic c:Ljk/a;


# direct methods
.method public constructor <init>(Ljk/g;Ljk/s;Ljk/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnk/h;->a:Ljk/g;

    .line 2
    .line 3
    iput-object p2, p0, Lnk/h;->b:Ljk/s;

    .line 4
    .line 5
    iput-object p3, p0, Lnk/h;->c:Ljk/a;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lnk/h;->a:Ljk/g;

    .line 2
    .line 3
    iget-object v0, v0, Ljk/g;->b:Lvk/c;

    .line 4
    .line 5
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lnk/h;->b:Ljk/s;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljk/s;->a()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object p0, p0, Lnk/h;->c:Ljk/a;

    .line 15
    .line 16
    iget-object p0, p0, Ljk/a;->i:Ljk/u;

    .line 17
    .line 18
    iget-object p0, p0, Ljk/u;->d:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, p0, v1}, Lvk/c;->a(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method
