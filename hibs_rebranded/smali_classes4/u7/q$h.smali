.class public Lu7/q$h;
.super Lu7/L;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lu7/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "h"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "F:",
        "Ljava/lang/Object;",
        ">",
        "Lu7/L<",
        "Lu7/q$f<",
        "Lu7/B<",
        "TT;>;>;",
        "Lu7/q$f<",
        "Lu7/B<",
        "TF;>;>;>;"
    }
.end annotation


# instance fields
.field public m:Lu7/d0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lu7/d0<",
            "TT;TF;>;"
        }
    .end annotation
.end field

.field public n:Ljava/lang/String;

.field public o:I


# direct methods
.method public constructor <init>(Lu7/d0;Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu7/d0<",
            "TT;TF;>;",
            "Ljava/lang/String;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lu7/L;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lu7/q$h;->m:Lu7/d0;

    .line 5
    .line 6
    iput-object p2, p0, Lu7/q$h;->n:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lu7/q$h;->o:I

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a0(Lu7/q$h;Ljava/lang/String;Ljava/lang/Object;)Lu7/B;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lu7/q$h;->c0(Ljava/lang/String;Ljava/lang/Object;)Lu7/B;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b0(Lu7/K;Ljava/lang/Exception;Lu7/B;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lu7/q$h;->d0(Lu7/K;Ljava/lang/Exception;Lu7/B;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d0(Lu7/K;Ljava/lang/Exception;Lu7/B;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lu7/Y;->O(Ljava/lang/Exception;)Z

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p0, p2}, Lu7/Y;->M(Lu7/B;)Lu7/B;

    .line 8
    .line 9
    .line 10
    :goto_0
    return-void
.end method


# virtual methods
.method public bridge synthetic Z(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Lu7/q$f;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lu7/q$h;->e0(Lu7/q$f;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic c0(Ljava/lang/String;Ljava/lang/Object;)Lu7/B;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lu7/q$h;->m:Lu7/d0;

    .line 2
    .line 3
    invoke-interface {v0, p2, p1}, Lu7/d0;->a(Ljava/lang/Object;Ljava/lang/String;)Lu7/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public e0(Lu7/q$f;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu7/q$f<",
            "Lu7/B<",
            "TF;>;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lu7/q$f;->b:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Lu7/K;

    .line 4
    .line 5
    invoke-direct {v1}, Lu7/K;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v2, Lu7/q$f;

    .line 9
    .line 10
    iget-object v3, p0, Lu7/q$h;->n:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v0, v3}, Lu7/q;->B(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-direct {v2, v1, v3}, Lu7/q$f;-><init>(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v2}, Lu7/Y;->R(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    iget-object p1, p1, Lu7/q$f;->a:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p1, Lu7/B;

    .line 25
    .line 26
    new-instance v2, Lu7/r;

    .line 27
    .line 28
    invoke-direct {v2, p0, v0}, Lu7/r;-><init>(Lu7/q$h;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p1, v2}, Lu7/B;->G1(Lu7/a0;)Lu7/B;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance v0, Lu7/s;

    .line 36
    .line 37
    invoke-direct {v0, v1}, Lu7/s;-><init>(Lu7/K;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p1, v0}, Lu7/B;->N0(Lu7/C;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method
