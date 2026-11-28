package Uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class A implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22903a;

    public /* synthetic */ A(int r1) {
            r0 = this;
            r1 = 1
            r0.f22903a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ A(int r1, byte r2) {
            r0 = this;
            r0.f22903a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8) {
            r6 = this;
            int r6 = r6.f22903a
            switch(r6) {
                case 0: goto L5d;
                case 1: goto L4b;
                case 2: goto L38;
                default: goto L5;
            }
        L5:
            L0.w r7 = (L0.w) r7
            w0.p1 r8 = (p446w0.C6472p1) r8
            java.lang.Long r0 = r8.d()
            java.lang.Long r1 = r8.c()
            long r6 = r8.b()
            java.lang.Long r2 = java.lang.Long.valueOf(r6)
            ui.f r6 = r8.f79581a
            int r7 = r6.f76976a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            int r6 = r6.f76977b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            int r6 = r8.a()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5}
            java.util.List r6 = p042bi.o.t(r6)
            return r6
        L38:
            java.util.List r7 = (java.util.List) r7
            java.util.List r8 = (java.util.List) r8
            if (r7 == 0) goto L4a
            java.util.Collection r7 = (java.util.Collection) r7
            java.util.ArrayList r6 = p042bi.v.O0(r7)
            java.util.Collection r8 = (java.util.Collection) r8
            r6.addAll(r8)
            r8 = r6
        L4a:
            return r8
        L4b:
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Integer r8 = (java.lang.Integer) r8
            r8.getClass()
            r6 = 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r6)
            p057cb.C3153b0.e(r7, r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L5d:
            ei.e$a r8 = (ei.e.a) r8
            boolean r6 = r8 instanceof Nj.M0
            if (r6 == 0) goto L7d
            boolean r6 = r7 instanceof java.lang.Integer
            if (r6 == 0) goto L6a
            java.lang.Integer r7 = (java.lang.Integer) r7
            goto L6b
        L6a:
            r7 = 0
        L6b:
            r6 = 1
            if (r7 == 0) goto L73
            int r7 = r7.intValue()
            goto L74
        L73:
            r7 = r6
        L74:
            if (r7 != 0) goto L78
            r7 = r8
            goto L7d
        L78:
            int r7 = r7 + r6
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
        L7d:
            return r7
    }
}
