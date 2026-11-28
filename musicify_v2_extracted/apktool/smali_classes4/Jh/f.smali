.class public final LJh/f;
.super Lzh/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJh/f$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lzh/g<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LMh/a;


# direct methods
.method public constructor <init>(LMh/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzh/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJh/f;->a:LMh/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Lzh/h;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/h<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LJh/f$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LJh/f$a;-><init>(Lzh/h;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LJh/f;->a:LMh/a;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lzh/m;->b(Lzh/o;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
