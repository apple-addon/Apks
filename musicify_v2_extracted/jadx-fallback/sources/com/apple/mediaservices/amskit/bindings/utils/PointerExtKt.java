package com.apple.mediaservices.amskit.bindings.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u0000*\u00028\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lorg/bytedeco/javacpp/Pointer;", "T", "LFj/i;", "fromPointerVector", "(Lorg/bytedeco/javacpp/Pointer;)LFj/i;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PointerExtKt {
    public static /* synthetic */ org.bytedeco.javacpp.Pointer a(org.bytedeco.javacpp.Pointer r0, long r1) {
            org.bytedeco.javacpp.Pointer r0 = fromPointerVector$lambda$0(r0, r1)
            return r0
    }

    public static final <T extends org.bytedeco.javacpp.Pointer> Fj.i<T> fromPointerVector(T r3) {
            if (r3 != 0) goto L5
            Fj.d r3 = Fj.d.f4468a
            return r3
        L5:
            long r0 = r3.limit()
            ui.i r0 = p425ui.j.o(r0)
            bi.u r0 = p042bi.v.Q(r0)
            Ac.a r1 = new Ac.a
            r2 = 0
            r1.<init>(r3, r2)
            Fj.x r3 = Fj.t.H(r0, r1)
            return r3
    }

    private static final org.bytedeco.javacpp.Pointer fromPointerVector$lambda$0(org.bytedeco.javacpp.Pointer r0, long r1) {
            org.bytedeco.javacpp.Pointer r0 = r0.position(r1)
            return r0
    }
}
