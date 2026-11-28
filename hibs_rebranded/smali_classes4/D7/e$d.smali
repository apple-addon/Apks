.class public LD7/e$d;
.super LD7/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LD7/j<",
        "Ljava/lang/String;",
        "LD7/e$c;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:LD7/e;


# direct methods
.method public constructor <init>(LD7/e;)V
    .locals 2

    .line 1
    iput-object p1, p0, LD7/e$d;->i:LD7/e;

    .line 2
    .line 3
    iget-wide v0, p1, LD7/e;->f:J

    .line 4
    .line 5
    invoke-direct {p0, v0, v1}, LD7/j;-><init>(J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic c(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Ljava/lang/String;

    .line 2
    .line 3
    check-cast p3, LD7/e$c;

    .line 4
    .line 5
    check-cast p4, LD7/e$c;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3, p4}, LD7/e$d;->s(ZLjava/lang/String;LD7/e$c;LD7/e$c;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public bridge synthetic p(Ljava/lang/Object;Ljava/lang/Object;)J
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    check-cast p2, LD7/e$c;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LD7/e$d;->t(Ljava/lang/String;LD7/e$c;)J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
    return-wide p1
.end method

.method public s(ZLjava/lang/String;LD7/e$c;LD7/e$c;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, LD7/j;->c(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    if-eqz p4, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iget-object p1, p0, LD7/e$d;->i:LD7/e;

    .line 8
    .line 9
    iget-boolean p1, p1, LD7/e;->h:Z

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    return-void

    .line 14
    :cond_1
    new-instance p1, Ljava/io/File;

    .line 15
    .line 16
    iget-object p3, p0, LD7/e$d;->i:LD7/e;

    .line 17
    .line 18
    iget-object p3, p3, LD7/e;->e:Ljava/io/File;

    .line 19
    .line 20
    invoke-direct {p1, p3, p2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public t(Ljava/lang/String;LD7/e$c;)J
    .locals 2

    .line 1
    iget-object p1, p0, LD7/e$d;->i:LD7/e;

    .line 2
    .line 3
    iget-wide v0, p1, LD7/e;->c:J

    .line 4
    .line 5
    iget-wide p1, p2, LD7/e$c;->a:J

    .line 6
    .line 7
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 8
    .line 9
    .line 10
    move-result-wide p1

    .line 11
    return-wide p1
.end method
