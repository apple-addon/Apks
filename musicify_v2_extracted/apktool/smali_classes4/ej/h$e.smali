.class public final Lej/h$e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lej/g$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lej/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lej/g$b<",
        "Lej/h$e;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:Lej/x;

.field public final c:Z


# direct methods
.method public constructor <init>(ILej/x;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lej/h$e;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lej/h$e;->b:Lej/x;

    .line 7
    .line 8
    iput-boolean p3, p0, Lej/h$e;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lej/h$e;

    .line 2
    .line 3
    iget p0, p0, Lej/h$e;->a:I

    .line 4
    .line 5
    iget p1, p1, Lej/h$e;->a:I

    .line 6
    .line 7
    sub-int/2addr p0, p1

    .line 8
    return p0
.end method

.method public final getNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lej/h$e;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public final h()Lej/y;
    .locals 0

    .line 1
    iget-object p0, p0, Lej/h$e;->b:Lej/x;

    .line 2
    .line 3
    invoke-virtual {p0}, Lej/x;->a()Lej/y;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final i()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lej/h$e;->c:Z

    .line 2
    .line 3
    return p0
.end method

.method public final j()Lej/x;
    .locals 0

    .line 1
    iget-object p0, p0, Lej/h$e;->b:Lej/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public final k()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final m(Lej/p$a;Lej/p;)Lej/h$b;
    .locals 0

    .line 1
    check-cast p1, Lej/h$b;

    .line 2
    .line 3
    check-cast p2, Lej/h;

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Lej/h$b;->e(Lej/h;)Lej/h$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
