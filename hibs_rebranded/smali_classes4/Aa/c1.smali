.class public final LAa/c1;
.super Lja/K;
.source "SourceFile"

# interfaces
.implements Lua/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/c1$b;,
        LAa/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/K<",
        "Ljava/lang/Boolean;",
        ">;",
        "Lua/d<",
        "Ljava/lang/Boolean;",
        ">;"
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
            "+TT;>;"
        }
    .end annotation
.end field

.field public final c:Lra/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/d<",
            "-TT;-TT;>;"
        }
    .end annotation
.end field

.field public final d:I


# direct methods
.method public constructor <init>(Lja/G;Lja/G;Lra/d;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;",
            "Lra/d<",
            "-TT;-TT;>;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/c1;->a:Lja/G;

    .line 5
    .line 6
    iput-object p2, p0, LAa/c1;->b:Lja/G;

    .line 7
    .line 8
    iput-object p3, p0, LAa/c1;->c:Lra/d;

    .line 9
    .line 10
    iput p4, p0, LAa/c1;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v6, LAa/c1$a;

    .line 2
    .line 3
    iget v2, p0, LAa/c1;->d:I

    .line 4
    .line 5
    iget-object v3, p0, LAa/c1;->a:Lja/G;

    .line 6
    .line 7
    iget-object v4, p0, LAa/c1;->b:Lja/G;

    .line 8
    .line 9
    iget-object v5, p0, LAa/c1;->c:Lra/d;

    .line 10
    .line 11
    move-object v0, v6

    .line 12
    move-object v1, p1

    .line 13
    invoke-direct/range {v0 .. v5}, LAa/c1$a;-><init>(Lja/N;ILja/G;Lja/G;Lra/d;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, v6}, Lja/N;->onSubscribe(Loa/c;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v6}, LAa/c1$a;->d()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public b()Lja/B;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/B<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LAa/b1;

    .line 2
    .line 3
    iget-object v1, p0, LAa/c1;->a:Lja/G;

    .line 4
    .line 5
    iget-object v2, p0, LAa/c1;->b:Lja/G;

    .line 6
    .line 7
    iget-object v3, p0, LAa/c1;->c:Lra/d;

    .line 8
    .line 9
    iget v4, p0, LAa/c1;->d:I

    .line 10
    .line 11
    invoke-direct {v0, v1, v2, v3, v4}, LAa/b1;-><init>(Lja/G;Lja/G;Lra/d;I)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method
