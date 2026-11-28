.class public final LNc/m$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LNc/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(LNc/m;)LNc/m$b;
    .locals 1
    .param p0    # LNc/m;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, LNc/m$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LNc/m$b;-><init>(LNc/m;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
