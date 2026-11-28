package K;

/* JADX INFO: renamed from: K.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1552p implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9754a;

    public /* synthetic */ C1552p(int r1) {
            r0 = this;
            r0.f9754a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r2 = r2.f9754a
            switch(r2) {
                case 0: goto L64;
                case 1: goto L3e;
                case 2: goto L29;
                case 3: goto L1a;
                case 4: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.intValue()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        Ld:
            mh.o r3 = (p268mh.InterfaceC5518o) r3
            java.lang.String r2 = "$this$hazeEffect"
            kotlin.jvm.internal.l.g(r3, r2)
            r3.P1()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1a:
            V0.M r3 = (V0.M) r3
            java.lang.String r2 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r3, r2)
            r2 = 15
            r3.e(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L29:
            java.lang.Byte r3 = (java.lang.Byte) r3
            r3.byteValue()
            java.lang.Object[] r2 = new java.lang.Object[]{r3}
            r3 = 1
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)
            java.lang.String r3 = "%02x"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            return r2
        L3e:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.String r2 = "it"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.Object r2 = r3.getKey()
            java.lang.Object r3 = r3.getValue()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "    "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = "="
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = r0.toString()
            return r2
        L64:
            android.view.TextureView r3 = (android.view.TextureView) r3
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
