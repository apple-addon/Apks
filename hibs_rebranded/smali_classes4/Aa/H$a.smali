.class public final LAa/H$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/H$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "TU;>;"
    }
.end annotation


# instance fields
.field public final a:Lsa/g;

.field public final b:Lja/I;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/I<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public c:Z

.field public final synthetic d:LAa/H;


# direct methods
.method public constructor <init>(LAa/H;Lsa/g;Lja/I;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lsa/g;",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LAa/H$a;->d:LAa/H;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LAa/H$a;->a:Lsa/g;

    .line 7
    .line 8
    iput-object p3, p0, LAa/H$a;->b:Lja/I;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LAa/H$a;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LAa/H$a;->c:Z

    .line 8
    .line 9
    iget-object v0, p0, LAa/H$a;->d:LAa/H;

    .line 10
    .line 11
    iget-object v0, v0, LAa/H;->a:Lja/G;

    .line 12
    .line 13
    new-instance v1, LAa/H$a$a;

    .line 14
    .line 15
    invoke-direct {v1, p0}, LAa/H$a$a;-><init>(LAa/H$a;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LAa/H$a;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, LAa/H$a;->c:Z

    .line 11
    .line 12
    iget-object v0, p0, LAa/H$a;->b:Lja/I;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Lja/I;->onError(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TU;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LAa/H$a;->onComplete()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/H$a;->a:Lsa/g;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lsa/g;->b(Loa/c;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
