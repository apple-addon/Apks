.class public final LR1/o;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lm1/w0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LR1/n;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/F;LR1/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/F<",
            "Lm1/w0;",
            ">;",
            "LR1/n;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LR1/o;->a:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    iput-object p2, p0, LR1/o;->b:LR1/n;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lm1/x0;->a:Lz0/T;

    .line 2
    .line 3
    iget-object v1, p0, LR1/o;->b:LR1/n;

    .line 4
    .line 5
    invoke-static {v1, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object p0, p0, LR1/o;->a:Lkotlin/jvm/internal/F;

    .line 10
    .line 11
    iput-object v0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method
