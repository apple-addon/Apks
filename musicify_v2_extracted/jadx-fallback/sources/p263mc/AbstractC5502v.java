package p263mc;

/* JADX INFO: renamed from: mc.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lmc/v;", "Landroidx/fragment/app/o;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC5502v extends androidx.fragment.app.ComponentCallbacksC2867o {

    /* JADX INFO: renamed from: mc.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p263mc.AbstractC5502v f65421a;

        public a(p263mc.AbstractC5502v r1) {
                r0 = this;
                r0.<init>()
                r0.f65421a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r4 = r4 & 3
                r0 = 2
                if (r4 != r0) goto L18
                boolean r4 = r3.j()
                if (r4 != 0) goto L14
                goto L18
            L14:
                r3.I()
                goto L2d
            L18:
                mc.u r4 = new mc.u
                mc.v r2 = r2.f65421a
                r4.<init>(r2)
                r2 = 355039395(0x152978a3, float:3.4224444E-26)
                r0 = 1
                H0.h r2 = H0.i.c(r2, r0, r4, r3)
                r4 = 48
                r1 = 0
                p036bc.e.b(r1, r2, r3, r4, r0)
            L2d:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public AbstractC5502v() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract void PageContent(p506z0.InterfaceC6988n r1, int r2);

    public final void d1() {
            r1 = this;
            boolean r0 = r1.isAdded()
            if (r0 != 0) goto L7
            goto L11
        L7:
            androidx.fragment.app.G r0 = r1.getParentFragmentManager()
            boolean r0 = r0.Q()
            if (r0 == 0) goto L12
        L11:
            return
        L12:
            androidx.fragment.app.G r1 = r1.getParentFragmentManager()
            r1.T()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r4 = "inflater"
            kotlin.jvm.internal.l.g(r3, r4)
            androidx.compose.ui.platform.ComposeView r3 = new androidx.compose.ui.platform.ComposeView
            android.content.Context r4 = r2.requireContext()
            java.lang.String r5 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            r5 = 0
            r0 = 0
            r1 = 6
            r3.<init>(r4, r5, r1, r0)
            p1.i1$c r4 = p1.i1.c.f67935a
            r3.setViewCompositionStrategy(r4)
            mc.v$a r4 = new mc.v$a
            r4.<init>(r2)
            H0.h r2 = new H0.h
            r5 = 82197777(0x4e63d11, float:5.412882E-36)
            r0 = 1
            r2.<init>(r5, r4, r0)
            r3.setContent(r2)
            return r3
    }
}
