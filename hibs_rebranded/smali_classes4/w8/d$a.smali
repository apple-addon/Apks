.class public Lw8/d$a;
.super Lw8/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lw8/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lw8/d<",
        "Lx8/b$a;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(JLjava/lang/Long;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lw8/d;-><init>(JLjava/lang/Long;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw8/d$a;->i()Lw8/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Lx8/a;
    .locals 1

    .line 1
    sget-object v0, Lx8/a;->b:Lx8/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()Lw8/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lw8/e<",
            "Lx8/b$a;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lw8/e$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lw8/e$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
