package vc;

import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import bi.C10080s;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.settings2.model.AbstractC15100b;
import com.apple.android.music.widget.WidgetConfigViewModel;
import com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import mc.AbstractC20644s;
import p295O1.C4303q;
import p485X8.C7744t;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;
import sc.C23170k;
import sc.C23175p;

/* JADX INFO: renamed from: vc.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lvc/h;", "Lmc/s;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C23729h extends AbstractC20644s {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f79383c = 0;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f79384b = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(RecommendationsWidgetConfigViewModel.class), new a(), new b(), new c());

    /* JADX INFO: renamed from: vc.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return C23729h.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: vc.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return C23729h.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: vc.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = C23729h.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // mc.AbstractC20644s
    /* JADX INFO: renamed from: g1 */
    public final void mo27209g1(InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(-1978929890);
        interfaceC25604n.mo31810P(1028336139);
        String previewTitle = m30078k1().getPreviewTitle();
        if (previewTitle.length() == 0) {
            Integer previewTitleRes = m30078k1().getPreviewTitleRes();
            interfaceC25604n.mo31810P(1028337762);
            previewTitle = previewTitleRes == null ? null : C4303q.m6520s(interfaceC25604n, previewTitleRes.intValue());
            interfaceC25604n.mo31804J();
            if (previewTitle == null) {
                previewTitle = "";
            }
        }
        String str = previewTitle;
        interfaceC25604n.mo31804J();
        List<C23170k> previewItems = m30078k1().getPreviewItems();
        Integer previewErrorReason = m30078k1().getPreviewErrorReason();
        interfaceC25604n.mo31810P(1028342498);
        String strM6520s = previewErrorReason != null ? C4303q.m6520s(interfaceC25604n, previewErrorReason.intValue()) : null;
        interfaceC25604n.mo31804J();
        C23175p.m29476a(0, null, str, strM6520s, previewItems, interfaceC25604n);
        interfaceC25604n.mo31804J();
    }

    @Override // mc.AbstractC20644s
    /* JADX INFO: renamed from: h1 */
    public final ArrayList mo27210h1(InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(608149874);
        ArrayList arrayList = new ArrayList();
        interfaceC25604n.mo31810P(-1748803870);
        if (!m30078k1().getDataSourceOptions().isEmpty()) {
            String strM6520s = C4303q.m6520s(interfaceC25604n, R.string.appwidget_config_recommendations_title);
            String dataSourceTitle = m30078k1().getDataSourceTitle();
            interfaceC25604n.mo31810P(-1748794006);
            boolean zMo31797C = interfaceC25604n.mo31797C(this);
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C7744t(this, 6);
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            arrayList.add(new AbstractC15100b.b.C26191b(strM6520s, dataSourceTitle, false, null, null, (InterfaceC21222a) objMo31795A, C13449BR.sharedPlaylist));
        }
        interfaceC25604n.mo31804J();
        C10080s.m14400D(m27212j1(interfaceC25604n), arrayList);
        interfaceC25604n.mo31804J();
        return arrayList;
    }

    @Override // mc.AbstractC20644s
    /* JADX INFO: renamed from: i1 */
    public final WidgetConfigViewModel mo27211i1() {
        return m30078k1();
    }

    /* JADX INFO: renamed from: k1 */
    public final RecommendationsWidgetConfigViewModel m30078k1() {
        return (RecommendationsWidgetConfigViewModel) this.f79384b.getValue();
    }
}
