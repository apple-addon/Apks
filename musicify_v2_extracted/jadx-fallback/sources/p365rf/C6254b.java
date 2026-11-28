package p365rf;

import p365rf.i;

/* JADX INFO: renamed from: rf.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6254b<T extends p365rf.i<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f74958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashSet f74959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public if.c.a f74960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f74961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f74962e;

    public C6254b() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f74958a = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.f74959b = r0
            return
    }

    public final boolean a(p365rf.i<T> r6) {
            r5 = this;
            int r0 = r6.getId()
            java.util.HashSet r1 = r5.f74959b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            boolean r2 = r1.contains(r2)
            r3 = 0
            if (r2 == 0) goto L12
            return r3
        L12:
            java.util.HashMap r2 = r5.f74958a
            int r4 = r5.c()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r2 = r2.get(r4)
            rf.i r2 = (p365rf.i) r2
            if (r2 == 0) goto L27
            r5.e(r2, r3)
        L27:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            boolean r5 = r1.add(r5)
            boolean r0 = r6.isChecked()
            if (r0 != 0) goto L39
            r0 = 1
            r6.setChecked(r0)
        L39:
            return r5
    }

    public final java.util.ArrayList b(p001if.c r5) {
            r4 = this;
            java.util.HashSet r0 = new java.util.HashSet
            java.util.HashSet r4 = r4.f74959b
            r0.<init>(r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r1 = 0
        Ld:
            int r2 = r5.getChildCount()
            if (r1 >= r2) goto L37
            android.view.View r2 = r5.getChildAt(r1)
            boolean r3 = r2 instanceof p365rf.i
            if (r3 == 0) goto L34
            int r3 = r2.getId()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r3 = r0.contains(r3)
            if (r3 == 0) goto L34
            int r2 = r2.getId()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4.add(r2)
        L34:
            int r1 = r1 + 1
            goto Ld
        L37:
            return r4
    }

    public final int c() {
            r1 = this;
            boolean r0 = r1.f74961d
            if (r0 == 0) goto L1b
            java.util.HashSet r1 = r1.f74959b
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L1b
            java.util.Iterator r1 = r1.iterator()
            java.lang.Object r1 = r1.next()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            return r1
        L1b:
            r1 = -1
            return r1
    }

    public final void d() {
            r2 = this;
            if.c$a r0 = r2.f74960c
            if (r0 == 0) goto L26
            java.util.HashSet r1 = new java.util.HashSet
            java.util.HashSet r2 = r2.f74959b
            r1.<init>(r2)
            if.c r2 = r0.f59848a
            if.c$e r0 = r2.f59844g
            if (r0 == 0) goto L26
            rf.b<com.google.android.material.chip.Chip> r1 = r2.f59845h
            r1.b(r2)
            if.c$b r0 = (if.c.b) r0
            if.c r2 = r0.f59849a
            rf.b<com.google.android.material.chip.Chip> r0 = r2.f59845h
            boolean r0 = r0.f74961d
            if (r0 != 0) goto L21
            goto L26
        L21:
            r2.getCheckedChipId()
            r2 = 0
            throw r2
        L26:
            return
    }

    public final boolean e(p365rf.i<T> r4, boolean r5) {
            r3 = this;
            int r0 = r4.getId()
            java.util.HashSet r3 = r3.f74959b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            boolean r1 = r3.contains(r1)
            r2 = 0
            if (r1 != 0) goto L12
            return r2
        L12:
            if (r5 == 0) goto L29
            int r5 = r3.size()
            r1 = 1
            if (r5 != r1) goto L29
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            boolean r5 = r3.contains(r5)
            if (r5 == 0) goto L29
            r4.setChecked(r1)
            return r2
        L29:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            boolean r3 = r3.remove(r5)
            boolean r5 = r4.isChecked()
            if (r5 == 0) goto L3a
            r4.setChecked(r2)
        L3a:
            return r3
    }
}
