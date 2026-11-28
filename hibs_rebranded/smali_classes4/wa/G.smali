.class public final Lwa/G;
.super Lja/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwa/G$a;
    }
.end annotation


# instance fields
.field public final a:Lja/i;

.field public final b:Lra/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/g<",
            "-",
            "Loa/c;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lra/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lra/a;

.field public final e:Lra/a;

.field public final f:Lra/a;

.field public final g:Lra/a;


# direct methods
.method public constructor <init>(Lja/i;Lra/g;Lra/g;Lra/a;Lra/a;Lra/a;Lra/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/i;",
            "Lra/g<",
            "-",
            "Loa/c;",
            ">;",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;",
            "Lra/a;",
            "Lra/a;",
            "Lra/a;",
            "Lra/a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/G;->a:Lja/i;

    .line 5
    .line 6
    iput-object p2, p0, Lwa/G;->b:Lra/g;

    .line 7
    .line 8
    iput-object p3, p0, Lwa/G;->c:Lra/g;

    .line 9
    .line 10
    iput-object p4, p0, Lwa/G;->d:Lra/a;

    .line 11
    .line 12
    iput-object p5, p0, Lwa/G;->e:Lra/a;

    .line 13
    .line 14
    iput-object p6, p0, Lwa/G;->f:Lra/a;

    .line 15
    .line 16
    iput-object p7, p0, Lwa/G;->g:Lra/a;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lwa/G;->a:Lja/i;

    .line 2
    .line 3
    new-instance v1, Lwa/G$a;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lwa/G$a;-><init>(Lwa/G;Lja/f;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lja/i;->a(Lja/f;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
