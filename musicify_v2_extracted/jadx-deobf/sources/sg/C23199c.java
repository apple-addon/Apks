package sg;

import android.util.Log;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import p196J4.C2638U;
import p331Pg.InterfaceC4661a;
import p331Pg.InterfaceC4662b;
import p978yg.AbstractC25403F;
import p978yg.C25399B;
import pg.C21658t;

/* JADX INFO: renamed from: sg.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23199c implements InterfaceC23197a {

    /* JADX INFO: renamed from: c */
    public static final a f77425c = new a();

    /* JADX INFO: renamed from: a */
    public final InterfaceC4661a<InterfaceC23197a> f77426a;

    /* JADX INFO: renamed from: b */
    public final AtomicReference<InterfaceC23197a> f77427b = new AtomicReference<>(null);

    /* JADX INFO: renamed from: sg.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC23201e {
        @Override // sg.InterfaceC23201e
        /* JADX INFO: renamed from: a */
        public final File mo2465a() {
            return null;
        }

        @Override // sg.InterfaceC23201e
        /* JADX INFO: renamed from: b */
        public final AbstractC25403F.a mo2466b() {
            return null;
        }

        @Override // sg.InterfaceC23201e
        /* JADX INFO: renamed from: c */
        public final File mo2467c() {
            return null;
        }

        @Override // sg.InterfaceC23201e
        /* JADX INFO: renamed from: d */
        public final File mo2468d() {
            return null;
        }

        @Override // sg.InterfaceC23201e
        /* JADX INFO: renamed from: e */
        public final File mo2469e() {
            return null;
        }

        @Override // sg.InterfaceC23201e
        /* JADX INFO: renamed from: f */
        public final File mo2470f() {
            return null;
        }

        @Override // sg.InterfaceC23201e
        /* JADX INFO: renamed from: g */
        public final File mo2471g() {
            return null;
        }
    }

    public C23199c(InterfaceC4661a<InterfaceC23197a> interfaceC4661a) {
        this.f77426a = interfaceC4661a;
        ((C21658t) interfaceC4661a).m28316a(new C2638U(this));
    }

    @Override // sg.InterfaceC23197a
    /* JADX INFO: renamed from: a */
    public final InterfaceC23201e mo2461a(String str) {
        InterfaceC23197a interfaceC23197a = this.f77427b.get();
        return interfaceC23197a == null ? f77425c : interfaceC23197a.mo2461a(str);
    }

    @Override // sg.InterfaceC23197a
    /* JADX INFO: renamed from: b */
    public final boolean mo2462b() {
        InterfaceC23197a interfaceC23197a = this.f77427b.get();
        return interfaceC23197a != null && interfaceC23197a.mo2462b();
    }

    @Override // sg.InterfaceC23197a
    /* JADX INFO: renamed from: c */
    public final void mo2463c(final String str, final long j10, final C25399B c25399b) {
        Log.isLoggable("FirebaseCrashlytics", 2);
        ((C21658t) this.f77426a).m28316a(new InterfaceC4661a.a() { // from class: sg.b
            @Override // p331Pg.InterfaceC4661a.a
            /* JADX INFO: renamed from: d */
            public final void mo2679d(InterfaceC4662b interfaceC4662b) {
                ((InterfaceC23197a) interfaceC4662b.get()).mo2463c(str, j10, c25399b);
            }
        });
    }

    @Override // sg.InterfaceC23197a
    /* JADX INFO: renamed from: d */
    public final boolean mo2464d(String str) {
        InterfaceC23197a interfaceC23197a = this.f77427b.get();
        return interfaceC23197a != null && interfaceC23197a.mo2464d(str);
    }
}
