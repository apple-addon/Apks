.class public LO9/l$d;
.super LN9/s;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO9/l;->i(Ljava/lang/String;)LN9/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN9/s<",
        "LN9/m<",
        "LN9/b;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LO9/l;


# direct methods
.method public constructor <init>(LO9/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO9/l$d;->a:LO9/l;

    .line 2
    .line 3
    invoke-direct {p0}, LN9/s;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic c(LN9/m;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO9/l$d;->e(LN9/m;)LN9/m;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e(LN9/m;)LN9/m;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN9/m<",
            "LN9/b;",
            ">;)",
            "LN9/m<",
            "LN9/b;",
            ">;"
        }
    .end annotation

    .line 1
    return-object p1
.end method
