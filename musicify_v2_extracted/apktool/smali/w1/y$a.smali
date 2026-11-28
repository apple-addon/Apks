.class public final Lw1/y$a;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/G0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw1/y;->b(Lw1/l;Loi/l;)Lw1/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic L:Lkotlin/jvm/internal/n;


# direct methods
.method public constructor <init>(Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lw1/L;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    check-cast p1, Lkotlin/jvm/internal/n;

    .line 2
    .line 3
    iput-object p1, p0, Lw1/y$a;->L:Lkotlin/jvm/internal/n;

    .line 4
    .line 5
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final I0(Lw1/L;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lw1/y$a;->L:Lkotlin/jvm/internal/n;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method
