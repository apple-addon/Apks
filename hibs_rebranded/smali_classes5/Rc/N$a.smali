.class public final LRc/N$a;
.super Ljc/b;
.source "SourceFile"


# annotations
.annotation build Lac/r;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRc/N;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljc/b<",
        "Ljc/e;",
        "LRc/N;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 2
    sget-object v0, Ljc/e;->wa:Ljc/e$b;

    .line 3
    sget-object v1, LRc/N$a$a;->a:LRc/N$a$a;

    .line 4
    invoke-direct {p0, v0, v1}, Ljc/b;-><init>(Ljc/g$c;Lyc/l;)V

    return-void
.end method

.method public synthetic constructor <init>(Lzc/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LRc/N$a;-><init>()V

    return-void
.end method
