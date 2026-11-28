package E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p020ai.InterfaceC2824d
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.View f3154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f3155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p468x2.C6777v f3156c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<android.view.inputmethod.InputMethodManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ E1.r f3157a;

        public a(E1.r r1) {
                r0 = this;
                r0.f3157a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final android.view.inputmethod.InputMethodManager invoke() {
                r1 = this;
                E1.r r1 = r1.f3157a
                android.view.View r1 = r1.f3154a
                android.content.Context r1 = r1.getContext()
                java.lang.String r0 = "input_method"
                java.lang.Object r1 = r1.getSystemService(r0)
                java.lang.String r0 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"
                kotlin.jvm.internal.l.e(r1, r0)
                android.view.inputmethod.InputMethodManager r1 = (android.view.inputmethod.InputMethodManager) r1
                return r1
        }
    }

    public r(android.view.View r3) {
            r2 = this;
            r2.<init>()
            r2.f3154a = r3
            ai.m r0 = p020ai.m.NONE
            E1.r$a r1 = new E1.r$a
            r1.<init>(r2)
            ai.k r0 = p020ai.l.a(r0, r1)
            r2.f3155b = r0
            x2.v r0 = new x2.v
            r0.<init>(r3)
            r2.f3156c = r0
            return
    }

    public final void a(int r8, int r9, int r10, int r11) {
            r7 = this;
            java.lang.Object r0 = r7.f3155b
            java.lang.Object r0 = r0.getValue()
            r1 = r0
            android.view.inputmethod.InputMethodManager r1 = (android.view.inputmethod.InputMethodManager) r1
            android.view.View r2 = r7.f3154a
            r3 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r1.updateSelection(r2, r3, r4, r5, r6)
            return
    }
}
