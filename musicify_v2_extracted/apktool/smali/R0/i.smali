.class public final LR0/i;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LR0/d;",
        "LR0/k;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LU5/G;

.field public final synthetic b:Ll0/g1;


# direct methods
.method public constructor <init>(LU5/G;Ll0/g1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR0/i;->a:LU5/G;

    .line 2
    .line 3
    iput-object p2, p0, LR0/i;->b:Ll0/g1;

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
    .locals 1

    .line 1
    check-cast p1, LR0/d;

    .line 2
    .line 3
    iget-object v0, p0, LR0/i;->a:LU5/G;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LU5/G;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, LR0/i;->b:Ll0/g1;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method
