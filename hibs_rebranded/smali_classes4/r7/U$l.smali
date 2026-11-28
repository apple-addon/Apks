.class public Lr7/U$l;
.super Lr7/U$q;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr7/U;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "l"
.end annotation


# instance fields
.field public final b:Lr7/U$n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lr7/U$n<",
            "[B>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lr7/U$n;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr7/U$n<",
            "[B>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, v0}, Lr7/U$q;-><init>(I)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lr7/U$l;->b:Lr7/U$n;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public a(Lr7/I;Lr7/G;)Lr7/U$q;
    .locals 1

    .line 1
    invoke-virtual {p2}, Lr7/G;->s()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lr7/U$l;->b:Lr7/U$n;

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    new-array p2, p2, [B

    .line 11
    .line 12
    invoke-interface {p1, p2}, Lr7/U$n;->a(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return-object p1

    .line 17
    :cond_0
    new-instance p2, Lr7/U$i;

    .line 18
    .line 19
    iget-object v0, p0, Lr7/U$l;->b:Lr7/U$n;

    .line 20
    .line 21
    invoke-direct {p2, p1, v0}, Lr7/U$i;-><init>(ILr7/U$n;)V

    .line 22
    .line 23
    .line 24
    return-object p2
.end method
