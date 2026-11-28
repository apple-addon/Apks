.class public final LI/X$b;
.super LI/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI/X;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LI/Y<",
        "TT;",
        "LI/X$a<",
        "TT;>;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LI/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final b(ILjava/lang/Object;)LI/X$a;
    .locals 1

    .line 1
    new-instance v0, LI/X$a;

    .line 2
    .line 3
    invoke-direct {v0, p2}, LI/X$a;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LI/Y;->c:LF/B;

    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, LF/B;->i(ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
