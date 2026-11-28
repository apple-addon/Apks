.class public final LAa/H$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/H$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LAa/H$a;


# direct methods
.method public constructor <init>(LAa/H$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LAa/H$a$a;->a:LAa/H$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/H$a$a;->a:LAa/H$a;

    .line 2
    .line 3
    iget-object v0, v0, LAa/H$a;->b:Lja/I;

    .line 4
    .line 5
    invoke-interface {v0}, Lja/I;->onComplete()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/H$a$a;->a:LAa/H$a;

    .line 2
    .line 3
    iget-object v0, v0, LAa/H$a;->b:Lja/I;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lja/I;->onError(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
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
    iget-object v0, p0, LAa/H$a$a;->a:LAa/H$a;

    .line 2
    .line 3
    iget-object v0, v0, LAa/H$a;->b:Lja/I;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lja/I;->onNext(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/H$a$a;->a:LAa/H$a;

    .line 2
    .line 3
    iget-object v0, v0, LAa/H$a;->a:Lsa/g;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lsa/g;->b(Loa/c;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method
