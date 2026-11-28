.class public abstract Lej/a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lej/p$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lej/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lej/a$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<BuilderType:",
        "Lej/a$a;",
        ">",
        "Ljava/lang/Object;",
        "Lej/p$a;"
    }
.end annotation


# virtual methods
.method public abstract b(Lej/d;Lej/f;)Lej/a$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lej/d;",
            "Lej/f;",
            ")TBuilderType;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public bridge synthetic d0(Lej/d;Lej/f;)Lej/p$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lej/a$a;->b(Lej/d;Lej/f;)Lej/a$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
