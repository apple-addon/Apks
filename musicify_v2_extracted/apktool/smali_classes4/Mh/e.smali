.class public final LMh/e;
.super Lzh/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LMh/e$a;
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

.field public final b:LDh/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/e<",
            "-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lzh/m;LDh/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzh/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LMh/e;->a:Lzh/m;

    .line 5
    .line 6
    iput-object p2, p0, LMh/e;->b:LDh/e;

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
    new-instance v0, LMh/e$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LMh/e$a;-><init>(LMh/e;Lzh/o;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LMh/e;->a:Lzh/m;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lzh/m;->b(Lzh/o;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
