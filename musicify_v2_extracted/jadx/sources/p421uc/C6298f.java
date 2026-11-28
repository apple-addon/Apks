package p421uc;

import O1.q;
import androidx.fragment.app.a0;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.R;
import com.apple.android.music.widget.WidgetConfigViewModel;
import com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p263mc.AbstractC5499s;
import p383sc.k;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: uc.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Luc/f;", "Lmc/s;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C6298f extends AbstractC5499s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f76601b = a0.a(this, G.f62970a.b(RecentlyPlayedWidgetConfigViewModel.class), new a(), new b(), new c());

    /* JADX INFO: renamed from: uc.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.a<f0> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return C6298f.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: uc.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements p308oi.a<p374s3.a> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return C6298f.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: uc.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<e0.c> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = C6298f.this.requireActivity().getDefaultViewModelProviderFactory();
            l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // p263mc.AbstractC5499s
    public final void g1(InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(-491302805);
        String previewHeaderTitle = k1().getPreviewHeaderTitle();
        String previewHeaderSubtitle = k1().getPreviewHeaderSubtitle();
        String previewHeaderArtworkUrl = k1().getPreviewHeaderArtworkUrl();
        int previewHeaderPlaceholderRes = k1().getPreviewHeaderPlaceholderRes();
        List<k> previewListItems = k1().getPreviewListItems();
        String strS = q.s(interfaceC6988n, R.string.appwidget_recently_played_title);
        Integer previewErrorReason = k1().getPreviewErrorReason();
        interfaceC6988n.P(1367752762);
        String strS2 = previewErrorReason == null ? null : q.s(interfaceC6988n, previewErrorReason.intValue());
        interfaceC6988n.J();
        p383sc.n.a(null, previewHeaderTitle, previewHeaderSubtitle, previewHeaderArtworkUrl, previewListItems, strS, previewHeaderPlaceholderRes, strS2, interfaceC6988n, 0);
        interfaceC6988n.J();
    }

    @Override // p263mc.AbstractC5499s
    public final WidgetConfigViewModel i1() {
        return k1();
    }

    public final RecentlyPlayedWidgetConfigViewModel k1() {
        return (RecentlyPlayedWidgetConfigViewModel) this.f76601b.getValue();
    }
}
