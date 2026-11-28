.class public final LCa/N;
.super Lja/K;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LCa/N$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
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
            "+TT;>;"
        }
    .end annotation
.end field

.field public final b:Lja/J;


# direct methods
.method public constructor <init>(Lja/Q;Lja/J;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
            "+TT;>;",
            "Lja/J;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCa/N;->a:Lja/Q;

    .line 5
    .line 6
    iput-object p2, p0, LCa/N;->b:Lja/J;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LCa/N$a;

    .line 2
    .line 3
    iget-object v1, p0, LCa/N;->a:Lja/Q;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, LCa/N$a;-><init>(Lja/N;Lja/Q;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lja/N;->onSubscribe(Loa/c;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LCa/N;->b:Lja/J;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lja/J;->e(Ljava/lang/Runnable;)Loa/c;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, v0, LCa/N$a;->b:Lsa/g;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lsa/g;->a(Loa/c;)Z

    .line 20
    .line 21
    .line 22
    return-void
.end method
