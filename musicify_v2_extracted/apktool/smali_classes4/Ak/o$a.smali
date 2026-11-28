.class public final LAk/o$a;
.super LAk/o;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAk/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<ResponseT:",
        "Ljava/lang/Object;",
        "ReturnT:",
        "Ljava/lang/Object;",
        ">",
        "LAk/o<",
        "TResponseT;TReturnT;>;"
    }
.end annotation


# instance fields
.field public final d:LAk/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LAk/e<",
            "TResponseT;TReturnT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LAk/D;Ljk/e$a;LAk/h;LAk/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAk/D;",
            "Ljk/e$a;",
            "LAk/h<",
            "Ljk/F;",
            "TResponseT;>;",
            "LAk/e<",
            "TResponseT;TReturnT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3}, LAk/o;-><init>(LAk/D;Ljk/e$a;LAk/h;)V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, LAk/o$a;->d:LAk/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(LAk/v;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LAk/o$a;->d:LAk/e;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LAk/e;->b(LAk/v;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
