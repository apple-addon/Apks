.class public final LH/i;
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
.field public final synthetic a:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Object;"
        }
    .end annotation
.end field

.field public final synthetic c:LH/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH/r<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LM0/q;Ljava/lang/Object;LH/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM0/q<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            "LH/r<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LH/i;->a:LM0/q;

    .line 2
    .line 3
    iput-object p2, p0, LH/i;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LH/i;->c:LH/r;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lz0/S;

    .line 2
    .line 3
    new-instance p1, LH/h;

    .line 4
    .line 5
    iget-object v0, p0, LH/i;->a:LM0/q;

    .line 6
    .line 7
    iget-object v1, p0, LH/i;->b:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object p0, p0, LH/i;->c:LH/r;

    .line 10
    .line 11
    invoke-direct {p1, v0, v1, p0}, LH/h;-><init>(LM0/q;Ljava/lang/Object;LH/r;)V

    .line 12
    .line 13
    .line 14
    return-object p1
.end method
