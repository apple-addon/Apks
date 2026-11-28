.class public final LU1/n$a;
.super Lde/f;
.source "MusicApp"

# interfaces
.implements Lm1/v0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU1/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final b:LU1/g;

.field public final c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LU1/f;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LU1/g;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LU1/g;",
            "Loi/l<",
            "-",
            "LU1/f;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lp1/G0;->a:Lp1/G0$a;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lde/f;-><init>(Lp1/G0$a;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LU1/n$a;->b:LU1/g;

    .line 7
    .line 8
    iput-object p2, p0, LU1/n$a;->c:Loi/l;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, LU1/n$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p1, LU1/n$a;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p1, v1

    .line 10
    :goto_0
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget-object v1, p1, LU1/n$a;->c:Loi/l;

    .line 13
    .line 14
    :cond_1
    iget-object p0, p0, LU1/n$a;->c:Loi/l;

    .line 15
    .line 16
    if-ne p0, v1, :cond_2

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_2
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, LU1/n$a;->c:Loi/l;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final q(LO1/c;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p1, LU1/m;

    .line 2
    .line 3
    iget-object p2, p0, LU1/n$a;->b:LU1/g;

    .line 4
    .line 5
    iget-object p0, p0, LU1/n$a;->c:Loi/l;

    .line 6
    .line 7
    invoke-direct {p1, p2, p0}, LU1/m;-><init>(LU1/g;Loi/l;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method
