.class public final LS1/p;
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
.field public final synthetic a:LS1/L;

.field public final synthetic b:LS1/S;


# direct methods
.method public constructor <init>(LS1/L;LS1/S;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS1/p;->a:LS1/L;

    .line 2
    .line 3
    iput-object p2, p0, LS1/p;->b:LS1/S;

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
    .locals 0

    .line 1
    check-cast p1, Lz0/S;

    .line 2
    .line 3
    iget-object p1, p0, LS1/p;->a:LS1/L;

    .line 4
    .line 5
    iget-object p0, p0, LS1/p;->b:LS1/S;

    .line 6
    .line 7
    invoke-virtual {p1, p0}, LS1/L;->setPositionProvider(LS1/S;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, LS1/L;->o()V

    .line 11
    .line 12
    .line 13
    new-instance p0, LS1/o;

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    invoke-direct {p0, p1}, LS1/o;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method
