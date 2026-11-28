.class public final LAa/L0;
.super Lja/s;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/L0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/s<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/G<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Lra/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/c<",
            "TT;TT;TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/G;Lra/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Lra/c<",
            "TT;TT;TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/s;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/L0;->a:Lja/G;

    .line 5
    .line 6
    iput-object p2, p0, LAa/L0;->b:Lra/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public p1(Lja/v;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/L0;->a:Lja/G;

    .line 2
    .line 3
    new-instance v1, LAa/L0$a;

    .line 4
    .line 5
    iget-object v2, p0, LAa/L0;->b:Lra/c;

    .line 6
    .line 7
    invoke-direct {v1, p1, v2}, LAa/L0$a;-><init>(Lja/v;Lra/c;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
