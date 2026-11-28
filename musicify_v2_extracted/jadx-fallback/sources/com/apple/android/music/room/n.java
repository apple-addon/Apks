package com.apple.android.music.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class n extends com.apple.android.music.common.C3568x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f48642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f48643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f48644e;

    public n() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f48642c = r0
            r1.f48643d = r0
            r0 = 1
            r1.f48644e = r0
            return
    }

    @Override // com.apple.android.music.common.C3568x
    public int b(int r4) {
            r3 = this;
            int r0 = r3.f48643d
            if (r0 != 0) goto L33
            boolean r0 = r3.f48644e
            boolean r1 = r3.f48642c
            r2 = 2131559319(0x7f0d0397, float:1.8743979E38)
            if (r0 != 0) goto Lf
            if (r1 == 0) goto L31
        Lf:
            r0 = 1
            if (r4 == r0) goto L2b
            r0 = 9
            if (r4 == r0) goto L27
            r0 = 42
            if (r4 == r0) goto L2b
            r0 = 36
            if (r4 == r0) goto L2b
            r0 = 37
            if (r4 == r0) goto L23
            goto L31
        L23:
            r2 = 2131559629(0x7f0d04cd, float:1.8744607E38)
            goto L31
        L27:
            r2 = 2131559398(0x7f0d03e6, float:1.8744139E38)
            goto L31
        L2b:
            if (r1 != 0) goto L2e
            goto L31
        L2e:
            r2 = 2131560253(0x7f0d073d, float:1.8745873E38)
        L31:
            r3.f48643d = r2
        L33:
            int r3 = r3.f48643d
            return r3
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            int r0 = r2.getContentType()
            return r0
    }
}
