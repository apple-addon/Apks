.class public LU7/d$c;
.super LU7/d$b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU7/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LU7/d<",
        "TE;>.b;"
    }
.end annotation


# instance fields
.field public final synthetic e:LU7/d;


# direct methods
.method public constructor <init>(LU7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU7/d$c;->e:LU7/d;

    invoke-direct {p0, p1}, LU7/d$b;-><init>(LU7/d;)V

    return-void
.end method

.method public synthetic constructor <init>(LU7/d;LU7/d$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LU7/d$c;-><init>(LU7/d;)V

    return-void
.end method


# virtual methods
.method public b()LU7/d$e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LU7/d$e<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LU7/d$c;->e:LU7/d;

    .line 2
    .line 3
    iget-object v0, v0, LU7/d;->b:LU7/d$e;

    .line 4
    .line 5
    return-object v0
.end method

.method public c(LU7/d$e;)LU7/d$e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LU7/d$e<",
            "TE;>;)",
            "LU7/d$e<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object p1, p1, LU7/d$e;->b:LU7/d$e;

    .line 2
    .line 3
    return-object p1
.end method
