.class public final LTc/e$b;
.super LTc/y;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LTc/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LTc/y<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final synthetic o:LTc/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTc/e<",
            "TE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LTc/e;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LTc/e$b;->o:LTc/e;

    .line 2
    .line 3
    sget-object v2, LTc/i;->b:LTc/i;

    .line 4
    .line 5
    const/4 v4, 0x4

    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    move-object v0, p0

    .line 10
    invoke-direct/range {v0 .. v5}, LTc/y;-><init>(ILTc/i;Lyc/l;ILzc/w;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public N1(Ljava/lang/Throwable;)Z
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LTc/e$b;->o:LTc/e;

    .line 2
    .line 3
    invoke-static {v0, p0}, LTc/e;->K1(LTc/e;LTc/F;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, LTc/j;->R(Ljava/lang/Throwable;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public bridge synthetic R(Ljava/lang/Throwable;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LTc/e$b;->N1(Ljava/lang/Throwable;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method
