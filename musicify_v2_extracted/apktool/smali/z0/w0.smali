.class public final Lz0/w0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz0/w0$a;
    }
.end annotation


# instance fields
.field public final a:LH0/a;

.field public final b:LH0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH0/c<",
            "Lz0/w0$a;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lb9/Y;


# direct methods
.method public constructor <init>(LI/q0;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LH0/a;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lz0/w0;->a:LH0/a;

    .line 11
    .line 12
    new-instance v0, LH0/c;

    .line 13
    .line 14
    invoke-direct {v0}, LH0/c;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lz0/w0;->b:LH0/c;

    .line 18
    .line 19
    new-instance v0, Lb9/Y;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-direct {v0, p0, p1, v1}, Lb9/Y;-><init>(Ljava/lang/Object;Loi/a;I)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lz0/w0;->c:Lb9/Y;

    .line 26
    .line 27
    return-void
.end method
