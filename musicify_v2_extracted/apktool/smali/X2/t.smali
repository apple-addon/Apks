.class public final LX2/t;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "LX2/k;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Loi/a;


# direct methods
.method public constructor <init>(Loi/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX2/t;->a:Loi/a;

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
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LX2/k;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LX2/t;->a:Loi/a;

    .line 2
    .line 3
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
