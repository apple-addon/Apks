.class public final Lxa/V1$b;
.super LPa/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxa/V1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "B:",
        "Ljava/lang/Object;",
        ">",
        "LPa/b<",
        "TB;>;"
    }
.end annotation


# instance fields
.field public final b:Lxa/V1$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lxa/V1$c<",
            "TT;TB;*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lxa/V1$c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lxa/V1$c<",
            "TT;TB;*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LPa/b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxa/V1$b;->b:Lxa/V1$c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lxa/V1$b;->b:Lxa/V1$c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lxa/V1$c;->onComplete()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lxa/V1$b;->b:Lxa/V1$c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lxa/V1$c;->o(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TB;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/V1$b;->b:Lxa/V1$c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lxa/V1$c;->p(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
