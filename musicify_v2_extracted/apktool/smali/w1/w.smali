.class public final Lw1/w;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Lw1/L;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lw1/l;


# direct methods
.method public constructor <init>(Lw1/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw1/w;->a:Lw1/l;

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
    .locals 0

    .line 1
    check-cast p1, Lw1/L;

    .line 2
    .line 3
    iget-object p0, p0, Lw1/w;->a:Lw1/l;

    .line 4
    .line 5
    iget p0, p0, Lw1/l;->a:I

    .line 6
    .line 7
    invoke-static {p1, p0}, Lw1/H;->n(Lw1/L;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method
