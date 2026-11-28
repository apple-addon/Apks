.class public final LAa/u0;
.super Lja/s;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/u0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/s<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/G<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/s;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/u0;->a:Lja/G;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public p1(Lja/v;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/u0;->a:Lja/G;

    .line 2
    .line 3
    new-instance v1, LAa/u0$a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, LAa/u0$a;-><init>(Lja/v;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
