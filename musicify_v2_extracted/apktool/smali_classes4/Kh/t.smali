.class public final LKh/t;
.super Lzh/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKh/t$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lzh/m<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lzh/i;

.field public final b:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(Lzh/i;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzh/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/t;->a:Lzh/i;

    .line 5
    .line 6
    iput-object p2, p0, LKh/t;->b:Ljava/lang/Boolean;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final k(Lzh/o;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LKh/t$a;

    .line 2
    .line 3
    iget-object v1, p0, LKh/t;->b:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, LKh/t$a;-><init>(Lzh/o;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LKh/t;->a:Lzh/i;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lzh/i;->d(Lzh/k;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
