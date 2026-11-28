package Q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends com.apple.android.music.common.C3568x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p181i9.c f15710c;

    @Override // com.apple.android.music.common.C3568x
    public final int b(int r2) {
            r1 = this;
            r0 = 1112(0x458, float:1.558E-42)
            if (r0 != r2) goto L8
            r1 = 2131560288(0x7f0d0760, float:1.8745944E38)
            return r1
        L8:
            r0 = 1113(0x459, float:1.56E-42)
            if (r0 != r2) goto L10
            r1 = 2131559368(0x7f0d03c8, float:1.8744078E38)
            return r1
        L10:
            i9.c r1 = r1.f15710c
            int r1 = r1.b(r2)
            return r1
    }

    @Override // com.apple.android.music.common.C3568x
    public final void c(com.apple.android.music.common.w0 r1) {
            r0 = this;
            r0.f42693b = r1
            i9.c r0 = r0.f15710c
            r0.f42693b = r1
            return
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int r3, com.apple.android.music.model.CollectionItemView r4) {
            r2 = this;
            int r0 = super.d(r3, r4)
            r1 = 1112(0x458, float:1.558E-42)
            if (r0 == r1) goto L14
            r1 = 1113(0x459, float:1.56E-42)
            if (r0 != r1) goto Ld
            goto L14
        Ld:
            i9.c r2 = r2.f15710c
            int r2 = r2.d(r3, r4)
            return r2
        L14:
            return r0
    }
}
