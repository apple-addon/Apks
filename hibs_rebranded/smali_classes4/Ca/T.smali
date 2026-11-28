.class public final LCa/T;
.super Lja/B;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LCa/T$a;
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
.field public final a:Lja/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/Q<",
            "+TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/Q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/B;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCa/T;->a:Lja/Q;

    .line 5
    .line 6
    return-void
.end method

.method public static d(Lja/I;)Lja/N;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/I<",
            "-TT;>;)",
            "Lja/N<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LCa/T$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LCa/T$a;-><init>(Lja/I;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public subscribeActual(Lja/I;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LCa/T;->a:Lja/Q;

    .line 2
    .line 3
    invoke-static {p1}, LCa/T;->d(Lja/I;)Lja/N;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lja/Q;->a(Lja/N;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
