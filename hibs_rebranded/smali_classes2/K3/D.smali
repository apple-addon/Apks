.class public LK3/D;
.super LG3/d$b;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LG3/y;LG3/j;LO3/h;Ljava/lang/Object;)V
    .locals 6

    .line 1
    const/4 v3, 0x0

    .line 2
    sget-object v5, LG3/x;->i:LG3/x;

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v4, p3

    invoke-direct/range {v0 .. v5}, LG3/d$b;-><init>(LG3/y;LG3/j;LG3/y;LO3/h;LG3/x;)V

    .line 3
    iput-object p4, p0, LK3/D;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LG3/y;LG3/j;La4/b;LO3/h;Ljava/lang/Object;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 4
    invoke-direct {p0, p1, p2, p4, p5}, LK3/D;-><init>(LG3/y;LG3/j;LO3/h;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public l(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/D;->f:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p1, v0, p0, p2}, LG3/g;->N(Ljava/lang/Object;LG3/d;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public m(LG3/g;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/d$b;->e:LO3/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LK3/D;->l(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p2, p1}, LO3/h;->t(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
