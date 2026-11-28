package Bf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends Bf.o {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.view.ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Bf.q f1422a;

        public a(Bf.q r1) {
                r0 = this;
                r0.f1422a = r1
                r0.<init>()
                return
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(android.view.View r1, android.graphics.Outline r2) {
                r0 = this;
                Bf.q r0 = r0.f1422a
                android.graphics.Path r1 = r0.f1418e
                boolean r1 = r1.isEmpty()
                if (r1 != 0) goto Lf
                android.graphics.Path r0 = r0.f1418e
                r2.setPath(r0)
            Lf:
                return
        }
    }

    public q(com.google.android.material.navigation.NavigationView r1) {
            r0 = this;
            r0.<init>()
            r0.d(r1)
            return
    }

    private void d(android.view.View r2) {
            r1 = this;
            Bf.q$a r0 = new Bf.q$a
            r0.<init>(r1)
            r2.setOutlineProvider(r0)
            return
    }

    @Override // Bf.o
    public final void a(com.google.android.material.navigation.NavigationView r2) {
            r1 = this;
            boolean r0 = r1.f1414a
            r0 = r0 ^ 1
            r2.setClipToOutline(r0)
            boolean r1 = r1.f1414a
            if (r1 == 0) goto Lf
            r2.invalidate()
            return
        Lf:
            r2.invalidateOutline()
            return
    }

    @Override // Bf.o
    public final boolean b() {
            r0 = this;
            boolean r0 = r0.f1414a
            return r0
    }
}
