.class public LO/V$a;
.super LZ/i$d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO/V;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation build Lf/c0;
    value = {
        .enum Lf/c0$a;->a:Lf/c0$a;
    }
.end annotation


# instance fields
.field public j:LL/i$f;
    .annotation build Lf/Q;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LL/i$f;)V
    .locals 0
    .param p1    # LL/i$f;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, LZ/i$d;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO/V$a;->j:LL/i$f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LO/V$a;->j:LL/i$f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LL/i$f;->onFontRetrievalFailed(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public b(Landroid/graphics/Typeface;)V
    .locals 1
    .param p1    # Landroid/graphics/Typeface;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LO/V$a;->j:LL/i$f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LL/i$f;->onFontRetrieved(Landroid/graphics/Typeface;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
