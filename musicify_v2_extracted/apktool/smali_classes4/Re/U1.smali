.class public final synthetic LRe/U1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;


# instance fields
.field public synthetic a:LRe/I1;


# virtual methods
.method public final onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object p0, p0, LRe/U1;->a:LRe/I1;

    .line 2
    .line 3
    iget-object p1, p0, LRe/u1;->a:LRe/R0;

    .line 4
    .line 5
    iget-object p1, p1, LRe/R0;->g:LRe/j;

    .line 6
    .line 7
    sget-object v0, LRe/I;->k1:LRe/S;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p1, v1, v0}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    const-string v0, "IABTCF_TCString"

    .line 15
    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    invoke-static {p2, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-static {p2, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_2

    .line 30
    .line 31
    const-string p1, "IABTCF_gdprApplies"

    .line 32
    .line 33
    invoke-static {p2, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-nez p1, :cond_2

    .line 38
    .line 39
    const-string p1, "IABTCF_EnableAdvertiserConsentMode"

    .line 40
    .line 41
    invoke-static {p2, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    return-void

    .line 49
    :cond_2
    :goto_0
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-string p2, "IABTCF_TCString change picked up in listener."

    .line 54
    .line 55
    iget-object p1, p1, LRe/m0;->H:LRe/o0;

    .line 56
    .line 57
    invoke-virtual {p1, p2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iget-object p0, p0, LRe/I1;->X:LRe/d2;

    .line 61
    .line 62
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    const-wide/16 p1, 0x1f4

    .line 66
    .line 67
    invoke-virtual {p0, p1, p2}, LRe/v;->b(J)V

    .line 68
    .line 69
    .line 70
    return-void
.end method
