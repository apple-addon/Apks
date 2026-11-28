.class public final Li1/h$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li1/h;->t2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Li1/h;",
        "Lo1/K0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/B;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/B;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li1/h$a;->a:Lkotlin/jvm/internal/B;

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
    .locals 0

    .line 1
    check-cast p1, Li1/h;

    .line 2
    .line 3
    iget-boolean p1, p1, Li1/h;->Q:Z

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Li1/h$a;->a:Lkotlin/jvm/internal/B;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    iput-boolean p1, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 11
    .line 12
    sget-object p0, Lo1/K0;->CancelTraversal:Lo1/K0;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    sget-object p0, Lo1/K0;->ContinueTraversal:Lo1/K0;

    .line 16
    .line 17
    return-object p0
.end method
