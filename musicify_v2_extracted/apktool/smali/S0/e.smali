.class public final LS0/e;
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
.field public final synthetic a:LS0/d;

.field public final synthetic b:LS0/f;


# direct methods
.method public constructor <init>(LS0/d;LS0/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS0/e;->a:LS0/d;

    .line 2
    .line 3
    iput-object p2, p0, LS0/e;->b:LS0/f;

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
    iget-object v0, p0, LS0/e;->a:LS0/d;

    .line 2
    .line 3
    iget-object v0, v0, LS0/d;->T:Loi/l;

    .line 4
    .line 5
    iget-object p0, p0, LS0/e;->b:LS0/f;

    .line 6
    .line 7
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method
