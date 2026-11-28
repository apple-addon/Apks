package tc;

import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import com.apple.android.music.widget.WidgetConfigViewModel;
import com.apple.android.music.widget.radio.RadioWidgetConfigViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import mc.AbstractC20644s;
import p295O1.C4303q;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;
import sc.C23166g;
import sc.C23170k;

/* JADX INFO: renamed from: tc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Ltc/e;", "Lmc/s;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C23319e extends AbstractC20644s {

    /* JADX INFO: renamed from: b */
    public final C9163d0 f77976b = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(RadioWidgetConfigViewModel.class), new a(), new b(), new c());

    /* JADX INFO: renamed from: tc.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return C23319e.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: tc.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return C23319e.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: tc.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = C23319e.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // mc.AbstractC20644s
    /* JADX INFO: renamed from: g1 */
    public final void mo27209g1(InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(1887805693);
        interfaceC25604n.mo31810P(711340105);
        C9163d0 c9163d0 = this.f77976b;
        String previewTitle = ((RadioWidgetConfigViewModel) c9163d0.getValue()).getPreviewTitle();
        if (previewTitle.length() == 0) {
            Integer previewTitleRes = ((RadioWidgetConfigViewModel) c9163d0.getValue()).getPreviewTitleRes();
            interfaceC25604n.mo31810P(711341728);
            previewTitle = previewTitleRes == null ? null : C4303q.m6520s(interfaceC25604n, previewTitleRes.intValue());
            interfaceC25604n.mo31804J();
            if (previewTitle == null) {
                previewTitle = "";
            }
        }
        String str = previewTitle;
        interfaceC25604n.mo31804J();
        List<C23170k> previewItems = ((RadioWidgetConfigViewModel) c9163d0.getValue()).getPreviewItems();
        Integer previewErrorReason = ((RadioWidgetConfigViewModel) c9163d0.getValue()).getPreviewErrorReason();
        interfaceC25604n.mo31810P(711346464);
        String strM6520s = previewErrorReason != null ? C4303q.m6520s(interfaceC25604n, previewErrorReason.intValue()) : null;
        interfaceC25604n.mo31804J();
        C23166g.m29473a(0, null, str, strM6520s, previewItems, interfaceC25604n);
        interfaceC25604n.mo31804J();
    }

    @Override // mc.AbstractC20644s
    /* JADX INFO: renamed from: i1 */
    public final WidgetConfigViewModel mo27211i1() {
        return (RadioWidgetConfigViewModel) this.f77976b.getValue();
    }
}
