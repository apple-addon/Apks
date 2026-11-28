.class public final Ls1/c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lf/X;
    value = 0x1a
.end annotation

.annotation build Lxc/h;
    name = "DurationApi26Impl"
.end annotation


# direct methods
.method public static final a(Ljava/time/Duration;)J
    .locals 2
    .param p0    # Ljava/time/Duration;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lf/u;
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/time/Duration;->toMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method
