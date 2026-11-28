.class public final LMh/g;
.super Lzh/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LMh/g$a;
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
.field public final a:Lzh/m;

.field public final b:LG6/j;


# direct methods
.method public constructor <init>(Lzh/m;LG6/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzh/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LMh/g;->a:Lzh/m;

    .line 5
    .line 6
    iput-object p2, p0, LMh/g;->b:LG6/j;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final k(Lzh/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LMh/g$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LMh/g$a;-><init>(LMh/g;Lzh/o;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LMh/g;->a:Lzh/m;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lzh/m;->b(Lzh/o;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
