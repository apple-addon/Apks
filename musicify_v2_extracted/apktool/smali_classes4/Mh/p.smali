.class public final LMh/p;
.super Lzh/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LMh/p$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lzh/c<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final b:Lzh/m;


# direct methods
.method public constructor <init>(Lzh/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzh/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LMh/p;->b:Lzh/m;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final h(Lzh/f;)V
    .locals 1

    .line 1
    new-instance v0, LMh/p$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LQh/c;-><init>(Lzh/f;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LMh/p;->b:Lzh/m;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lzh/m;->b(Lzh/o;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
