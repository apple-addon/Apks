package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3568x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.L1 f42693b;

    public C3568x() {
            r1 = this;
            r1.<init>()
            r0 = 2131558932(0x7f0d0214, float:1.8743194E38)
            r1.f42692a = r0
            return
    }

    public C3568x(int r1) {
            r0 = this;
            r0.<init>()
            r0.f42692a = r1
            return
    }

    public int a(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            int r0 = r0.f42692a
            return r0
    }

    public int b(int r1) {
            r0 = this;
            int r0 = r0.f42692a
            return r0
    }

    public void c(com.apple.android.music.common.w0 r1) {
            r0 = this;
            r0.f42693b = r1
            return
    }

    public int d(int r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            com.apple.android.music.L1 r0 = r0.f42693b
            if (r0 == 0) goto L9
            int r0 = r0.f(r1)
            return r0
        L9:
            r0 = 0
            return r0
    }
}
