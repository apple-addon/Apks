package p204jc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends androidx.fragment.app.G.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f61091a;

    public a() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f61091a = r0
            return
    }

    @Override // androidx.fragment.app.G.m
    public final void a(androidx.fragment.app.ComponentCallbacksC2867o r1) {
            r0 = this;
            return
    }

    @Override // androidx.fragment.app.G.m
    public final void b(androidx.fragment.app.ComponentCallbacksC2867o r1) {
            r0 = this;
            return
    }

    @Override // androidx.fragment.app.G.m
    public final void c(androidx.fragment.app.ComponentCallbacksC2867o r1) {
            r0 = this;
            return
    }

    @Override // androidx.fragment.app.G.m
    public final void d(androidx.fragment.app.ComponentCallbacksC2867o r2, android.os.Bundle r3) {
            r1 = this;
            boolean r0 = r2 instanceof p160h8.b
            if (r0 == 0) goto L9
            h8.b r2 = (p160h8.b) r2
            r1.k(r2, r3)
        L9:
            return
    }

    @Override // androidx.fragment.app.G.m
    public final void e(androidx.fragment.app.ComponentCallbacksC2867o r2) {
            r1 = this;
            boolean r0 = r2 instanceof p160h8.b
            if (r0 == 0) goto L9
            h8.b r2 = (p160h8.b) r2
            r1.i(r2)
        L9:
            return
    }

    @Override // androidx.fragment.app.G.m
    public final void f(androidx.fragment.app.ComponentCallbacksC2867o r2) {
            r1 = this;
            boolean r0 = r2 instanceof p160h8.b
            if (r0 == 0) goto La
            h8.b r2 = (p160h8.b) r2
            r0 = 0
            r1.k(r2, r0)
        La:
            return
    }

    @Override // androidx.fragment.app.G.m
    public final void g(androidx.fragment.app.G r1, androidx.fragment.app.ComponentCallbacksC2867o r2, android.view.View r3, android.os.Bundle r4) {
            r0 = this;
            boolean r1 = r2 instanceof p160h8.b
            if (r1 == 0) goto L9
            h8.b r2 = (p160h8.b) r2
            r0.i(r2)
        L9:
            return
    }

    @Override // androidx.fragment.app.G.m
    public final void h(androidx.fragment.app.ComponentCallbacksC2867o r2) {
            r1 = this;
            boolean r0 = r2 instanceof p160h8.b
            if (r0 == 0) goto La
            h8.b r2 = (p160h8.b) r2
            r0 = 0
            r1.k(r2, r0)
        La:
            return
    }

    public final void i(p160h8.b r9) {
            r8 = this;
            com.apple.android.music.common.I0$b r0 = r9.getCallback()
            if (r0 == 0) goto L8c
            androidx.recyclerview.widget.RecyclerView r0 = r9.getRecyclerView()
            if (r0 != 0) goto Le
            goto L8c
        Le:
            java.util.List r0 = r9.getTitleScrollListenerViewBundles()
            java.util.Iterator r0 = r0.iterator()
        L16:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L8c
            java.lang.Object r1 = r0.next()
            h8.a r1 = (p160h8.a) r1
            int r2 = r1.f59083b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r9.toString()
            r3.append(r4)
            java.lang.String r4 = ","
            r3.append(r4)
            java.lang.String r4 = r1.toString()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.apple.android.music.common.I0 r4 = r8.j(r3)
            if (r4 == 0) goto L50
            com.apple.android.music.common.I0 r1 = r8.j(r3)
            if (r1 == 0) goto L16
            r1.f()
            goto L16
        L50:
            androidx.recyclerview.widget.RecyclerView r4 = r9.getRecyclerView()
            android.app.Activity r5 = r9.getActivity()
            int r6 = r1.f59084c
            android.view.View r5 = r5.findViewById(r6)
            com.apple.android.music.common.I0$b r6 = r9.getCallback()
            com.apple.android.music.common.I0 r7 = new com.apple.android.music.common.I0
            int r1 = r1.f59082a
            r7.<init>(r5, r2, r1, r6)
            r4.h(r7)
            r4.j(r7)
            android.view.View r1 = r4.findViewById(r2)
            if (r1 == 0) goto L78
            r7.d(r1)
        L78:
            java.util.HashMap r1 = r8.f61091a
            boolean r2 = r1.containsKey(r3)
            if (r2 != 0) goto L84
            r1.put(r3, r7)
            goto L16
        L84:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            java.lang.String r9 = "We are mishandling the title scroll view creation process!"
            r8.<init>(r9)
            throw r8
        L8c:
            return
    }

    public final com.apple.android.music.common.I0 j(java.lang.String r2) {
            r1 = this;
            java.util.HashMap r1 = r1.f61091a
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto Lf
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.common.I0 r1 = (com.apple.android.music.common.I0) r1
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public final void k(p160h8.b r9, android.os.Bundle r10) {
            r8 = this;
            com.apple.android.music.common.I0$b r0 = r9.getCallback()
            if (r0 == 0) goto L129
            java.util.List r0 = r9.getTitleScrollListenerViewBundles()
            java.util.Iterator r0 = r0.iterator()
        Le:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L129
            java.lang.Object r1 = r0.next()
            h8.a r1 = (p160h8.a) r1
            int r2 = r1.f59083b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r9.toString()
            r3.append(r4)
            java.lang.String r4 = ","
            r3.append(r4)
            java.lang.String r4 = r1.toString()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.apple.android.music.common.I0 r4 = r8.j(r3)
            if (r4 == 0) goto Le
            com.apple.android.music.common.I0 r4 = r8.j(r3)
            r5 = 1
            if (r10 == 0) goto L104
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r2)
            java.lang.String r2 = ":"
            r6.append(r2)
            int r1 = r1.f59082a
            r6.append(r1)
            java.lang.String r1 = r6.toString()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "BUNDLE_appBarScrollListener"
            r2.<init>(r6)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r4.getClass()
            java.lang.String r2 = "_PERCENTAGE"
            java.lang.String r2 = A.c.d(r1, r2)
            float r6 = r4.f40484j
            r10.putFloat(r2, r6)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r6 = "_BOTTOM"
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            android.graphics.Rect r6 = com.apple.android.music.common.I0.l
            int r6 = r6.bottom
            r10.putInt(r2, r6)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r6 = "_TOP"
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            android.graphics.Rect r6 = com.apple.android.music.common.I0.l
            int r6 = r6.top
            r10.putInt(r2, r6)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r6 = "_WINDOW_BOTTOM"
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            android.graphics.Rect r6 = r4.f40480f
            int r7 = r6.bottom
            r10.putInt(r2, r7)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r7 = "_WINDOW__TOP"
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            int r6 = r6.top
            r10.putInt(r2, r6)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r6 = "targetViewCoordinates_0"
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            r6 = 0
            int[] r7 = r4.f40479e
            r6 = r7[r6]
            r10.putInt(r2, r6)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r1 = "targetViewCoordinates_1"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r2 = r7[r5]
            r10.putInt(r1, r2)
        L104:
            r1 = r9
            androidx.fragment.app.o r1 = (androidx.fragment.app.ComponentCallbacksC2867o) r1
            boolean r1 = r1.isRemoving()
            if (r1 == 0) goto L11c
            r4.f40483i = r5
            android.view.View r1 = r4.f40475a
            if (r1 == 0) goto L11c
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            com.apple.android.music.common.I0$a r2 = r4.f40485k
            r1.removeOnGlobalLayoutListener(r2)
        L11c:
            java.util.HashMap r1 = r8.f61091a
            boolean r2 = r1.containsKey(r3)
            if (r2 == 0) goto Le
            r1.remove(r3)
            goto Le
        L129:
            return
    }
}
