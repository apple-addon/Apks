.class public final Lxh/c;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Lxh/o<",
        "Ljava/lang/Object;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/ui/modal/u0;

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:LI/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/l<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/ui/modal/u0;Loi/l;Loi/a;LI/l;Loi/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxh/c;->a:Lcom/apple/android/music/ui/modal/u0;

    .line 2
    .line 3
    iput-object p2, p0, Lxh/c;->b:Loi/l;

    .line 4
    .line 5
    iput-object p3, p0, Lxh/c;->c:Loi/a;

    .line 6
    .line 7
    iput-object p4, p0, Lxh/c;->d:LI/l;

    .line 8
    .line 9
    iput-object p5, p0, Lxh/c;->e:Loi/l;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v0, Lxh/o;

    .line 2
    .line 3
    iget-object v2, p0, Lxh/c;->b:Loi/l;

    .line 4
    .line 5
    iget-object v3, p0, Lxh/c;->c:Loi/a;

    .line 6
    .line 7
    iget-object v4, p0, Lxh/c;->d:LI/l;

    .line 8
    .line 9
    iget-object v5, p0, Lxh/c;->e:Loi/l;

    .line 10
    .line 11
    iget-object v1, p0, Lxh/c;->a:Lcom/apple/android/music/ui/modal/u0;

    .line 12
    .line 13
    invoke-direct/range {v0 .. v5}, Lxh/o;-><init>(Ljava/lang/Object;Loi/l;Loi/a;LI/l;Loi/l;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
