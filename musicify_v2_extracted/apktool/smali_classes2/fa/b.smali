.class public final Lfa/b;
.super Lfa/c;
.source "MusicApp"


# instance fields
.field public final c:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/lifecycle/H;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "subtitle"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x6

    .line 7
    const/4 v1, 0x3

    .line 8
    invoke-direct {p0, v0, v1}, Lfa/c;-><init>(II)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lfa/b;->c:Landroidx/lifecycle/H;

    .line 12
    .line 13
    return-void
.end method
