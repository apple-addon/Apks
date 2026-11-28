package p039bf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.google.android.material.floatingactionbutton.FloatingActionButton.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.bottomappbar.BottomAppBar f36105b;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends com.google.android.material.floatingactionbutton.FloatingActionButton.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p039bf.b f36106a;

        public a(p039bf.b r1) {
                r0 = this;
                r0.<init>()
                r0.f36106a = r1
                return
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
        public final void b() {
                r0 = this;
                bf.b r0 = r0.f36106a
                com.google.android.material.bottomappbar.BottomAppBar r0 = r0.f36105b
                int r0 = com.google.android.material.bottomappbar.BottomAppBar.f54330W0
                return
        }
    }

    public b(com.google.android.material.bottomappbar.BottomAppBar r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f36105b = r1
            r0.f36104a = r2
            return
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
    public final void a(com.google.android.material.floatingactionbutton.FloatingActionButton r3) {
            r2 = this;
            int r0 = com.google.android.material.bottomappbar.BottomAppBar.f54330W0
            com.google.android.material.bottomappbar.BottomAppBar r0 = r2.f36105b
            int r1 = r2.f36104a
            float r0 = r0.F(r1)
            r3.setTranslationX(r0)
            bf.b$a r0 = new bf.b$a
            r0.<init>(r2)
            r2 = 1
            r3.m(r0, r2)
            return
    }
}
