.class public final LR1/b$g$b;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR1/b$g;->h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Lm1/y0$a;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LR1/s;

.field public final synthetic b:Lo1/E;


# direct methods
.method public constructor <init>(LR1/s;Lo1/E;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR1/b$g$b;->a:LR1/s;

    .line 2
    .line 3
    iput-object p2, p0, LR1/b$g$b;->b:Lo1/E;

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
    check-cast p1, Lm1/y0$a;

    .line 2
    .line 3
    iget-object p1, p0, LR1/b$g$b;->a:LR1/s;

    .line 4
    .line 5
    iget-object p0, p0, LR1/b$g$b;->b:Lo1/E;

    .line 6
    .line 7
    invoke-static {p1, p0}, LR1/d;->a(LR1/s;Lo1/E;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method
