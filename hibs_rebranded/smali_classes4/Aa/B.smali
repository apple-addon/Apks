.class public final LAa/B;
.super Lja/K;
.source "SourceFile"

# interfaces
.implements Lua/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/B$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/K<",
        "Ljava/lang/Long;",
        ">;",
        "Lua/d<",
        "Ljava/lang/Long;",
        ">;"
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


# direct methods
.method public constructor <init>(Lja/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/B;->a:Lja/G;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/B;->a:Lja/G;

    .line 2
    .line 3
    new-instance v1, LAa/B$a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, LAa/B$a;-><init>(Lja/N;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public b()Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/B<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LAa/A;

    .line 2
    .line 3
    iget-object v1, p0, LAa/B;->a:Lja/G;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LAa/A;-><init>(Lja/G;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method
