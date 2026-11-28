.class public abstract LI/Y;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "E:",
        "LAj/C;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public final c:LF/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/B<",
            "TE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x12c

    .line 5
    .line 6
    iput v0, p0, LI/Y;->a:I

    .line 7
    .line 8
    sget-object v0, LF/l;->a:LF/B;

    .line 9
    .line 10
    new-instance v0, LF/B;

    .line 11
    .line 12
    invoke-direct {v0}, LF/B;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, LI/Y;->c:LF/B;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(ILjava/lang/Object;)LAj/C;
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
