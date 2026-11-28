.class public final LTc/D$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LTc/D;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(LTc/D;Ljava/lang/Object;)Z
    .locals 0
    .param p0    # LTc/D;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation runtime Lac/k;
        level = .enum Lac/m;->b:Lac/m;
        message = "Deprecated in the favour of \'trySend\' method"
        replaceWith = .subannotation Lac/c0;
            expression = "trySend(element).isSuccess"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "LTc/D<",
            "-TE;>;TE;)Z"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, LTc/G$a;->c(LTc/G;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
