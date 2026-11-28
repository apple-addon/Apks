.class public final Lo1/C0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lo1/r0;


# instance fields
.field public a:Lm1/b0;

.field public final b:Lo1/L;


# direct methods
.method public constructor <init>(Lm1/b0;Lo1/L;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo1/C0;->a:Lm1/b0;

    .line 5
    .line 6
    iput-object p2, p0, Lo1/C0;->b:Lo1/L;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final Z0()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/C0;->b:Lo1/L;

    .line 2
    .line 3
    invoke-virtual {p0}, Lo1/L;->e1()Lm1/A;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Lm1/A;->b()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
