.class public final LS1/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# instance fields
.field public final synthetic a:LS1/L;

.field public final synthetic b:LO1/n;


# direct methods
.method public constructor <init>(LS1/L;LO1/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS1/s;->a:LS1/L;

    .line 5
    .line 6
    iput-object p2, p0, LS1/s;->b:LO1/n;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/d0;",
            "Ljava/util/List<",
            "+",
            "Lm1/Z;",
            ">;J)",
            "Lm1/b0;"
        }
    .end annotation

    .line 1
    iget-object p2, p0, LS1/s;->a:LS1/L;

    .line 2
    .line 3
    iget-object p0, p0, LS1/s;->b:LO1/n;

    .line 4
    .line 5
    invoke-virtual {p2, p0}, LS1/L;->setParentLayoutDirection(LO1/n;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    sget-object p3, LS1/s$a;->a:LS1/s$a;

    .line 12
    .line 13
    invoke-interface {p1, p2, p2, p0, p3}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
