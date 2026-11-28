package I;

import com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k1 implements InterfaceC1264t, Rf.q, IFairPlayCoreProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6792a;

    public /* synthetic */ k1(Object obj) {
        this.f6792a = obj;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0119  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0150, code lost:
    
        if (r1 == r2) goto L65;
     */
    /* JADX WARN: Type inference failed for: r3v0, types: [int, jk.D] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(p150gi.c r18, java.lang.String r19, java.util.Map r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I.k1.a(gi.c, java.lang.String, java.util.Map):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:55:0x013b  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0172, code lost:
    
        if (r1 == r2) goto L65;
     */
    /* JADX WARN: Type inference failed for: r3v0, types: [int, jk.D] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(p150gi.c r18, java.lang.String r19, java.lang.String r20, java.util.Map r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I.k1.b(gi.c, java.lang.String, java.lang.String, java.util.Map):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:55:0x013b  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0172, code lost:
    
        if (r1 == r2) goto L65;
     */
    /* JADX WARN: Type inference failed for: r3v0, types: [int, jk.D] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(p150gi.c r18, java.lang.String r19, java.lang.String r20, java.util.Map r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I.k1.c(gi.c, java.lang.String, java.lang.String, java.util.Map):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:55:0x013b  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0172, code lost:
    
        if (r1 == r2) goto L65;
     */
    /* JADX WARN: Type inference failed for: r3v0, types: [int, jk.D] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(p150gi.c r18, java.lang.String r19, java.lang.String r20, java.util.Map r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I.k1.d(gi.c, java.lang.String, java.lang.String, java.util.Map):java.lang.Object");
    }

    @Override // I.InterfaceC1264t
    public F get(int i10) {
        return ((I[]) this.f6792a)[i10];
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider
    public int getDeviceType() {
        return ((com.apple.android.music.foothill.impl.c) this.f6792a).a();
    }

    @Override // Rf.s
    public Object o() {
        return new Mf.d();
    }

    public k1(int i10, TimeUnit timeUnit) {
        kotlin.jvm.internal.l.g(timeUnit, "timeUnit");
        this.f6792a = new nk.k(mk.d.f65635h, i10, timeUnit);
    }

    public k1(float f10, float f11, AbstractC1262s abstractC1262s) {
        int iB = abstractC1262s.b();
        I[] iArr = new I[iB];
        for (int i10 = 0; i10 < iB; i10++) {
            iArr[i10] = new I(f10, f11, abstractC1262s.a(i10));
        }
        this.f6792a = iArr;
    }
}
