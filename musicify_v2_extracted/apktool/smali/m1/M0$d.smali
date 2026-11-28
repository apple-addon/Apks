.class public final Lm1/M0$d;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm1/M0;-><init>(Lm1/O0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lo1/E;",
        "Loi/p<",
        "-",
        "Lm1/N0;",
        "-",
        "LO1/a;",
        "+",
        "Lm1/b0;",
        ">;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lm1/M0;


# direct methods
.method public constructor <init>(Lm1/M0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm1/M0$d;->a:Lm1/M0;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lo1/E;

    .line 2
    .line 3
    check-cast p2, Loi/p;

    .line 4
    .line 5
    iget-object p0, p0, Lm1/M0$d;->a:Lm1/M0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lm1/M0;->a()Lm1/P;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    new-instance v0, Lm1/S;

    .line 12
    .line 13
    iget-object v1, p0, Lm1/P;->M:Ljava/lang/String;

    .line 14
    .line 15
    invoke-direct {v0, p0, p2, v1}, Lm1/S;-><init>(Lm1/P;Loi/p;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lo1/E;->d(Lm1/a0;)V

    .line 19
    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0
.end method
