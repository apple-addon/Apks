package com.google.android.material.datepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u<S> extends com.google.android.material.datepicker.A<S> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f54728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.material.datepicker.InterfaceC4846d<S> f54729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.material.datepicker.C4843a f54730d;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends com.google.android.material.datepicker.z<S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.datepicker.u f54731a;

        public a(com.google.android.material.datepicker.u r1) {
                r0 = this;
                r0.f54731a = r1
                r0.<init>()
                return
        }

        @Override // com.google.android.material.datepicker.z
        public final void a(S r2) {
                r1 = this;
                com.google.android.material.datepicker.u r1 = r1.f54731a
                java.util.LinkedHashSet<com.google.android.material.datepicker.z<S>> r1 = r1.f54628a
                java.util.Iterator r1 = r1.iterator()
            L8:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L18
                java.lang.Object r0 = r1.next()
                com.google.android.material.datepicker.z r0 = (com.google.android.material.datepicker.z) r0
                r0.a(r2)
                goto L8
            L18:
                return
        }
    }

    public u() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            if (r2 != 0) goto L9
            android.os.Bundle r2 = r1.getArguments()
        L9:
            java.lang.String r0 = "THEME_RES_ID_KEY"
            int r0 = r2.getInt(r0)
            r1.f54728b = r0
            java.lang.String r0 = "DATE_SELECTOR_KEY"
            android.os.Parcelable r0 = r2.getParcelable(r0)
            com.google.android.material.datepicker.d r0 = (com.google.android.material.datepicker.InterfaceC4846d) r0
            r1.f54729c = r0
            java.lang.String r0 = "CALENDAR_CONSTRAINTS_KEY"
            android.os.Parcelable r2 = r2.getParcelable(r0)
            com.google.android.material.datepicker.a r2 = (com.google.android.material.datepicker.C4843a) r2
            r1.f54730d = r2
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            android.view.ContextThemeWrapper r3 = new android.view.ContextThemeWrapper
            android.content.Context r4 = r1.getContext()
            int r0 = r1.f54728b
            r3.<init>(r4, r0)
            r2.cloneInContext(r3)
            com.google.android.material.datepicker.d<S> r2 = r1.f54729c
            com.google.android.material.datepicker.u$a r3 = new com.google.android.material.datepicker.u$a
            r3.<init>(r1)
            android.view.View r1 = r2.M()
            return r1
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            super.onSaveInstanceState(r3)
            java.lang.String r0 = "THEME_RES_ID_KEY"
            int r1 = r2.f54728b
            r3.putInt(r0, r1)
            java.lang.String r0 = "DATE_SELECTOR_KEY"
            com.google.android.material.datepicker.d<S> r1 = r2.f54729c
            r3.putParcelable(r0, r1)
            java.lang.String r0 = "CALENDAR_CONSTRAINTS_KEY"
            com.google.android.material.datepicker.a r2 = r2.f54730d
            r3.putParcelable(r0, r2)
            return
    }
}
