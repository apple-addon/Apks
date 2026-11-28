.class public final Lm6/b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm6/c$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm6/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# virtual methods
.method public final a(Lm6/d;Li6/h;)Lm6/c;
    .locals 0

    .line 1
    new-instance p0, Lm6/b;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lm6/b;-><init>(Lm6/d;Li6/h;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    instance-of p0, p1, Lm6/b$a;

    .line 2
    .line 3
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    const-class p0, Lm6/b$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
