.class public final Lcom/apple/android/music/glidecomponents/b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LOc/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/glidecomponents/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LOc/s<",
        "LV8/e;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# virtual methods
.method public final c(LOc/v;)LOc/r;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LOc/v;",
            ")",
            "LOc/r<",
            "LV8/e;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Lcom/apple/android/music/glidecomponents/b;

    .line 2
    .line 3
    const-class v0, LOc/j;

    .line 4
    .line 5
    const-class v1, Ljava/io/InputStream;

    .line 6
    .line 7
    invoke-virtual {p1, v0, v1}, LOc/v;->b(Ljava/lang/Class;Ljava/lang/Class;)LOc/r;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0, p1}, LPc/a;-><init>(LOc/r;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method
