.class public final Lp1/U$b;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp1/U;->o(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Ljava/lang/Throwable;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lp1/U;

.field public final synthetic b:Lp1/U$c;


# direct methods
.method public constructor <init>(Lp1/U;Lp1/U$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp1/U$b;->a:Lp1/U;

    .line 2
    .line 3
    iput-object p2, p0, Lp1/U$b;->b:Lp1/U$c;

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
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object p1, p0, Lp1/U$b;->a:Lp1/U;

    .line 4
    .line 5
    iget-object p1, p1, Lp1/U;->a:Landroid/view/Choreographer;

    .line 6
    .line 7
    iget-object p0, p0, Lp1/U$b;->b:Lp1/U$c;

    .line 8
    .line 9
    invoke-virtual {p1, p0}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 10
    .line 11
    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    return-object p0
.end method
