.class public final LAa/M0;
.super Lja/K;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/M0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lja/K<",
        "TR;>;"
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

.field public final b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TR;"
        }
    .end annotation
.end field

.field public final c:Lra/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/c<",
            "TR;-TT;TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/G;Ljava/lang/Object;Lra/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;TR;",
            "Lra/c<",
            "TR;-TT;TR;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/M0;->a:Lja/G;

    .line 5
    .line 6
    iput-object p2, p0, LAa/M0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, LAa/M0;->c:Lra/c;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/M0;->a:Lja/G;

    .line 2
    .line 3
    new-instance v1, LAa/M0$a;

    .line 4
    .line 5
    iget-object v2, p0, LAa/M0;->c:Lra/c;

    .line 6
    .line 7
    iget-object v3, p0, LAa/M0;->b:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {v1, p1, v2, v3}, LAa/M0$a;-><init>(Lja/N;Lra/c;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
