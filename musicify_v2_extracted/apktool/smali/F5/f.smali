.class public final LF5/f;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LF5/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LF5/f;

    .line 2
    .line 3
    invoke-direct {v0}, LF5/f;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LF5/f;->a:LF5/f;

    .line 7
    .line 8
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 9
    .line 10
    const-class v1, LF5/f;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a()I
    .locals 1

    .line 1
    :try_start_0
    invoke-static {}, Landroidx/window/extensions/WindowExtensionsProvider;->getWindowExtensions()Landroidx/window/extensions/WindowExtensions;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/window/extensions/WindowExtensions;->getVendorApiLevel()I

    .line 6
    .line 7
    .line 8
    move-result v0
    :try_end_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return v0

    .line 10
    :catch_0
    sget v0, LF5/c;->a:I

    .line 11
    .line 12
    sget-object v0, LF5/i;->STRICT:LF5/i;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catch_1
    sget v0, LF5/c;->a:I

    .line 16
    .line 17
    sget-object v0, LF5/i;->STRICT:LF5/i;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_2
    sget v0, LF5/c;->a:I

    .line 21
    .line 22
    sget-object v0, LF5/i;->STRICT:LF5/i;

    .line 23
    .line 24
    :goto_0
    const/4 v0, 0x0

    .line 25
    return v0
.end method
