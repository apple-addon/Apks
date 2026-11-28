.class public final LS1/w;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LO1/l;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LS1/L;


# direct methods
.method public constructor <init>(LS1/L;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS1/w;->a:LS1/L;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LO1/l;

    .line 2
    .line 3
    iget-wide v0, p1, LO1/l;->a:J

    .line 4
    .line 5
    new-instance p1, LO1/l;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1}, LO1/l;-><init>(J)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, LS1/w;->a:LS1/L;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LS1/L;->setPopupContentSize-fhxjrPA(LO1/l;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, LS1/L;->o()V

    .line 16
    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0
.end method
