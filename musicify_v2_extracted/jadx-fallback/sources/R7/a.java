package R7;

import com.apple.android.music.common.w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a<T extends com.apple.android.music.common.w0> extends com.apple.android.music.common.C3466g implements R7.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final T f16949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.common.w0 f16950e;

    public a(T r2) {
            r1 = this;
            r1.<init>()
            r1.f16949d = r2
            java.util.ArrayList r0 = new java.util.ArrayList
            com.apple.android.music.common.w0[] r2 = new com.apple.android.music.common.w0[]{r2}
            java.util.List r2 = java.util.Arrays.asList(r2)
            r0.<init>(r2)
            r1.f41620c = r0
            return
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final void addObserver(Z6.f.a r1) {
            r0 = this;
            return
    }

    @Override // R7.f
    public final java.lang.String b() {
            r0 = this;
            com.apple.android.music.common.w0 r0 = r0.f16950e
            if (r0 != 0) goto L7
            java.lang.String r0 = ""
            return r0
        L7:
            java.lang.String r0 = r0.b()
            return r0
    }

    @Override // R7.f
    public final int getViewCount() {
            r0 = this;
            com.apple.android.music.common.w0 r0 = r0.f16950e
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.getViewCount()
            return r0
    }

    @Override // R7.f
    public final java.lang.String j() {
            r0 = this;
            com.apple.android.music.common.w0 r0 = r0.f16950e
            if (r0 != 0) goto L7
            java.lang.String r0 = ""
            return r0
        L7:
            java.lang.String r0 = r0.j()
            return r0
    }

    public final void r(R7.f r3) {
            r2 = this;
            r0 = r3
            com.apple.android.music.common.w0 r0 = (com.apple.android.music.common.w0) r0
            r2.f16950e = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            com.apple.android.music.common.w0 r3 = (com.apple.android.music.common.w0) r3
            T extends com.apple.android.music.common.w0 r1 = r2.f16949d
            com.apple.android.music.common.w0[] r3 = new com.apple.android.music.common.w0[]{r3, r1}
            java.util.List r3 = java.util.Arrays.asList(r3)
            r0.<init>(r3)
            r2.f41620c = r0
            return
    }

    @Override // com.apple.android.music.common.w0
    public final void release() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final void removeObserver(Z6.f.a r1) {
            r0 = this;
            return
    }
}
