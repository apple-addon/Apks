package com.google.android.material.datepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G extends androidx.recyclerview.widget.RecyclerView.f<com.google.android.material.datepicker.G.a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.material.datepicker.j<?> f54632d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends androidx.recyclerview.widget.RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final android.widget.TextView f54633u;

        public a(android.widget.TextView r1) {
                r0 = this;
                r0.<init>(r1)
                r0.f54633u = r1
                return
        }
    }

    public G(com.google.android.material.datepicker.j<?> r1) {
            r0 = this;
            r0.<init>()
            r0.f54632d = r1
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
            r0 = this;
            com.google.android.material.datepicker.j<?> r0 = r0.f54632d
            com.google.android.material.datepicker.a r0 = r0.f54671d
            int r0 = r0.f54641f
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(androidx.recyclerview.widget.RecyclerView.D r8, int r9) {
            r7 = this;
            com.google.android.material.datepicker.G$a r8 = (com.google.android.material.datepicker.G.a) r8
            com.google.android.material.datepicker.j<?> r0 = r7.f54632d
            com.google.android.material.datepicker.a r1 = r0.f54671d
            com.google.android.material.datepicker.v r1 = r1.f54636a
            int r1 = r1.f54734c
            int r1 = r1 + r9
            java.util.Locale r9 = java.util.Locale.getDefault()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "%d"
            java.lang.String r9 = java.lang.String.format(r9, r3, r2)
            android.widget.TextView r8 = r8.f54633u
            r8.setText(r9)
            android.content.Context r9 = r8.getContext()
            java.util.Calendar r2 = com.google.android.material.datepicker.E.d()
            r3 = 1
            int r2 = r2.get(r3)
            if (r2 != r1) goto L45
            r2 = 2132019019(0x7f14074b, float:1.9676361E38)
            java.lang.String r9 = r9.getString(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r9 = java.lang.String.format(r9, r2)
            goto L58
        L45:
            r2 = 2132019020(0x7f14074c, float:1.9676363E38)
            java.lang.String r9 = r9.getString(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r9 = java.lang.String.format(r9, r2)
        L58:
            r8.setContentDescription(r9)
            com.google.android.material.datepicker.c r9 = r0.f54675h
            java.util.Calendar r2 = com.google.android.material.datepicker.E.d()
            int r4 = r2.get(r3)
            if (r4 != r1) goto L6a
            com.google.android.material.datepicker.b r4 = r9.f54657f
            goto L6c
        L6a:
            com.google.android.material.datepicker.b r4 = r9.f54655d
        L6c:
            com.google.android.material.datepicker.d<S> r0 = r0.f54670c
            java.util.Collection r0 = r0.V()
            java.util.Iterator r0 = r0.iterator()
        L76:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L92
            java.lang.Object r5 = r0.next()
            java.lang.Long r5 = (java.lang.Long) r5
            long r5 = r5.longValue()
            r2.setTimeInMillis(r5)
            int r5 = r2.get(r3)
            if (r5 != r1) goto L76
            com.google.android.material.datepicker.b r4 = r9.f54656e
            goto L76
        L92:
            r4.b(r8)
            com.google.android.material.datepicker.F r9 = new com.google.android.material.datepicker.F
            r9.<init>(r7, r1)
            r8.setOnClickListener(r9)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final androidx.recyclerview.widget.RecyclerView.D n(android.view.ViewGroup r2, int r3) {
            r1 = this;
            android.content.Context r1 = r2.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
            r3 = 2131559527(0x7f0d0467, float:1.87444E38)
            r0 = 0
            android.view.View r1 = r1.inflate(r3, r2, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            com.google.android.material.datepicker.G$a r2 = new com.google.android.material.datepicker.G$a
            r2.<init>(r1)
            return r2
    }
}
