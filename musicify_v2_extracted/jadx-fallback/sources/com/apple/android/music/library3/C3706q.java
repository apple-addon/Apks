package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3706q implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f44754b;

    public /* synthetic */ C3706q(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f44753a = r2
            r0.f44754b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f44753a
            switch(r0) {
                case 0: goto L17;
                default: goto L5;
            }
        L5:
            uj.z r2 = (p426uj.AbstractC6333z) r2
            kotlin.jvm.internal.l.d(r2)
            java.lang.Object r1 = r1.f44754b
            oi.l r1 = (p308oi.l) r1
            java.lang.Object r1 = r1.invoke(r2)
            java.lang.String r1 = r1.toString()
            return r1
        L17:
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r1 = r1.f44754b
            java.util.List r1 = (java.util.List) r1
            r1.get(r2)
            r1 = 0
            return r1
    }
}
