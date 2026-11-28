.class public final LX/C;
.super LW/r;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LW/r<",
        "LX/s;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Loi/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/r<",
            "LX/K;",
            "Ljava/lang/Integer;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LW/y0;


# direct methods
.method public constructor <init>(Loi/r;Loi/l;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/r<",
            "-",
            "LX/K;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/lang/Object;",
            ">;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LW/r;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX/C;->a:Loi/r;

    .line 5
    .line 6
    iput-object p2, p0, LX/C;->b:Loi/l;

    .line 7
    .line 8
    new-instance v0, LW/y0;

    .line 9
    .line 10
    invoke-direct {v0}, LW/y0;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v1, LX/s;

    .line 14
    .line 15
    invoke-direct {v1, p2, p1}, LX/s;-><init>(Loi/l;Loi/r;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p3, v1}, LW/y0;->a(ILW/r$a;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, LX/C;->c:LW/y0;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final i()LW/y0;
    .locals 0

    .line 1
    iget-object p0, p0, LX/C;->c:LW/y0;

    .line 2
    .line 3
    return-object p0
.end method
