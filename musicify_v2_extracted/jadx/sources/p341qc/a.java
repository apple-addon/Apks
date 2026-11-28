package p341qc;

import androidx.fragment.app.a0;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.widget.WidgetConfigViewModel;
import com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p263mc.AbstractC5499s;
import p383sc.j;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lqc/a;", "Lmc/s;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a extends AbstractC5499s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f74160b = a0.a(this, G.f62970a.b(AppleMusicWidgetConfigViewModel.class), new C0814a(), new b(), new c());

    /* JADX INFO: renamed from: qc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0814a extends n implements p308oi.a<f0> {
        public C0814a() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return a.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements p308oi.a<p374s3.a> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return a.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<e0.c> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = a.this.requireActivity().getDefaultViewModelProviderFactory();
            l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // p263mc.AbstractC5499s
    public final void g1(InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(1038086926);
        d0 d0Var = this.f74160b;
        j.a(((AppleMusicWidgetConfigViewModel) d0Var.getValue()).getPreviewTitle(), ((AppleMusicWidgetConfigViewModel) d0Var.getValue()).getPreviewSubtitle(), ((AppleMusicWidgetConfigViewModel) d0Var.getValue()).getPreviewArtworkUrl(), null, interfaceC6988n, 0);
        interfaceC6988n.J();
    }

    @Override // p263mc.AbstractC5499s
    public final WidgetConfigViewModel i1() {
        return (AppleMusicWidgetConfigViewModel) this.f74160b.getValue();
    }
}
