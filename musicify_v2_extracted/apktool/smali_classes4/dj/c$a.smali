.class public final Ldj/c$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldj/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(Ldj/f;)Ldj/c;
    .locals 4

    .line 1
    const-string v0, "shortName"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ldj/c;

    .line 7
    .line 8
    new-instance v1, Ldj/d;

    .line 9
    .line 10
    invoke-virtual {p0}, Ldj/f;->e()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const-string v3, "asString(...)"

    .line 15
    .line 16
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sget-object v3, Ldj/c;->c:Ldj/c;

    .line 20
    .line 21
    iget-object v3, v3, Ldj/c;->a:Ldj/d;

    .line 22
    .line 23
    invoke-direct {v1, v2, v3, p0}, Ldj/d;-><init>(Ljava/lang/String;Ldj/d;Ldj/f;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {v0, v1}, Ldj/c;-><init>(Ldj/d;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method
