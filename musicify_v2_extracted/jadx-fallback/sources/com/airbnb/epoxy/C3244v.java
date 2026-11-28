package com.airbnb.epoxy;

/* JADX INFO: renamed from: com.airbnb.epoxy.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3244v extends androidx.recyclerview.widget.RecyclerView.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f37582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f37583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f37584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f37585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f37587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f37588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f37589i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f37590j;

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void f(android.graphics.Rect r9, android.view.View r10, androidx.recyclerview.widget.RecyclerView r11, androidx.recyclerview.widget.RecyclerView.z r12) {
            r8 = this;
            r9.setEmpty()
            r11.getClass()
            int r10 = androidx.recyclerview.widget.RecyclerView.M(r10)
            r12 = -1
            if (r10 != r12) goto Le
            return
        Le:
            androidx.recyclerview.widget.RecyclerView$n r12 = r11.getLayoutManager()
            androidx.recyclerview.widget.RecyclerView$f r11 = r11.getAdapter()
            int r11 = r11.d()
            r0 = 1
            r1 = 0
            if (r10 != 0) goto L20
            r2 = r0
            goto L21
        L20:
            r2 = r1
        L21:
            r8.f37584d = r2
            int r11 = r11 - r0
            if (r10 != r11) goto L28
            r2 = r0
            goto L29
        L28:
            r2 = r1
        L29:
            r8.f37585e = r2
            boolean r2 = r12.r()
            r8.f37583c = r2
            boolean r2 = r12.s()
            r8.f37582b = r2
            boolean r2 = r12 instanceof androidx.recyclerview.widget.GridLayoutManager
            r8.f37586f = r2
            if (r2 == 0) goto L83
            r2 = r12
            androidx.recyclerview.widget.GridLayoutManager r2 = (androidx.recyclerview.widget.GridLayoutManager) r2
            androidx.recyclerview.widget.GridLayoutManager$c r3 = r2.f33063n0
            int r4 = r3.f(r10)
            int r2 = r2.f33058i0
            int r5 = r3.e(r10, r2)
            if (r5 != 0) goto L50
            r6 = r0
            goto L51
        L50:
            r6 = r1
        L51:
            r8.f37587g = r6
            int r5 = r5 + r4
            if (r5 != r2) goto L58
            r4 = r0
            goto L59
        L58:
            r4 = r1
        L59:
            r8.f37588h = r4
            r4 = r1
            r5 = r4
        L5d:
            if (r4 > r10) goto L6b
            int r6 = r3.f(r4)
            int r5 = r5 + r6
            if (r5 <= r2) goto L68
            r4 = r1
            goto L6c
        L68:
            int r4 = r4 + 1
            goto L5d
        L6b:
            r4 = r0
        L6c:
            r8.f37589i = r4
            if (r4 != 0) goto L80
            r4 = r1
        L71:
            if (r11 < r10) goto L7e
            int r5 = r3.f(r11)
            int r4 = r4 + r5
            if (r4 <= r2) goto L7b
            goto L80
        L7b:
            int r11 = r11 + (-1)
            goto L71
        L7e:
            r10 = r0
            goto L81
        L80:
            r10 = r1
        L81:
            r8.f37590j = r10
        L83:
            boolean r10 = r8.f37586f
            if (r10 == 0) goto L9b
            boolean r11 = r8.f37583c
            if (r11 == 0) goto L8f
            boolean r11 = r8.f37589i
            if (r11 == 0) goto L97
        L8f:
            boolean r11 = r8.f37582b
            if (r11 == 0) goto L99
            boolean r11 = r8.f37587g
            if (r11 != 0) goto L99
        L97:
            r11 = r0
            goto La4
        L99:
            r11 = r1
            goto La4
        L9b:
            boolean r11 = r8.f37583c
            if (r11 == 0) goto L99
            boolean r11 = r8.f37584d
            if (r11 != 0) goto L99
            goto L97
        La4:
            if (r10 == 0) goto Lba
            boolean r2 = r8.f37583c
            if (r2 == 0) goto Lae
            boolean r2 = r8.f37590j
            if (r2 == 0) goto Lb6
        Lae:
            boolean r2 = r8.f37582b
            if (r2 == 0) goto Lb8
            boolean r2 = r8.f37588h
            if (r2 != 0) goto Lb8
        Lb6:
            r2 = r0
            goto Lc3
        Lb8:
            r2 = r1
            goto Lc3
        Lba:
            boolean r2 = r8.f37583c
            if (r2 == 0) goto Lb8
            boolean r2 = r8.f37585e
            if (r2 != 0) goto Lb8
            goto Lb6
        Lc3:
            if (r10 == 0) goto Ld9
            boolean r3 = r8.f37583c
            if (r3 == 0) goto Lcd
            boolean r3 = r8.f37587g
            if (r3 == 0) goto Ld5
        Lcd:
            boolean r3 = r8.f37582b
            if (r3 == 0) goto Ld7
            boolean r3 = r8.f37589i
            if (r3 != 0) goto Ld7
        Ld5:
            r3 = r0
            goto Le2
        Ld7:
            r3 = r1
            goto Le2
        Ld9:
            boolean r3 = r8.f37582b
            if (r3 == 0) goto Ld7
            boolean r3 = r8.f37584d
            if (r3 != 0) goto Ld7
            goto Ld5
        Le2:
            if (r10 == 0) goto Lf8
            boolean r10 = r8.f37583c
            if (r10 == 0) goto Lec
            boolean r10 = r8.f37588h
            if (r10 == 0) goto Lf4
        Lec:
            boolean r10 = r8.f37582b
            if (r10 == 0) goto Lf6
            boolean r10 = r8.f37590j
            if (r10 != 0) goto Lf6
        Lf4:
            r10 = r0
            goto L101
        Lf6:
            r10 = r1
            goto L101
        Lf8:
            boolean r10 = r8.f37582b
            if (r10 == 0) goto Lf6
            boolean r10 = r8.f37585e
            if (r10 != 0) goto Lf6
            goto Lf4
        L101:
            boolean r4 = r8.f37583c
            boolean r5 = r12 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r5 == 0) goto L110
            r5 = r12
            androidx.recyclerview.widget.LinearLayoutManager r5 = (androidx.recyclerview.widget.LinearLayoutManager) r5
            boolean r5 = r5.f33089V
            if (r5 == 0) goto L110
            r5 = r0
            goto L111
        L110:
            r5 = r1
        L111:
            int r12 = r12.U()
            if (r12 != r0) goto L118
            goto L119
        L118:
            r0 = r1
        L119:
            if (r4 == 0) goto L11f
            if (r0 == 0) goto L11f
            r5 = r5 ^ 1
        L11f:
            if (r5 == 0) goto L129
            boolean r12 = r8.f37583c
            if (r12 == 0) goto L126
            goto L12c
        L126:
            r7 = r3
            r3 = r10
            r10 = r7
        L129:
            r7 = r2
            r2 = r11
            r11 = r7
        L12c:
            int r8 = r8.f37581a
            int r8 = r8 / 2
            if (r11 == 0) goto L134
            r11 = r8
            goto L135
        L134:
            r11 = r1
        L135:
            r9.right = r11
            if (r2 == 0) goto L13b
            r11 = r8
            goto L13c
        L13b:
            r11 = r1
        L13c:
            r9.left = r11
            if (r3 == 0) goto L142
            r11 = r8
            goto L143
        L142:
            r11 = r1
        L143:
            r9.top = r11
            if (r10 == 0) goto L148
            r1 = r8
        L148:
            r9.bottom = r1
            return
    }
}
