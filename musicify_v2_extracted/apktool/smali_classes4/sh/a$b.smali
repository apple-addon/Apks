.class public final Lsh/a$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lsh/a$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lsh/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# virtual methods
.method public final a()Ljava/lang/ClassLoader;
    .locals 0

    .line 1
    const-class p0, Lsh/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
