.class public final Lsi/c$a;
.super Lsi/c;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lsi/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsi/c$a$a;
    }
.end annotation


# direct methods
.method private final writeReplace()Ljava/lang/Object;
    .locals 0

    .line 1
    sget-object p0, Lsi/c$a$a;->a:Lsi/c$a$a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final a(I)I
    .locals 0

    .line 1
    sget-object p0, Lsi/c;->b:Lsi/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lsi/a;->a(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final b()I
    .locals 0

    .line 1
    sget-object p0, Lsi/c;->b:Lsi/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lsi/a;->b()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final c(II)I
    .locals 0

    .line 1
    sget-object p0, Lsi/c;->b:Lsi/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lsi/c;->c(II)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
