package p268mh;

/* JADX INFO: renamed from: mh.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5511h {
    public static final O0.i a(O0.i r1, p268mh.C5525w r2, p268mh.x r3, p308oi.l<? super p268mh.InterfaceC5518o, kotlin.Unit> r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "style"
            kotlin.jvm.internal.l.g(r3, r0)
            mh.l r0 = new mh.l
            r0.<init>(r2, r3, r4)
            O0.i r1 = r1.d1(r0)
            return r1
    }

    public static O0.i b(O0.i r1, p268mh.C5525w r2, p268mh.x r3, p308oi.l r4, int r5) {
            r0 = r5 & 2
            if (r0 == 0) goto L6
            mh.x r3 = p268mh.x.f65612f
        L6:
            r5 = r5 & 4
            if (r5 == 0) goto Lb
            r4 = 0
        Lb:
            O0.i r1 = a(r1, r2, r3, r4)
            return r1
    }
}
