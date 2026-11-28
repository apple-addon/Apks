.class public final LR0/h$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR0/h;->B0(LR0/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LR0/h;",
        "Lo1/K0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LR0/d;


# direct methods
.method public constructor <init>(LR0/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR0/h$a;->a:LR0/d;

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
    .locals 1

    .line 1
    check-cast p1, LR0/h;

    .line 2
    .line 3
    iget-object v0, p1, LO0/i$c;->a:LO0/i$c;

    .line 4
    .line 5
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lo1/K0;->SkipSubtreeAndContinueTraversal:Lo1/K0;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object v0, p1, LR0/h;->T:LR0/k;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object p0, p0, LR0/h$a;->a:LR0/d;

    .line 17
    .line 18
    invoke-interface {v0, p0}, LR0/k;->B0(LR0/d;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
    iput-object p0, p1, LR0/h;->T:LR0/k;

    .line 23
    .line 24
    iput-object p0, p1, LR0/h;->Q:LR0/h;

    .line 25
    .line 26
    sget-object p0, Lo1/K0;->ContinueTraversal:Lo1/K0;

    .line 27
    .line 28
    return-object p0
.end method
