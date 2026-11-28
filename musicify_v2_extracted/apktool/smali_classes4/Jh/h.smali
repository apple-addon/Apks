.class public final LJh/h;
.super LJh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJh/h$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LJh/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final b:Lzh/l;


# direct methods
.method public constructor <init>(Lzh/g;Lzh/l;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LJh/a;-><init>(Lzh/g;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LJh/h;->b:Lzh/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Lzh/h;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/h<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LJh/h$a;

    .line 2
    .line 3
    iget-object v1, p0, LJh/h;->b:Lzh/l;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, LJh/h$a;-><init>(Lzh/h;Lzh/l;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LJh/a;->a:Lzh/g;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lzh/g;->b(Lzh/h;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
