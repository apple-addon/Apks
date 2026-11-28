package Z6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends Z6.d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final android.content.Context f28202s;

    public b(android.content.Context r2, com.apple.android.music.common.actionsheet.C3428t r3, com.apple.android.music.common.C3568x r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "dataSource"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            r1.f28202s = r2
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void m(androidx.recyclerview.widget.RecyclerView.D r3, int r4, java.util.List r5) {
            r2 = this;
            Z6.d$b r3 = (Z6.d.b) r3
            java.lang.String r0 = "payloads"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L14
            r2.y(r3, r4)
            return
        L14:
            r0 = 0
            java.lang.Object r5 = r5.get(r0)
            boolean r0 = r5 instanceof java.util.HashMap
            r1 = 0
            if (r0 == 0) goto L21
            java.util.HashMap r5 = (java.util.HashMap) r5
            goto L22
        L21:
            r5 = r1
        L22:
            if (r5 == 0) goto L6b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            boolean r0 = r5.containsKey(r0)
            if (r0 == 0) goto L6b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.Object r0 = r5.get(r0)
            if (r0 == 0) goto L6b
            androidx.databinding.ViewDataBinding r3 = r3.f28219u
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.android.music.databinding.SmallListHItemBinding"
            kotlin.jvm.internal.l.e(r3, r0)
            q8.Jd r3 = (p338q8.Jd) r3
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r4 = r5.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L5a
            long r4 = java.lang.Long.parseLong(r4)
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r4 = r4 / r0
            int r4 = (int) r4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
        L5a:
            if (r1 == 0) goto L6b
            int r4 = r1.intValue()
            android.content.Context r2 = r2.f28202s
            java.lang.String r2 = Bj.a.e(r2, r4)
            com.apple.android.music.common.views.CustomTextView r3 = r3.f70295d0
            r3.setText(r2)
        L6b:
            return
    }
}
