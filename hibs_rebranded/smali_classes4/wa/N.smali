.class public final Lwa/N;
.super Lja/B;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwa/N$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/B<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/i;


# direct methods
.method public constructor <init>(Lja/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/B;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/N;->a:Lja/i;

    .line 5
    .line 6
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
    iget-object v0, p0, Lwa/N;->a:Lja/i;

    .line 2
    .line 3
    new-instance v1, Lwa/N$a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lwa/N$a;-><init>(Lja/I;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lja/i;->a(Lja/f;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
