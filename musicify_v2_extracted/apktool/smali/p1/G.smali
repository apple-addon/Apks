.class public final Lp1/G;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Lz0/S;",
        "Lz0/Q;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lp1/H;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lp1/H;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp1/G;->a:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lp1/G;->b:Lp1/H;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lz0/S;

    .line 2
    .line 3
    iget-object p1, p0, Lp1/G;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object p0, p0, Lp1/G;->b:Lp1/H;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Landroid/content/Context;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Lp1/F;

    .line 15
    .line 16
    invoke-direct {v0, p1, p0}, Lp1/F;-><init>(Landroid/content/Context;Lp1/H;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method
