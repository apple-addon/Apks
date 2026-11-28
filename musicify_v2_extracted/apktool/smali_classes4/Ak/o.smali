.class public abstract LAk/o;
.super LAk/H;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAk/o$b;,
        LAk/o$c;,
        LAk/o$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<ResponseT:",
        "Ljava/lang/Object;",
        "ReturnT:",
        "Ljava/lang/Object;",
        ">",
        "LAk/H<",
        "TReturnT;>;"
    }
.end annotation


# instance fields
.field public final a:LAk/D;

.field public final b:Ljk/e$a;

.field public final c:LAk/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LAk/h<",
            "Ljk/F;",
            "TResponseT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LAk/D;Ljk/e$a;LAk/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAk/D;",
            "Ljk/e$a;",
            "LAk/h<",
            "Ljk/F;",
            "TResponseT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LAk/H;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAk/o;->a:LAk/D;

    .line 5
    .line 6
    iput-object p2, p0, LAk/o;->b:Ljk/e$a;

    .line 7
    .line 8
    iput-object p3, p0, LAk/o;->c:LAk/h;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a([Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v0, LAk/v;

    .line 2
    .line 3
    iget-object v5, p0, LAk/o;->c:LAk/h;

    .line 4
    .line 5
    iget-object v1, p0, LAk/o;->a:LAk/D;

    .line 6
    .line 7
    iget-object v4, p0, LAk/o;->b:Ljk/e$a;

    .line 8
    .line 9
    move-object v3, p1

    .line 10
    move-object v2, p2

    .line 11
    invoke-direct/range {v0 .. v5}, LAk/v;-><init>(LAk/D;Ljava/lang/Object;[Ljava/lang/Object;Ljk/e$a;LAk/h;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0, v3}, LAk/o;->c(LAk/v;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public abstract c(LAk/v;[Ljava/lang/Object;)Ljava/lang/Object;
.end method
