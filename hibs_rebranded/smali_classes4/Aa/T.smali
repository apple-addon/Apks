.class public final LAa/T;
.super Lja/K;
.source "SourceFile"

# interfaces
.implements Lua/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/T$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/K<",
        "TT;>;",
        "Lua/d<",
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

.field public final b:J

.field public final c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/G;JLjava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;JTT;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/T;->a:Lja/G;

    .line 5
    .line 6
    iput-wide p2, p0, LAa/T;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LAa/T;->c:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/T;->a:Lja/G;

    .line 2
    .line 3
    new-instance v1, LAa/T$a;

    .line 4
    .line 5
    iget-wide v2, p0, LAa/T;->b:J

    .line 6
    .line 7
    iget-object v4, p0, LAa/T;->c:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {v1, p1, v2, v3, v4}, LAa/T$a;-><init>(Lja/N;JLjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public b()Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v6, LAa/Q;

    .line 2
    .line 3
    iget-object v1, p0, LAa/T;->a:Lja/G;

    .line 4
    .line 5
    iget-wide v2, p0, LAa/T;->b:J

    .line 6
    .line 7
    iget-object v4, p0, LAa/T;->c:Ljava/lang/Object;

    .line 8
    .line 9
    const/4 v5, 0x1

    .line 10
    move-object v0, v6

    .line 11
    invoke-direct/range {v0 .. v5}, LAa/Q;-><init>(Lja/G;JLjava/lang/Object;Z)V

    .line 12
    .line 13
    .line 14
    invoke-static {v6}, LLa/a;->T(Lja/B;)Lja/B;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method
