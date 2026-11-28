.class public final LUf/f;
.super LUf/h$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LUf/h<",
        "Ljava/lang/Object;",
        ">.a<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LUf/h;


# direct methods
.method public constructor <init>(LUf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LUf/f;->e:LUf/h;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LUf/h$a;-><init>(LUf/h;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(I)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LUf/f;->e:LUf/h;

    .line 2
    .line 3
    iget-object p0, p0, LUf/h;->c:LUf/i0;

    .line 4
    .line 5
    iget v0, p0, LUf/i0;->c:I

    .line 6
    .line 7
    invoke-static {p1, v0}, LF3/m;->s(II)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, LUf/i0;->a:[Ljava/lang/Object;

    .line 11
    .line 12
    aget-object p0, p0, p1

    .line 13
    .line 14
    return-object p0
.end method
