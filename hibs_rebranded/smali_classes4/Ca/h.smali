.class public final LCa/h;
.super Lja/K;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LCa/h$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        ">",
        "Lja/K<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/Q<",
            "TT;>;"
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
.method public constructor <init>(Lja/Q;Lja/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
            "TT;>;",
            "Lja/G<",
            "TU;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCa/h;->a:Lja/Q;

    .line 5
    .line 6
    iput-object p2, p0, LCa/h;->b:Lja/G;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LCa/h;->b:Lja/G;

    .line 2
    .line 3
    new-instance v1, LCa/h$a;

    .line 4
    .line 5
    iget-object v2, p0, LCa/h;->a:Lja/Q;

    .line 6
    .line 7
    invoke-direct {v1, p1, v2}, LCa/h$a;-><init>(Lja/N;Lja/Q;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
