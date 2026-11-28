.class public final LF3/s$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LF3/f$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF3/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# virtual methods
.method public final createDataSource()LF3/f;
    .locals 1

    .line 1
    new-instance p0, LF3/s;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, v0}, LF3/b;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    return-object p0
.end method
