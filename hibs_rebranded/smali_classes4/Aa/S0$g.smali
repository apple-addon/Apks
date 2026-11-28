.class public final LAa/S0$g;
.super LIa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/S0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LIa/a<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LIa/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LIa/a<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Lja/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/B<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LIa/a;Lja/B;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LIa/a<",
            "TT;>;",
            "Lja/B<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LIa/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/S0$g;->a:LIa/a;

    .line 5
    .line 6
    iput-object p2, p0, LAa/S0$g;->b:Lja/B;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public h(Lra/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Loa/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/S0$g;->a:LIa/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LIa/a;->h(Lra/g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public subscribeActual(Lja/I;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/S0$g;->b:Lja/B;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lja/B;->subscribe(Lja/I;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
