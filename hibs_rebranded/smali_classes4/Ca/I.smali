.class public final LCa/I;
.super Lja/K;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LCa/I$a;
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
.field public final a:Lja/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/Q<",
            "+TT;>;"
        }
    .end annotation
.end field

.field public final b:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TT;+TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/Q;Lra/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
            "+TT;>;",
            "Lra/o<",
            "-TT;+TR;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCa/I;->a:Lja/Q;

    .line 5
    .line 6
    iput-object p2, p0, LCa/I;->b:Lra/o;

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
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LCa/I;->a:Lja/Q;

    .line 2
    .line 3
    new-instance v1, LCa/I$a;

    .line 4
    .line 5
    iget-object v2, p0, LCa/I;->b:Lra/o;

    .line 6
    .line 7
    invoke-direct {v1, p1, v2}, LCa/I$a;-><init>(Lja/N;Lra/o;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lja/Q;->a(Lja/N;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
