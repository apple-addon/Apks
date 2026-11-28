.class public Lr7/U$m;
.super Lr7/U$q;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr7/U;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "m"
.end annotation


# instance fields
.field public final b:Lr7/U$n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lr7/U$n<",
            "Lr7/G;",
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
            "Lr7/G;",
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
    iput-object p1, p0, Lr7/U$m;->b:Lr7/U$n;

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
    new-instance p2, Lr7/U$j;

    .line 6
    .line 7
    iget-object v0, p0, Lr7/U$m;->b:Lr7/U$n;

    .line 8
    .line 9
    invoke-direct {p2, p1, v0}, Lr7/U$j;-><init>(ILr7/U$n;)V

    .line 10
    .line 11
    .line 12
    return-object p2
.end method
