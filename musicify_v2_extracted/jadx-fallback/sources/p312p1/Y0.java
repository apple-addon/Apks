package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y0 {
    public static final p312p1.W0 a(int r3, java.util.ArrayList r4) {
            int r0 = r4.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L1b
            java.lang.Object r2 = r4.get(r1)
            p1.W0 r2 = (p312p1.W0) r2
            int r2 = r2.f67862a
            if (r2 != r3) goto L18
            java.lang.Object r3 = r4.get(r1)
            p1.W0 r3 = (p312p1.W0) r3
            return r3
        L18:
            int r1 = r1 + 1
            goto L5
        L1b:
            r3 = 0
            return r3
    }

    public static final p507z1.Q b(p447w1.C6562q r2) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            w1.K<w1.a<oi.l<java.util.List<z1.Q>, java.lang.Boolean>>> r1 = p447w1.C6561p.f80153a
            java.lang.Object r2 = p447w1.r.a(r2, r1)
            w1.a r2 = (p447w1.C6546a) r2
            if (r2 == 0) goto L29
            T extends ai.f<? extends java.lang.Boolean> r2 = r2.f80128b
            oi.l r2 = (p308oi.l) r2
            if (r2 == 0) goto L29
            java.lang.Object r2 = r2.invoke(r0)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L29
            r2 = 0
            java.lang.Object r2 = r0.get(r2)
            z1.Q r2 = (p507z1.Q) r2
            return r2
        L29:
            r2 = 0
            return r2
    }

    public static final R1.b c(p312p1.X r3, int r4) {
            java.util.HashMap r3 = r3.getLayoutNodeToHolder()
            java.util.Set r3 = r3.entrySet()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        Le:
            boolean r0 = r3.hasNext()
            r1 = 0
            if (r0 == 0) goto L27
            java.lang.Object r0 = r3.next()
            r2 = r0
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getKey()
            o1.E r2 = (p291o1.E) r2
            int r2 = r2.f66480b
            if (r2 != r4) goto Le
            goto L28
        L27:
            r0 = r1
        L28:
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            if (r0 == 0) goto L33
            java.lang.Object r3 = r0.getValue()
            R1.b r3 = (R1.b) r3
            return r3
        L33:
            return r1
    }

    public static final java.lang.String d(int r1) {
            if (r1 != 0) goto L5
            java.lang.String r1 = "android.widget.Button"
            return r1
        L5:
            r0 = 1
            if (r1 != r0) goto Lb
            java.lang.String r1 = "android.widget.CheckBox"
            return r1
        Lb:
            r0 = 3
            if (r1 != r0) goto L11
            java.lang.String r1 = "android.widget.RadioButton"
            return r1
        L11:
            r0 = 5
            if (r1 != r0) goto L17
            java.lang.String r1 = "android.widget.ImageView"
            return r1
        L17:
            r0 = 6
            if (r1 != r0) goto L1d
            java.lang.String r1 = "android.widget.Spinner"
            return r1
        L1d:
            r0 = 7
            if (r1 != r0) goto L23
            java.lang.String r1 = "android.widget.NumberPicker"
            return r1
        L23:
            r1 = 0
            return r1
    }
}
