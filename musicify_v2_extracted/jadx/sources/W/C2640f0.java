package W;

import W.D0.a;
import android.os.Trace;
import java.util.ArrayList;
import kotlin.Unit;
import p020ai.InterfaceC2824d;

/* JADX INFO: renamed from: W.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2640f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G0 f24493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<? super A0, Unit> f24494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ad.c f24495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public D0 f24496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24499g;

    /* JADX INFO: renamed from: W.f0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements A0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f24500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f24501b = new ArrayList();

        public a(int i10) {
            this.f24500a = i10;
        }

        @Override // W.A0
        public final void a(int i10) {
            C2640f0 c2640f0 = C2640f0.this;
            D0 d10 = c2640f0.f24496d;
            if (d10 == null) {
                return;
            }
            ArrayList arrayList = this.f24501b;
            G0 g10 = d10.f24371c;
            arrayList.add(d10.new a(i10, c2640f0.f24495c, g10 instanceof I0 ? (I0) g10 : null, null));
        }

        @Override // W.A0
        public final int b() {
            return this.f24500a;
        }
    }

    /* JADX INFO: renamed from: W.f0$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void c();

        void cancel();
    }

    /* JADX INFO: renamed from: W.f0$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        long a(int i10);

        int b();
    }

    public C2640f0() {
        this.f24495c = new Ad.c(1);
        this.f24497e = -1;
        this.f24498f = -1;
    }

    public final b a(int i10, long j10, boolean z10, p308oi.l<? super c, Unit> lVar) {
        D0 d10 = this.f24496d;
        if (d10 == null) {
            return C2639f.f24492a;
        }
        G0 g10 = d10.f24371c;
        boolean z11 = g10 instanceof I0;
        D0.a aVar = d10.new a(i10, this.f24495c, z11 ? (I0) g10 : null, lVar);
        aVar.f24377e = new O1.a(j10);
        if (!z11) {
            g10.a(aVar);
        } else if (z10) {
            ((I0) g10).c(aVar);
        } else {
            ((I0) g10).b(aVar);
        }
        Trace.setCounter("compose:lazy:schedule_prefetch:index", i10);
        return aVar;
    }

    @InterfaceC2824d
    public C2640f0(G0 g10, p308oi.l<? super A0, Unit> lVar) {
        this();
        this.f24493a = g10;
        this.f24494b = lVar;
    }
}
