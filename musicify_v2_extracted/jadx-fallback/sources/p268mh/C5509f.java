package p268mh;

/* JADX INFO: renamed from: mh.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5509f {
    public static V0.AbstractC2555v a(p268mh.InterfaceC5520q r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3 instanceof p268mh.InterfaceC5520q.b
            r1 = 20
            r2 = 0
            if (r0 != 0) goto L29
            boolean r0 = r3 instanceof p268mh.InterfaceC5520q.c
            if (r0 != 0) goto L1f
            boolean r0 = r3 instanceof p268mh.InterfaceC5520q.a
            if (r0 == 0) goto L19
            mh.q$a r3 = (p268mh.InterfaceC5520q.a) r3
            V0.v r3 = r3.f65596a
            return r3
        L19:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L1f:
            mh.q$c r3 = (p268mh.InterfaceC5520q.c) r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r1)
            int r3 = V0.C2558y.f23312j
            throw r2
        L29:
            mh.q$b r3 = (p268mh.InterfaceC5520q.b) r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r1)
            int r3 = V0.C2558y.f23312j
            throw r2
    }
}
