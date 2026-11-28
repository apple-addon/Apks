.class public final LRc/y0$a;
.super Ljc/b;
.source "SourceFile"


# annotations
.annotation build Lac/r;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRc/y0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljc/b<",
        "LRc/N;",
        "LRc/y0;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 2
    sget-object v0, LRc/N;->b:LRc/N$a;

    .line 3
    sget-object v1, LRc/y0$a$a;->a:LRc/y0$a$a;

    .line 4
    invoke-direct {p0, v0, v1}, Ljc/b;-><init>(Ljc/g$c;Lyc/l;)V

    return-void
.end method

.method public synthetic constructor <init>(Lzc/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LRc/y0$a;-><init>()V

    return-void
.end method
