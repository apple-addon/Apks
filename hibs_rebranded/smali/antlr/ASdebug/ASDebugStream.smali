.class public final Lantlr/ASdebug/ASDebugStream;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getEntireText(Lantlr/TokenStream;)Ljava/lang/String;
    .locals 1

    .line 1
    instance-of v0, p0, Lantlr/ASdebug/IASDebugStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lantlr/ASdebug/IASDebugStream;

    .line 6
    .line 7
    invoke-interface {p0}, Lantlr/ASdebug/IASDebugStream;->getEntireText()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public static getOffsetInfo(Lantlr/TokenStream;Lantlr/Token;)Lantlr/ASdebug/TokenOffsetInfo;
    .locals 1

    .line 1
    instance-of v0, p0, Lantlr/ASdebug/IASDebugStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lantlr/ASdebug/IASDebugStream;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Lantlr/ASdebug/IASDebugStream;->getOffsetInfo(Lantlr/Token;)Lantlr/ASdebug/TokenOffsetInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method
