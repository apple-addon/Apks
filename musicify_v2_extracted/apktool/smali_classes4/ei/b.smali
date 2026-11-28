.class public abstract Lei/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lei/e$b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<B::",
        "Lei/e$a;",
        "E::TB;>",
        "Ljava/lang/Object;",
        "Lei/e$b<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lei/e$a;",
            "TE;>;"
        }
    .end annotation
.end field

.field public final b:Lei/e$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lei/e$b<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lei/e$b;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lei/e$b<",
            "TB;>;",
            "Loi/l<",
            "-",
            "Lei/e$a;",
            "+TE;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "baseKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lei/b;->a:Loi/l;

    .line 10
    .line 11
    instance-of p2, p1, Lei/b;

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    check-cast p1, Lei/b;

    .line 16
    .line 17
    iget-object p1, p1, Lei/b;->b:Lei/e$b;

    .line 18
    .line 19
    :cond_0
    iput-object p1, p0, Lei/b;->b:Lei/e$b;

    .line 20
    .line 21
    return-void
.end method
