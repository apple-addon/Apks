.class public final LAa/H;
.super Lja/B;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/H$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        ">",
        "Lja/B<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/G<",
            "+TT;>;"
        }
    .end annotation
.end field

.field public final b:Lja/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/G<",
            "TU;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/G;Lja/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "TU;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/B;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/H;->a:Lja/G;

    .line 5
    .line 6
    iput-object p2, p0, LAa/H;->b:Lja/G;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public subscribeActual(Lja/I;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lsa/g;

    .line 2
    .line 3
    invoke-direct {v0}, Lsa/g;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lja/I;->onSubscribe(Loa/c;)V

    .line 7
    .line 8
    .line 9
    new-instance v1, LAa/H$a;

    .line 10
    .line 11
    invoke-direct {v1, p0, v0, p1}, LAa/H$a;-><init>(LAa/H;Lsa/g;Lja/I;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, LAa/H;->b:Lja/G;

    .line 15
    .line 16
    invoke-interface {p1, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
