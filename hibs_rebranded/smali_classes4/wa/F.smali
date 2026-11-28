.class public final Lwa/F;
.super Lja/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwa/F$a;
    }
.end annotation


# instance fields
.field public final a:Lja/i;

.field public final b:Lra/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/i;Lra/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/i;",
            "Lra/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/F;->a:Lja/i;

    .line 5
    .line 6
    iput-object p2, p0, Lwa/F;->b:Lra/r;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lwa/F;->a:Lja/i;

    .line 2
    .line 3
    new-instance v1, Lwa/F$a;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lwa/F$a;-><init>(Lwa/F;Lja/f;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lja/i;->a(Lja/f;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
