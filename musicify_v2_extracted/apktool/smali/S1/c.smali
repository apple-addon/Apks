.class public final LS1/c;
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
.field public final synthetic a:LS1/J;

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LS1/H;

.field public final synthetic d:LO1/n;


# direct methods
.method public constructor <init>(LS1/J;Loi/a;LS1/H;LO1/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS1/J;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LS1/H;",
            "LO1/n;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LS1/c;->a:LS1/J;

    .line 2
    .line 3
    iput-object p2, p0, LS1/c;->b:Loi/a;

    .line 4
    .line 5
    iput-object p3, p0, LS1/c;->c:LS1/H;

    .line 6
    .line 7
    iput-object p4, p0, LS1/c;->d:LO1/n;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LS1/c;->a:LS1/J;

    .line 2
    .line 3
    iget-object v1, p0, LS1/c;->b:Loi/a;

    .line 4
    .line 5
    iget-object v2, p0, LS1/c;->c:LS1/H;

    .line 6
    .line 7
    iget-object p0, p0, LS1/c;->d:LO1/n;

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2, p0}, LS1/J;->d(Loi/a;LS1/H;LO1/n;)V

    .line 10
    .line 11
    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    return-object p0
.end method
