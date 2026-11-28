package H1;

import p506z0.C0;
import p506z0.D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public D1<Boolean> f5998a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.emoji2.text.c.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C0 f5999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ i f6000b;

        public a(C0 c10, i iVar) {
            this.f5999a = c10;
            this.f6000b = iVar;
        }

        @Override // androidx.emoji2.text.c.e
        public final void a() {
            this.f6000b.f5998a = l.f6003a;
        }

        @Override // androidx.emoji2.text.c.e
        public final void b() {
            this.f5999a.setValue(Boolean.TRUE);
            this.f6000b.f5998a = new m(true);
        }
    }

    public final D1<Boolean> a() {
        androidx.emoji2.text.c cVarA = androidx.emoji2.text.c.a();
        if (cVarA.c() == 1) {
            return new m(true);
        }
        C0 c0H = C4.f.h(Boolean.FALSE);
        cVarA.h(new a(c0H, this));
        return c0H;
    }
}
