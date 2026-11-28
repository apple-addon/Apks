package p362rc;

import O1.q;
import androidx.fragment.app.a0;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.widget.WidgetConfigViewModel;
import com.apple.android.music.widget.pins.PinsWidgetConfigViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p263mc.AbstractC5499s;
import p383sc.g;
import p383sc.k;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lrc/e;", "Lmc/s;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e extends AbstractC5499s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f74914b = a0.a(this, G.f62970a.b(PinsWidgetConfigViewModel.class), new a(), new b(), new c());

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.a<f0> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return e.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements p308oi.a<p374s3.a> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return e.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<e0.c> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = e.this.requireActivity().getDefaultViewModelProviderFactory();
            l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // p263mc.AbstractC5499s
    public final void g1(InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(-1277205566);
        interfaceC6988n.P(934371427);
        d0 d0Var = this.f74914b;
        String previewTitle = ((PinsWidgetConfigViewModel) d0Var.getValue()).getPreviewTitle();
        if (previewTitle.length() == 0) {
            Integer previewTitleRes = ((PinsWidgetConfigViewModel) d0Var.getValue()).getPreviewTitleRes();
            interfaceC6988n.P(934373050);
            previewTitle = previewTitleRes == null ? null : q.s(interfaceC6988n, previewTitleRes.intValue());
            interfaceC6988n.J();
            if (previewTitle == null) {
                previewTitle = "";
            }
        }
        String str = previewTitle;
        interfaceC6988n.J();
        List<k> previewItems = ((PinsWidgetConfigViewModel) d0Var.getValue()).getPreviewItems();
        Integer previewErrorReason = ((PinsWidgetConfigViewModel) d0Var.getValue()).getPreviewErrorReason();
        interfaceC6988n.P(934377786);
        String strS = previewErrorReason != null ? q.s(interfaceC6988n, previewErrorReason.intValue()) : null;
        interfaceC6988n.J();
        g.a(0, null, str, strS, previewItems, interfaceC6988n);
        interfaceC6988n.J();
    }

    @Override // p263mc.AbstractC5499s
    public final WidgetConfigViewModel i1() {
        return (PinsWidgetConfigViewModel) this.f74914b.getValue();
    }
}
