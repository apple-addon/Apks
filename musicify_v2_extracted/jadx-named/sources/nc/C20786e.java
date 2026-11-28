package nc;

import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import bi.C10080s;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.settings2.model.AbstractC15100b;
import com.apple.android.music.widget.WidgetConfigViewModel;
import com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import mc.AbstractC20644s;
import p135G5.C1548d;
import p295O1.C4303q;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;
import sc.C23162c;
import sc.C23170k;

/* JADX INFO: renamed from: nc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lnc/e;", "Lmc/s;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C20786e extends AbstractC20644s {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f67476c = 0;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f67477b = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ChartsWidgetConfigViewModel.class), new a(), new b(), new c());

    /* JADX INFO: renamed from: nc.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return C20786e.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: nc.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return C20786e.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: nc.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = C20786e.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // mc.AbstractC20644s
    /* JADX INFO: renamed from: g1 */
    public final void mo27209g1(InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(934041693);
        interfaceC25604n.mo31810P(2101052483);
        String previewTitle = m27369k1().getPreviewTitle();
        if (previewTitle.length() == 0) {
            Integer previewTitleRes = m27369k1().getPreviewTitleRes();
            interfaceC25604n.mo31810P(2101054106);
            previewTitle = previewTitleRes == null ? null : C4303q.m6520s(interfaceC25604n, previewTitleRes.intValue());
            interfaceC25604n.mo31804J();
            if (previewTitle == null) {
                previewTitle = "";
            }
        }
        String str = previewTitle;
        interfaceC25604n.mo31804J();
        List<C23170k> previewItems = m27369k1().getPreviewItems();
        Integer previewErrorReason = m27369k1().getPreviewErrorReason();
        interfaceC25604n.mo31810P(2101058842);
        String strM6520s = previewErrorReason != null ? C4303q.m6520s(interfaceC25604n, previewErrorReason.intValue()) : null;
        interfaceC25604n.mo31804J();
        C23162c.m29472a(0, null, str, strM6520s, previewItems, interfaceC25604n);
        interfaceC25604n.mo31804J();
    }

    @Override // mc.AbstractC20644s
    /* JADX INFO: renamed from: h1 */
    public final ArrayList mo27210h1(InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(2116806793);
        ArrayList arrayList = new ArrayList();
        String strM6520s = C4303q.m6520s(interfaceC25604n, R.string.appwidget_config_charts_title);
        String dataSourceTitle = m27369k1().getDataSourceTitle();
        interfaceC25604n.mo31810P(1440762866);
        boolean zMo31797C = interfaceC25604n.mo31797C(this);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C1548d(this, 10);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        arrayList.add(new AbstractC15100b.b.C26191b(strM6520s, dataSourceTitle, false, null, null, (InterfaceC21222a) objMo31795A, C13449BR.sharedPlaylist));
        C10080s.m14400D(m27212j1(interfaceC25604n), arrayList);
        interfaceC25604n.mo31804J();
        return arrayList;
    }

    @Override // mc.AbstractC20644s
    /* JADX INFO: renamed from: i1 */
    public final WidgetConfigViewModel mo27211i1() {
        return m27369k1();
    }

    /* JADX INFO: renamed from: k1 */
    public final ChartsWidgetConfigViewModel m27369k1() {
        return (ChartsWidgetConfigViewModel) this.f67477b.getValue();
    }
}
