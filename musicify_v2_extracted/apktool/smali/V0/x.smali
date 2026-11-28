.class public interface abstract LV0/x;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public abstract a(FF)V
.end method

.method public abstract b(FF)V
.end method

.method public abstract c(FFFFLV0/W;)V
.end method

.method public abstract d(FFFFFFZLV0/W;)V
.end method

.method public abstract e(LV0/O;JJJJLV0/W;)V
.end method

.method public abstract f(FFFFI)V
.end method

.method public abstract g()V
.end method

.method public abstract h(LV0/O;JLV0/W;)V
.end method

.method public abstract i()V
.end method

.method public abstract j(LV0/X;I)V
.end method

.method public abstract k(FFFFFFLV0/W;)V
.end method

.method public abstract l(JJLV0/W;)V
.end method

.method public abstract m(F)V
.end method

.method public abstract n(LU0/d;LV0/W;)V
.end method

.method public abstract o(LV0/X;LV0/W;)V
.end method

.method public abstract p()V
.end method

.method public abstract q([F)V
.end method

.method public r(LU0/d;)V
    .locals 6

    .line 1
    iget v1, p1, LU0/d;->a:F

    .line 2
    .line 3
    iget v3, p1, LU0/d;->c:F

    .line 4
    .line 5
    iget v4, p1, LU0/d;->d:F

    .line 6
    .line 7
    iget v2, p1, LU0/d;->b:F

    .line 8
    .line 9
    const/4 v5, 0x1

    .line 10
    move-object v0, p0

    .line 11
    invoke-interface/range {v0 .. v5}, LV0/x;->f(FFFFI)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public s(LU0/d;LV0/W;)V
    .locals 6

    .line 1
    iget v3, p1, LU0/d;->c:F

    .line 2
    .line 3
    iget v4, p1, LU0/d;->d:F

    .line 4
    .line 5
    iget v1, p1, LU0/d;->a:F

    .line 6
    .line 7
    iget v2, p1, LU0/d;->b:F

    .line 8
    .line 9
    move-object v0, p0

    .line 10
    move-object v5, p2

    .line 11
    invoke-interface/range {v0 .. v5}, LV0/x;->c(FFFFLV0/W;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public abstract save()V
.end method

.method public abstract t(FJLV0/W;)V
.end method

.method public abstract u(FFFFLV0/W;)V
.end method
