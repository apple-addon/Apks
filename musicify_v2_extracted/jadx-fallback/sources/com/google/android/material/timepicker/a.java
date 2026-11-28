package com.google.android.material.timepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a extends androidx.constraintlayout.widget.ConstraintLayout {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final A3.b f55340U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f55341V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final Bf.g f55342W;

    public a(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public a(android.content.Context r4, android.util.AttributeSet r5, int r6) {
            r3 = this;
            r3.<init>(r4, r5, r6)
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r4)
            r1 = 2131559472(0x7f0d0430, float:1.874429E38)
            r0.inflate(r1, r3)
            Bf.g r0 = new Bf.g
            r0.<init>()
            r3.f55342W = r0
            Bf.h r1 = new Bf.h
            r2 = 1056964608(0x3f000000, float:0.5)
            r1.<init>(r2)
            Bf.g$b r2 = r0.f1316a
            Bf.j r2 = r2.f1329a
            Bf.j$a r2 = r2.g()
            r2.f1363e = r1
            r2.f1364f = r1
            r2.f1365g = r1
            r2.f1366h = r1
            Bf.j r1 = r2.a()
            r0.setShapeAppearanceModel(r1)
            Bf.g r0 = r3.f55342W
            r1 = -1
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            r0.m(r1)
            Bf.g r0 = r3.f55342W
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            r3.setBackground(r0)
            int[] r0 = We.a.f25017M
            r1 = 0
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r0, r6, r1)
            int r5 = r4.getDimensionPixelSize(r1, r1)
            r3.f55341V = r5
            A3.b r5 = new A3.b
            r6 = 6
            r5.<init>(r3, r6)
            r3.f55340U = r5
            r4.recycle()
            return
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r1, int r2, android.view.ViewGroup.LayoutParams r3) {
            r0 = this;
            super.addView(r1, r2, r3)
            int r2 = r1.getId()
            r3 = -1
            if (r2 != r3) goto L13
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            int r2 = android.view.View.generateViewId()
            r1.setId(r2)
        L13:
            android.os.Handler r1 = r0.getHandler()
            if (r1 == 0) goto L21
            A3.b r0 = r0.f55340U
            r1.removeCallbacks(r0)
            r1.post(r0)
        L21:
            return
    }

    @Override // android.view.View
    public final void onFinishInflate() {
            r0 = this;
            super.onFinishInflate()
            r0.q()
            return
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(android.view.View r1) {
            r0 = this;
            super.onViewRemoved(r1)
            android.os.Handler r1 = r0.getHandler()
            if (r1 == 0) goto L11
            A3.b r0 = r0.f55340U
            r1.removeCallbacks(r0)
            r1.post(r0)
        L11:
            return
    }

    public void q() {
            r9 = this;
            androidx.constraintlayout.widget.c r0 = new androidx.constraintlayout.widget.c
            r0.<init>()
            r0.e(r9)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r2 = 0
        Le:
            int r3 = r9.getChildCount()
            r4 = 2131362398(0x7f0a025e, float:1.8344575E38)
            if (r2 >= r3) goto L58
            android.view.View r3 = r9.getChildAt(r2)
            int r5 = r3.getId()
            if (r5 == r4) goto L55
            java.lang.String r4 = "skip"
            java.lang.Object r5 = r3.getTag()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L2e
            goto L55
        L2e:
            r4 = 2131363670(0x7f0a0756, float:1.8347155E38)
            java.lang.Object r4 = r3.getTag(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 != 0) goto L3e
            r4 = 1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
        L3e:
            boolean r5 = r1.containsKey(r4)
            if (r5 != 0) goto L4c
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r1.put(r4, r5)
        L4c:
            java.lang.Object r4 = r1.get(r4)
            java.util.List r4 = (java.util.List) r4
            r4.add(r3)
        L55:
            int r2 = r2 + 1
            goto Le
        L58:
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L60:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lb8
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getValue()
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r2 = r2.getKey()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r5 = 2
            if (r2 != r5) goto L8b
            int r2 = r9.f55341V
            float r2 = (float) r2
            r5 = 1059648963(0x3f28f5c3, float:0.66)
            float r2 = r2 * r5
            int r2 = java.lang.Math.round(r2)
            goto L8d
        L8b:
            int r2 = r9.f55341V
        L8d:
            java.util.Iterator r5 = r3.iterator()
            r6 = 0
        L92:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L60
            java.lang.Object r7 = r5.next()
            android.view.View r7 = (android.view.View) r7
            int r7 = r7.getId()
            androidx.constraintlayout.widget.c$a r7 = r0.i(r7)
            androidx.constraintlayout.widget.c$b r7 = r7.f30303e
            r7.f30319A = r4
            r7.f30320B = r2
            r7.f30321C = r6
            int r7 = r3.size()
            float r7 = (float) r7
            r8 = 1135869952(0x43b40000, float:360.0)
            float r8 = r8 / r7
            float r6 = r6 + r8
            goto L92
        Lb8:
            r0.b(r9)
            return
    }

    @Override // android.view.View
    public final void setBackgroundColor(int r1) {
            r0 = this;
            Bf.g r0 = r0.f55342W
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            r0.m(r1)
            return
    }
}
