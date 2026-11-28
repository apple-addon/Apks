.class public final LJ4/k$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/k;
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
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final b:LJ4/q4;

.field public final c:Ljava/util/ArrayDeque;

.field public d:LJ4/s4;

.field public e:Lz3/F$a;

.field public f:Lz3/F$a;

.field public g:Z

.field public h:Lz3/F$a;


# direct methods
.method public constructor <init>(Ljava/lang/Object;LJ4/q4;LJ4/s4;Lz3/F$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "LJ4/q4;",
            "LJ4/s4;",
            "Lz3/F$a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/k$b;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/k$b;->b:LJ4/q4;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/k$b;->d:LJ4/s4;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/k$b;->e:Lz3/F$a;

    .line 11
    .line 12
    new-instance p1, Ljava/util/ArrayDeque;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, LJ4/k$b;->c:Ljava/util/ArrayDeque;

    .line 18
    .line 19
    sget-object p1, Lz3/F$a;->b:Lz3/F$a;

    .line 20
    .line 21
    iput-object p1, p0, LJ4/k$b;->h:Lz3/F$a;

    .line 22
    .line 23
    return-void
.end method
