.class public final LOc/b$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LOc/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LOc/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LOc/s<",
        "[B",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# virtual methods
.method public final c(LOc/v;)LOc/r;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LOc/v;",
            ")",
            "LOc/r<",
            "[B",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, LOc/b;

    .line 2
    .line 3
    new-instance p1, LOc/b$d$a;

    .line 4
    .line 5
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, p1}, LOc/b;-><init>(LOc/b$b;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method
