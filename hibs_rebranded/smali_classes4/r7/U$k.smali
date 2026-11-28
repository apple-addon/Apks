.class public Lr7/U$k;
.super Lr7/U$q;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr7/U;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "k"
.end annotation


# instance fields
.field public b:Lr7/U$n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lr7/U$n<",
            "Ljava/lang/Integer;",
            ">;"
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
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, v0}, Lr7/U$q;-><init>(I)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lr7/U$k;->b:Lr7/U$n;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public a(Lr7/I;Lr7/G;)Lr7/U$q;
    .locals 0

    .line 1
    iget-object p1, p0, Lr7/U$k;->b:Lr7/U$n;

    .line 2
    .line 3
    invoke-virtual {p2}, Lr7/G;->s()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-interface {p1, p2}, Lr7/U$n;->a(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return-object p1
.end method
