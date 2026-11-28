package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.graphics.drawable.ColorDrawable f39054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f39056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f39057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.graphics.Typeface f39058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.graphics.Paint f39059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment f39060h;

    public Y(com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment r3) {
            r2 = this;
            r2.f39060h = r3
            r0 = 11
            r2.<init>(r0)
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r0.<init>()
            r2.f39054b = r0
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r0 = r0.getDimension(r1)
            int r0 = (int) r0
            r2.f39055c = r0
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2132017993(0x7f140349, float:1.967428E38)
            java.lang.String r0 = r0.getString(r1)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r2.f39056d = r0
            android.content.Context r3 = r3.getContext()
            if (r3 == 0) goto L49
            android.content.res.Resources r3 = r3.getResources()
            if (r3 == 0) goto L49
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            goto L4a
        L49:
            r3 = 0
        L4a:
            r0 = 2
            r1 = 1099431936(0x41880000, float:17.0)
            float r3 = android.util.TypedValue.applyDimension(r0, r1, r3)
            r2.f39057e = r3
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            r0 = 2131296304(0x7f090030, float:1.821052E38)
            android.graphics.Typeface r3 = p253m2.g.a(r3, r0)
            r2.f39058f = r3
            android.graphics.Paint r3 = new android.graphics.Paint
            r3.<init>()
            r2.f39059g = r3
            return
    }
}
