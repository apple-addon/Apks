.class public final LR1/s$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR1/s;->setReleaseBlock(Loi/l;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LR1/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LR1/s<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LR1/s;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LR1/s<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LR1/s$a;->a:LR1/s;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object p0, p0, LR1/s$a;->a:LR1/s;

    .line 2
    .line 3
    invoke-virtual {p0}, LR1/s;->getReleaseBlock()Loi/l;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LR1/s;->g0:Landroid/view/View;

    .line 8
    .line 9
    invoke-interface {v0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    invoke-static {p0}, LR1/s;->l(LR1/s;)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method
