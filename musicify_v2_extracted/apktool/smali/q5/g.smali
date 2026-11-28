.class public final Lq5/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lp5/c$c;


# virtual methods
.method public final a(Lp5/c$b;)Lp5/c;
    .locals 6

    .line 1
    new-instance v0, Lq5/e;

    .line 2
    .line 3
    iget-object v2, p1, Lp5/c$b;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v3, p1, Lp5/c$b;->c:Lp5/c$a;

    .line 6
    .line 7
    iget-object v1, p1, Lp5/c$b;->a:Landroid/content/Context;

    .line 8
    .line 9
    iget-boolean v4, p1, Lp5/c$b;->d:Z

    .line 10
    .line 11
    iget-boolean v5, p1, Lp5/c$b;->e:Z

    .line 12
    .line 13
    invoke-direct/range {v0 .. v5}, Lq5/e;-><init>(Landroid/content/Context;Ljava/lang/String;Lp5/c$a;ZZ)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
