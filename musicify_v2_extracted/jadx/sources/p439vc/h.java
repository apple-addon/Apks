package p439vc;

import O1.q;
import X8.C2735t;
import androidx.fragment.app.a0;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.widget.WidgetConfigViewModel;
import com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p042bi.s;
import p263mc.AbstractC5499s;
import p383sc.k;
import p383sc.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lvc/h;", "Lmc/s;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h extends AbstractC5499s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f77624c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f77625b = a0.a(this, G.f62970a.b(RecommendationsWidgetConfigViewModel.class), new a(), new b(), new c());

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.a<f0> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return h.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements p308oi.a<p374s3.a> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return h.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<e0.c> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = h.this.requireActivity().getDefaultViewModelProviderFactory();
            l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // p263mc.AbstractC5499s
    public final void g1(InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(-1978929890);
        interfaceC6988n.P(1028336139);
        String previewTitle = k1().getPreviewTitle();
        if (previewTitle.length() == 0) {
            Integer previewTitleRes = k1().getPreviewTitleRes();
            interfaceC6988n.P(1028337762);
            previewTitle = previewTitleRes == null ? null : q.s(interfaceC6988n, previewTitleRes.intValue());
            interfaceC6988n.J();
            if (previewTitle == null) {
                previewTitle = "";
            }
        }
        String str = previewTitle;
        interfaceC6988n.J();
        List<k> previewItems = k1().getPreviewItems();
        Integer previewErrorReason = k1().getPreviewErrorReason();
        interfaceC6988n.P(1028342498);
        String strS = previewErrorReason != null ? q.s(interfaceC6988n, previewErrorReason.intValue()) : null;
        interfaceC6988n.J();
        p.a(0, null, str, strS, previewItems, interfaceC6988n);
        interfaceC6988n.J();
    }

    @Override // p263mc.AbstractC5499s
    public final ArrayList h1(InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(608149874);
        ArrayList arrayList = new ArrayList();
        interfaceC6988n.P(-1748803870);
        if (!k1().getDataSourceOptions().isEmpty()) {
            String strS = q.s(interfaceC6988n, R.string.appwidget_config_recommendations_title);
            String dataSourceTitle = k1().getDataSourceTitle();
            interfaceC6988n.P(-1748794006);
            boolean zC = interfaceC6988n.C(this);
            Object objA = interfaceC6988n.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new C2735t(this, 6);
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            arrayList.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(strS, dataSourceTitle, false, null, null, (p308oi.a) objA, BR.sharedPlaylist));
        }
        interfaceC6988n.J();
        s.D(j1(interfaceC6988n), arrayList);
        interfaceC6988n.J();
        return arrayList;
    }

    @Override // p263mc.AbstractC5499s
    public final WidgetConfigViewModel i1() {
        return k1();
    }

    public final RecommendationsWidgetConfigViewModel k1() {
        return (RecommendationsWidgetConfigViewModel) this.f77625b.getValue();
    }
}
