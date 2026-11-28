.class public final LT0/J$c;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT0/J;->x2()V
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
.field public final synthetic a:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "LT0/v;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LT0/J;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/F;LT0/J;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/F<",
            "LT0/v;",
            ">;",
            "LT0/J;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LT0/J$c;->a:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    iput-object p2, p0, LT0/J$c;->b:LT0/J;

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
    .locals 1

    .line 1
    iget-object v0, p0, LT0/J$c;->b:LT0/J;

    .line 2
    .line 3
    invoke-virtual {v0}, LT0/J;->t2()LT0/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, LT0/J$c;->a:Lkotlin/jvm/internal/F;

    .line 8
    .line 9
    iput-object v0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 10
    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    return-object p0
.end method
