.class public final LAa/H1$a;
.super LJa/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/H1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "LJa/e<",
        "TV;>;"
    }
.end annotation


# instance fields
.field public final b:LAa/H1$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LAa/H1$c<",
            "TT;*TV;>;"
        }
    .end annotation
.end field

.field public final c:LOa/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LOa/j<",
            "TT;>;"
        }
    .end annotation
.end field

.field public d:Z


# direct methods
.method public constructor <init>(LAa/H1$c;LOa/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAa/H1$c<",
            "TT;*TV;>;",
            "LOa/j<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LJa/e;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/H1$a;->b:LAa/H1$c;

    .line 5
    .line 6
    iput-object p2, p0, LAa/H1$a;->c:LOa/j;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LAa/H1$a;->d:Z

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
    iput-boolean v0, p0, LAa/H1$a;->d:Z

    .line 8
    .line 9
    iget-object v0, p0, LAa/H1$a;->b:LAa/H1$c;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, LAa/H1$c;->i(LAa/H1$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LAa/H1$a;->d:Z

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
    iput-boolean v0, p0, LAa/H1$a;->d:Z

    .line 11
    .line 12
    iget-object v0, p0, LAa/H1$a;->b:LAa/H1$c;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, LAa/H1$c;->l(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJa/e;->dispose()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LAa/H1$a;->onComplete()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
