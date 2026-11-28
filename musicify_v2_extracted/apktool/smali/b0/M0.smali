.class public final Lb0/M0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Lz1/c$b;Ljava/lang/String;)V
    .locals 5

    .line 1
    const-string v0, "\ufffd"

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-lez v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v1, "alternateText can\'t be an empty string."

    .line 11
    .line 12
    invoke-static {v1}, LR/d;->a(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :goto_0
    new-instance v1, Lz1/c$b$a;

    .line 16
    .line 17
    new-instance v2, Lz1/N;

    .line 18
    .line 19
    invoke-direct {v2, p1}, Lz1/N;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lz1/c$b;->a:Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    const/4 v3, 0x4

    .line 29
    const/4 v4, 0x0

    .line 30
    invoke-direct {v1, v2, p1, v4, v3}, Lz1/c$b$a;-><init>(Lz1/c$a;III)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lz1/c$b;->b:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    iget-object v2, p0, Lz1/c$b;->c:Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v0}, Lz1/c$b;->c(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lz1/c$b;->e()V

    .line 50
    .line 51
    .line 52
    return-void
.end method
