.class public final LAa/j1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/j1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "TU;>;"
    }
.end annotation


# instance fields
.field public final a:Lsa/a;

.field public final b:LAa/j1$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LAa/j1$b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final c:LJa/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJa/m<",
            "TT;>;"
        }
    .end annotation
.end field

.field public d:Loa/c;

.field public final synthetic e:LAa/j1;


# direct methods
.method public constructor <init>(LAa/j1;Lsa/a;LAa/j1$b;LJa/m;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lsa/a;",
            "LAa/j1$b<",
            "TT;>;",
            "LJa/m<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LAa/j1$a;->e:LAa/j1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LAa/j1$a;->a:Lsa/a;

    .line 7
    .line 8
    iput-object p3, p0, LAa/j1$a;->b:LAa/j1$b;

    .line 9
    .line 10
    iput-object p4, p0, LAa/j1$a;->c:LJa/m;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 2

    .line 1
    iget-object v0, p0, LAa/j1$a;->b:LAa/j1$b;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, LAa/j1$b;->d:Z

    .line 5
    .line 6
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/j1$a;->a:Lsa/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lsa/a;->dispose()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LAa/j1$a;->c:LJa/m;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LJa/m;->onError(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TU;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, LAa/j1$a;->d:Loa/c;

    .line 2
    .line 3
    invoke-interface {p1}, Loa/c;->dispose()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LAa/j1$a;->b:LAa/j1$b;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p1, LAa/j1$b;->d:Z

    .line 10
    .line 11
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 2

    .line 1
    iget-object v0, p0, LAa/j1$a;->d:Loa/c;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lsa/d;->h(Loa/c;Loa/c;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, LAa/j1$a;->d:Loa/c;

    .line 10
    .line 11
    iget-object v0, p0, LAa/j1$a;->a:Lsa/a;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1, p1}, Lsa/a;->b(ILoa/c;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
