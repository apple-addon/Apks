.class public final LMh/c;
.super Lzh/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LMh/c$a;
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

.field public final b:LDh/a;


# direct methods
.method public constructor <init>(Lzh/m;LDh/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzh/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LMh/c;->a:Lzh/m;

    .line 5
    .line 6
    iput-object p2, p0, LMh/c;->b:LDh/a;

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
    new-instance v0, LMh/c$a;

    .line 2
    .line 3
    iget-object v1, p0, LMh/c;->b:LDh/a;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, LMh/c$a;-><init>(Lzh/o;LDh/a;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LMh/c;->a:Lzh/m;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lzh/m;->b(Lzh/o;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
