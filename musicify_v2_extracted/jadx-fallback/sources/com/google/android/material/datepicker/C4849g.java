package com.google.android.material.datepicker;

/* JADX INFO: renamed from: com.google.android.material.datepicker.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4849g extends android.widget.BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Calendar f54661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f54662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f54663c;

    public C4849g() {
            r2 = this;
            r2.<init>()
            r0 = 0
            java.util.Calendar r0 = com.google.android.material.datepicker.E.e(r0)
            r2.f54661a = r0
            r1 = 7
            int r1 = r0.getMaximum(r1)
            r2.f54662b = r1
            int r0 = r0.getFirstDayOfWeek()
            r2.f54663c = r0
            return
    }

    public C4849g(int r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            java.util.Calendar r0 = com.google.android.material.datepicker.E.e(r0)
            r2.f54661a = r0
            r1 = 7
            int r0 = r0.getMaximum(r1)
            r2.f54662b = r0
            r2.f54663c = r3
            return
    }

    @Override // android.widget.Adapter
    public final int getCount() {
            r0 = this;
            int r0 = r0.f54662b
            return r0
    }

    @Override // android.widget.Adapter
    public final java.lang.Object getItem(int r2) {
            r1 = this;
            int r0 = r1.f54662b
            if (r2 < r0) goto L6
            r1 = 0
            return r1
        L6:
            int r1 = r1.f54663c
            int r2 = r2 + r1
            if (r2 <= r0) goto Lc
            int r2 = r2 - r0
        Lc:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            return r1
    }

    @Override // android.widget.Adapter
    public final long getItemId(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.widget.Adapter
    @android.annotation.SuppressLint({"WrongConstant"})
    public final android.view.View getView(int r3, android.view.View r4, android.view.ViewGroup r5) {
            r2 = this;
            r0 = r4
            android.widget.TextView r0 = (android.widget.TextView) r0
            if (r4 != 0) goto L18
            android.content.Context r4 = r5.getContext()
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            r0 = 2131559519(0x7f0d045f, float:1.8744384E38)
            r1 = 0
            android.view.View r4 = r4.inflate(r0, r5, r1)
            r0 = r4
            android.widget.TextView r0 = (android.widget.TextView) r0
        L18:
            int r4 = r2.f54663c
            int r3 = r3 + r4
            int r4 = r2.f54662b
            if (r3 <= r4) goto L20
            int r3 = r3 - r4
        L20:
            java.util.Calendar r2 = r2.f54661a
            r4 = 7
            r2.set(r4, r3)
            android.content.res.Resources r3 = r0.getResources()
            android.content.res.Configuration r3 = r3.getConfiguration()
            java.util.Locale r3 = r3.locale
            r1 = 4
            java.lang.String r3 = r2.getDisplayName(r4, r1, r3)
            r0.setText(r3)
            android.content.Context r3 = r5.getContext()
            r5 = 2132019013(0x7f140745, float:1.9676349E38)
            java.lang.String r3 = r3.getString(r5)
            r5 = 2
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r2 = r2.getDisplayName(r4, r5, r1)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r0.setContentDescription(r2)
            return r0
    }
}
