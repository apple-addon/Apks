.class public final Lwa/l;
.super Lja/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwa/l$a;
    }
.end annotation


# instance fields
.field public final a:Lja/i;

.field public final b:Lra/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/i;Lra/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/i;",
            "Lra/g<",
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
    iput-object p1, p0, Lwa/l;->a:Lja/i;

    .line 5
    .line 6
    iput-object p2, p0, Lwa/l;->b:Lra/g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lwa/l;->a:Lja/i;

    .line 2
    .line 3
    new-instance v1, Lwa/l$a;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lwa/l$a;-><init>(Lwa/l;Lja/f;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lja/i;->a(Lja/f;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
