package p322pc;

/* JADX INFO: renamed from: pc.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5720y implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f68543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p263mc.InterfaceC5482a f68544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f68545c;

    public C5720y(float r1, p263mc.InterfaceC5482a r2, java.lang.Integer r3) {
            r0 = this;
            r0.<init>()
            r0.f68543a = r1
            r0.f68544b = r2
            r0.f68545c = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r9 = this;
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r11 = r11 & 3
            r0 = 2
            if (r11 != r0) goto L18
            boolean r11 = r10.j()
            if (r11 != 0) goto L14
            goto L18
        L14:
            r10.I()
            goto L81
        L18:
            mc.a r11 = r9.f68544b
            float r1 = r9.f68543a
            r2 = 0
            p322pc.I.a(r1, r11, r10, r2)
            java.lang.Integer r9 = r9.f68545c
            if (r9 == 0) goto L81
            int r11 = r9.intValue()
            r1 = 1
            if (r11 == r0) goto L31
            int r11 = r9.intValue()
            if (r11 != r1) goto L81
        L31:
            int r11 = r9.intValue()
            if (r11 != r1) goto L3f
            r9 = 2131232381(0x7f08067d, float:1.808087E38)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            goto L4e
        L3f:
            int r9 = r9.intValue()
            if (r9 != r0) goto L4d
            r9 = 2131232382(0x7f08067e, float:1.8080872E38)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            goto L4e
        L4d:
            r9 = 0
        L4e:
            if (r9 == 0) goto L81
            android.widget.RemoteViews r11 = new android.widget.RemoteViews
            z0.E1 r0 = X2.j.f25517b
            java.lang.Object r0 = r10.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            java.lang.String r0 = r0.getPackageName()
            r1 = 2131558511(0x7f0d006f, float:1.874234E38)
            r11.<init>(r0, r1)
            r0 = 2131362046(0x7f0a00fe, float:1.8343862E38)
            int r9 = r9.intValue()
            r11.setImageViewResource(r0, r9)
            X2.s$a r9 = X2.s.a.f25535a
            X2.s r3 = p135g3.B.h(r9)
            float r6 = p302oc.b.w
            r5 = 0
            r8 = 3
            r4 = 0
            r7 = r6
            X2.s r9 = p135g3.t.d(r3, r4, r5, r6, r7, r8)
            Z2.C2752f.a(r11, r9, r10, r2)
        L81:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
