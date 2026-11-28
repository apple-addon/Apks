package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4609h0 implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Re.C1906e f53765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static com.google.android.gms.internal.measurement.C4609h0 f53766b;

    public static final java.lang.Object b(p308oi.a r4, p308oi.p r5, p150gi.c r6) {
            boolean r0 = r6 instanceof p482xh.C6862g
            if (r0 == 0) goto L13
            r0 = r6
            xh.g r0 = (p482xh.C6862g) r0
            int r1 = r0.f84018b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f84018b = r1
            goto L18
        L13:
            xh.g r0 = new xh.g
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f84017a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f84018b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)     // Catch: p482xh.C6856a -> L41
            goto L41
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            xh.h r6 = new xh.h     // Catch: p482xh.C6856a -> L41
            r2 = 0
            r6.<init>(r4, r5, r2)     // Catch: p482xh.C6856a -> L41
            r0.f84018b = r3     // Catch: p482xh.C6856a -> L41
            java.lang.Object r4 = Nj.H.e(r6, r0)     // Catch: p482xh.C6856a -> L41
            if (r4 != r1) goto L41
            return r1
        L41:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public static final java.lang.Object c(p482xh.C6870o r2, java.lang.Object r3, float r4, p150gi.i r5) {
            xh.f r0 = new xh.f
            r1 = 0
            r0.<init>(r2, r4, r1)
            K.O0 r4 = K.O0.Default
            java.lang.Object r2 = r2.b(r3, r4, r0, r5)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L11
            return r2
        L11:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public static final java.util.ArrayList d(java.util.List r16, java.util.Collection r17, Ei.InterfaceC1088v r18) {
            r0 = r17
            java.lang.String r1 = "oldValueParameters"
            kotlin.jvm.internal.l.g(r0, r1)
            r16.size()
            r0.size()
            r1 = r16
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r0 = p042bi.v.U0(r1, r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L26:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L87
            java.lang.Object r2 = r0.next()
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r3 = r2.component1()
            r10 = r3
            uj.z r10 = (p426uj.AbstractC6333z) r10
            java.lang.Object r2 = r2.component2()
            Ei.n0 r2 = (Ei.n0) r2
            Hi.e0 r4 = new Hi.e0
            int r7 = r2.getIndex()
            Fi.g r8 = r2.getAnnotations()
            dj.f r9 = r2.getName()
            java.lang.String r3 = "getName(...)"
            kotlin.jvm.internal.l.f(r9, r3)
            boolean r11 = r2.z0()
            boolean r12 = r2.p0()
            boolean r13 = r2.m0()
            uj.z r3 = r2.t0()
            if (r3 == 0) goto L72
            Ei.D r3 = p232kj.d.j(r18)
            Bi.m r3 = r3.j()
            uj.z r3 = r3.f(r10)
        L70:
            r14 = r3
            goto L74
        L72:
            r3 = 0
            goto L70
        L74:
            Ei.b0 r15 = r2.h()
            java.lang.String r2 = "getSource(...)"
            kotlin.jvm.internal.l.f(r15, r2)
            r6 = 0
            r5 = r18
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1.add(r4)
            goto L26
        L87:
            return r1
    }

    public static final p169hi.b e(java.lang.Enum[] r1) {
            java.lang.String r0 = "entries"
            kotlin.jvm.internal.l.g(r1, r0)
            hi.b r0 = new hi.b
            r0.<init>(r1)
            return r0
    }

    public static final java.lang.String f(com.apple.android.music.mediaapi.models.Concert r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.getArtist()
            if (r0 == 0) goto L13
            java.lang.String r0 = r0.getTitle()
            if (r0 != 0) goto L12
            goto L13
        L12:
            return r0
        L13:
            java.lang.String r1 = r1.getTitle()
            return r1
    }

    public static final Ri.T g(Ei.InterfaceC1072e r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = p232kj.d.f62951a
            uj.H r3 = r3.m()
            uj.Y r3 = r3.n0()
            java.util.Collection r3 = r3.b()
            java.util.Iterator r3 = r3.iterator()
        L17:
            boolean r0 = r3.hasNext()
            r1 = 0
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r3.next()
            uj.z r0 = (p426uj.AbstractC6333z) r0
            boolean r2 = Bi.m.y(r0)
            if (r2 != 0) goto L17
            uj.Y r0 = r0.n0()
            Ei.h r0 = r0.d()
            int r2 = p151gj.h.f58874a
            Ei.f r2 = Ei.EnumC1073f.CLASS
            boolean r2 = p151gj.h.n(r0, r2)
            if (r2 != 0) goto L44
            Ei.f r2 = Ei.EnumC1073f.ENUM_CLASS
            boolean r2 = p151gj.h.n(r0, r2)
            if (r2 == 0) goto L17
        L44:
            java.lang.String r3 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            kotlin.jvm.internal.l.e(r0, r3)
            Ei.e r0 = (Ei.InterfaceC1072e) r0
            goto L4d
        L4c:
            r0 = r1
        L4d:
            if (r0 != 0) goto L50
            return r1
        L50:
            nj.l r3 = r0.j0()
            boolean r2 = r3 instanceof Ri.T
            if (r2 == 0) goto L5b
            r1 = r3
            Ri.T r1 = (Ri.T) r1
        L5b:
            if (r1 != 0) goto L62
            Ri.T r3 = g(r0)
            return r3
        L62:
            return r1
    }

    public static final void h(androidx.fragment.app.ComponentCallbacksC2867o r2, java.lang.String r3, java.lang.String... r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.fragment.app.G r0 = r2.getChildFragmentManager()
            boolean r0 = r0.Q()
            if (r0 == 0) goto L10
            return
        L10:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "bag_key_array"
            r0.putSerializable(r1, r4)
            java.lang.String r1 = "MANAGE_SUBSCRIPTION_WEBVIEW_TITLE"
            r0.putString(r1, r3)
            java.lang.String r3 = "fragment_requestcode"
            r1 = 1003(0x3eb, float:1.406E-42)
            r0.putInt(r3, r1)
            int r3 = r4.length
            r1 = 0
            if (r3 != 0) goto L2c
            r3 = r1
            goto L31
        L2c:
            int r3 = r4.length
            int r3 = r3 + (-1)
            r3 = r4[r3]
        L31:
            java.lang.String r4 = "purchase-history"
            boolean r3 = r4.equalsIgnoreCase(r3)
            if (r3 == 0) goto L4a
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "android-enabled"
            java.lang.String r1 = "true"
            r3.<init>(r4, r1)
            kotlin.Pair[] r3 = new kotlin.Pair[]{r3}
            java.util.HashMap r1 = p042bi.H.r(r3)
        L4a:
            if (r1 == 0) goto L51
            java.lang.String r3 = "request_params"
            r0.putSerializable(r3, r1)
        L51:
            java.lang.String r3 = "display_as_sheet"
            r4 = 0
            r0.putBoolean(r3, r4)
            com.apple.android.music.settings.fragment.q r3 = new com.apple.android.music.settings.fragment.q
            r3.<init>()
            r3.setArguments(r0)
            androidx.fragment.app.G r2 = r2.getChildFragmentManager()
            java.lang.Class<com.apple.android.music.settings.fragment.q> r4 = com.apple.android.music.settings.fragment.q.class
            java.lang.String r4 = r4.getSimpleName()
            r3.show(r2, r4)
            return
    }

    public static final void i(java.lang.String r5, p445vi.d r6) {
            java.lang.String r0 = "baseClass"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "in the polymorphic scope of '"
            r0.<init>(r1)
            java.lang.String r1 = r6.i()
            r0.append(r1)
            r1 = 39
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            bk.i r1 = new bk.i
            if (r5 != 0) goto L29
            java.lang.String r5 = "Class discriminator was missing and no default serializers were registered "
            r6 = 46
            java.lang.String r5 = J3.J.c(r6, r5, r0)
            goto L4a
        L29:
            java.lang.String r2 = "Serializer for subclass '"
            java.lang.String r3 = "' is not found "
            java.lang.String r4 = ".\nCheck if class with serial name '"
            java.lang.StringBuilder r0 = A6.m.b(r2, r5, r3, r0, r4)
            java.lang.String r2 = "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '"
            java.lang.String r3 = "' has to be '@Serializable', and the base class '"
            G4.A.c(r0, r5, r2, r5, r3)
            java.lang.String r5 = r6.i()
            r0.append(r5)
            java.lang.String r5 = "' has to be sealed and '@Serializable'."
            r0.append(r5)
            java.lang.String r5 = r0.toString()
        L4a:
            r1.<init>(r5)
            throw r1
    }

    public static void j(android.os.Parcel r1, int r2, java.lang.Boolean r3) {
            if (r3 != 0) goto L3
            return
        L3:
            r0 = 4
            w(r1, r2, r0)
            boolean r2 = r3.booleanValue()
            r1.writeInt(r2)
            return
    }

    public static void k(android.os.Parcel r0, int r1, android.os.Bundle r2) {
            if (r2 != 0) goto L3
            return
        L3:
            int r1 = x(r0, r1)
            r0.writeBundle(r2)
            y(r0, r1)
            return
    }

    public static void l(android.os.Parcel r0, int r1, byte[] r2) {
            if (r2 != 0) goto L3
            return
        L3:
            int r1 = x(r0, r1)
            r0.writeByteArray(r2)
            y(r0, r1)
            return
    }

    public static void m(android.os.Parcel r0, int r1, android.os.IBinder r2) {
            if (r2 != 0) goto L3
            return
        L3:
            int r1 = x(r0, r1)
            r0.writeStrongBinder(r2)
            y(r0, r1)
            return
    }

    public static void n(android.os.Parcel r0, int r1, int[] r2) {
            if (r2 != 0) goto L3
            return
        L3:
            int r1 = x(r0, r1)
            r0.writeIntArray(r2)
            y(r0, r1)
            return
    }

    public static void o(android.os.Parcel r3, int r4, java.util.ArrayList r5) {
            if (r5 != 0) goto L3
            return
        L3:
            int r4 = x(r3, r4)
            int r0 = r5.size()
            r3.writeInt(r0)
            r1 = 0
        Lf:
            if (r1 >= r0) goto L21
            java.lang.Object r2 = r5.get(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r3.writeInt(r2)
            int r1 = r1 + 1
            goto Lf
        L21:
            y(r3, r4)
            return
    }

    public static void p(android.os.Parcel r1, int r2, java.lang.Integer r3) {
            if (r3 != 0) goto L3
            return
        L3:
            r0 = 4
            w(r1, r2, r0)
            int r2 = r3.intValue()
            r1.writeInt(r2)
            return
    }

    public static void q(android.os.Parcel r0, int r1, long[] r2) {
            if (r2 != 0) goto L3
            return
        L3:
            int r1 = x(r0, r1)
            r0.writeLongArray(r2)
            y(r0, r1)
            return
    }

    public static void r(android.os.Parcel r0, int r1, android.os.Parcelable r2, int r3) {
            if (r2 != 0) goto L3
            return
        L3:
            int r1 = x(r0, r1)
            r2.writeToParcel(r0, r3)
            y(r0, r1)
            return
    }

    public static void s(android.os.Parcel r0, int r1, java.lang.String r2) {
            if (r2 != 0) goto L3
            return
        L3:
            int r1 = x(r0, r1)
            r0.writeString(r2)
            y(r0, r1)
            return
    }

    public static void t(android.os.Parcel r0, int r1, java.util.List r2) {
            if (r2 != 0) goto L3
            return
        L3:
            int r1 = x(r0, r1)
            r0.writeStringList(r2)
            y(r0, r1)
            return
    }

    public static void u(android.os.Parcel r6, int r7, android.os.Parcelable[] r8, int r9) {
            if (r8 != 0) goto L3
            return
        L3:
            int r7 = x(r6, r7)
            int r0 = r8.length
            r6.writeInt(r0)
            r1 = 0
            r2 = r1
        Ld:
            if (r2 >= r0) goto L38
            r3 = r8[r2]
            if (r3 != 0) goto L17
            r6.writeInt(r1)
            goto L35
        L17:
            int r4 = r6.dataPosition()
            r5 = 1
            r6.writeInt(r5)
            int r5 = r6.dataPosition()
            r3.writeToParcel(r6, r9)
            int r3 = r6.dataPosition()
            r6.setDataPosition(r4)
            int r4 = r3 - r5
            r6.writeInt(r4)
            r6.setDataPosition(r3)
        L35:
            int r2 = r2 + 1
            goto Ld
        L38:
            y(r6, r7)
            return
    }

    public static void v(android.os.Parcel r6, int r7, java.util.List r8) {
            if (r8 != 0) goto L3
            return
        L3:
            int r7 = x(r6, r7)
            int r0 = r8.size()
            r6.writeInt(r0)
            r1 = 0
            r2 = r1
        L10:
            if (r2 >= r0) goto L3f
            java.lang.Object r3 = r8.get(r2)
            android.os.Parcelable r3 = (android.os.Parcelable) r3
            if (r3 != 0) goto L1e
            r6.writeInt(r1)
            goto L3c
        L1e:
            int r4 = r6.dataPosition()
            r5 = 1
            r6.writeInt(r5)
            int r5 = r6.dataPosition()
            r3.writeToParcel(r6, r1)
            int r3 = r6.dataPosition()
            r6.setDataPosition(r4)
            int r4 = r3 - r5
            r6.writeInt(r4)
            r6.setDataPosition(r3)
        L3c:
            int r2 = r2 + 1
            goto L10
        L3f:
            y(r6, r7)
            return
    }

    public static void w(android.os.Parcel r0, int r1, int r2) {
            int r2 = r2 << 16
            r1 = r1 | r2
            r0.writeInt(r1)
            return
    }

    public static int x(android.os.Parcel r1, int r2) {
            r0 = -65536(0xffffffffffff0000, float:NaN)
            r2 = r2 | r0
            r1.writeInt(r2)
            r2 = 0
            r1.writeInt(r2)
            int r1 = r1.dataPosition()
            return r1
    }

    public static void y(android.os.Parcel r2, int r3) {
            int r0 = r2.dataPosition()
            int r1 = r0 - r3
            int r3 = r3 + (-4)
            r2.setDataPosition(r3)
            r2.writeInt(r1)
            r2.setDataPosition(r0)
            return
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.q0()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
    }
}
