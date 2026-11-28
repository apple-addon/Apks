.class public final LAa/m1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/m1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lja/I<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/I;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/I<",
            "-TT;>;"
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

.field public final c:Lsa/g;

.field public d:Z


# direct methods
.method public constructor <init>(Lja/I;Lja/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;",
            "Lja/G<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/m1$a;->a:Lja/I;

    .line 5
    .line 6
    iput-object p2, p0, LAa/m1$a;->b:Lja/G;

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, LAa/m1$a;->d:Z

    .line 10
    .line 11
    new-instance p1, Lsa/g;

    .line 12
    .line 13
    invoke-direct {p1}, Lsa/g;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, LAa/m1$a;->c:Lsa/g;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LAa/m1$a;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, LAa/m1$a;->d:Z

    .line 7
    .line 8
    iget-object v0, p0, LAa/m1$a;->b:Lja/G;

    .line 9
    .line 10
    invoke-interface {v0, p0}, Lja/G;->subscribe(Lja/I;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LAa/m1$a;->a:Lja/I;

    .line 15
    .line 16
    invoke-interface {v0}, Lja/I;->onComplete()V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/m1$a;->a:Lja/I;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lja/I;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LAa/m1$a;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, LAa/m1$a;->d:Z

    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, LAa/m1$a;->a:Lja/I;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Lja/I;->onNext(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/m1$a;->c:Lsa/g;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lsa/g;->b(Loa/c;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
