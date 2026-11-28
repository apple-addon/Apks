package p260m9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements p380s9.b {
    @Override // p380s9.b
    public final java.lang.String a() {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            r1 = 2132019481(0x7f140919, float:1.9677298E38)
            java.lang.String r0 = "getString(...)"
            java.lang.String r1 = J3.r.e(r1, r0)
            return r1
    }

    @Override // p380s9.b
    public final java.lang.String b() {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            r1 = 2132019480(0x7f140918, float:1.9677296E38)
            java.lang.String r0 = "getString(...)"
            java.lang.String r1 = J3.r.e(r1, r0)
            return r1
    }

    @Override // p380s9.b
    public final float c() {
            r3 = this;
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131166667(0x7f0705cb, float:1.7947586E38)
            r2 = 1
            r0.getValue(r1, r3, r2)
            float r3 = r3.getFloat()
            return r3
    }

    @Override // p380s9.b
    public final java.lang.String d() {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            r1 = 2132018574(0x7f14058e, float:1.9675458E38)
            java.lang.String r0 = "getString(...)"
            java.lang.String r1 = J3.r.e(r1, r0)
            return r1
    }

    @Override // p380s9.b
    public final java.lang.String e(java.lang.String r3) {
            r2 = this;
            if (r3 == 0) goto L24
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.NumberFormatException -> L24
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.NumberFormatException -> L24
            android.content.res.Resources r2 = r2.getResources()     // Catch: java.lang.NumberFormatException -> L24
            int r0 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L24
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L24
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.NumberFormatException -> L24
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.NumberFormatException -> L24
            r1 = 2131886124(0x7f12002c, float:1.9406818E38)
            java.lang.String r2 = r2.getQuantityString(r1, r0, r3)     // Catch: java.lang.NumberFormatException -> L24
            return r2
        L24:
            r2 = 0
            return r2
    }

    @Override // p380s9.b
    public final java.lang.String f() {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            r1 = 2132019480(0x7f140918, float:1.9677296E38)
            java.lang.String r0 = "getString(...)"
            java.lang.String r1 = J3.r.e(r1, r0)
            return r1
    }
}
