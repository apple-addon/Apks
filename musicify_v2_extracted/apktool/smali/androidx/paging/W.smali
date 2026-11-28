.class public final Landroidx/paging/W;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/g<",
            "Landroidx/paging/C<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field public final b:Landroidx/paging/F$c;

.field public final c:Landroidx/paging/F$b;

.field public final d:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Landroidx/paging/C$b<",
            "TT;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LQj/g;Landroidx/paging/F$c;Landroidx/paging/F$b;Loi/a;)V
    .locals 1

    .line 1
    const-string v0, "uiReceiver"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "hintReceiver"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "cachedPageEvent"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Landroidx/paging/W;->a:LQj/g;

    .line 20
    .line 21
    iput-object p2, p0, Landroidx/paging/W;->b:Landroidx/paging/F$c;

    .line 22
    .line 23
    iput-object p3, p0, Landroidx/paging/W;->c:Landroidx/paging/F$b;

    .line 24
    .line 25
    iput-object p4, p0, Landroidx/paging/W;->d:Loi/a;

    .line 26
    .line 27
    return-void
.end method
