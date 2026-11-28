package p195J3;

import android.os.Build;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p067D1.C0767v;
import p083Dh.InterfaceC0873e;
import p771n2.C20728b;
import p943x2.C24861E;
import p943x2.C24877V;
import p943x2.InterfaceC24895q;

/* JADX INFO: renamed from: J3.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2454F implements C0549w.a, InterfaceC24895q, InterfaceC0873e, ExtractorsFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7956a;

    public /* synthetic */ C2454F(int i10) {
        this.f7956a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static int m3863a(int i10, int i11, int i12, int i13) {
        return ((i10 * i11) / i12) + i13;
    }

    /* JADX INFO: renamed from: b */
    public static long m3864b() {
        return C0767v.m1394e().m26791a().dsid();
    }

    /* JADX INFO: renamed from: c */
    public static String m3865c(int i10, int i11, String str) {
        return str.substring(i11, str.length() - i10);
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Objects.toString((Throwable) obj);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo32310createExtractors() {
        return Mp3Extractor.lambda$static$0();
    }

    @Override // p943x2.InterfaceC24895q
    /* JADX INFO: renamed from: f */
    public C24877V mo223f(View v9, C24877V c24877v) {
        switch (this.f7956a) {
            case 3:
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                C19981l.m26525g(v9, "v");
                C20728b c20728bMo30999g = c24877v.f84666a.mo30999g(519);
                C19981l.m26524f(c20728bMo30999g, "getInsets(...)");
                v9.setPadding(c20728bMo30999g.f67326a, 0, c20728bMo30999g.f67328c, 0);
                break;
            default:
                int i10 = Search2ResultsPagerFragment.f50285u0;
                C19981l.m26525g(v9, "v");
                if (!v9.getResources().getBoolean(R.bool.draws_under_system_bars)) {
                    C24861E.m30922g(v9, c24877v);
                } else {
                    C20728b c20728bMo31000h = c24877v.f84666a.mo31000h(519);
                    C19981l.m26524f(c20728bMo31000h, "getInsetsIgnoringVisibility(...)");
                    C24877V.b cVar = Build.VERSION.SDK_INT >= 34 ? new C24877V.c() : new C24877V.b();
                    cVar.mo30991h(519, C20728b.m27294a(c20728bMo31000h.f67326a, c20728bMo31000h.f67327b, c20728bMo31000h.f67328c, 0));
                    C24877V c24877vMo30985b = cVar.mo30985b();
                    C19981l.m26524f(c24877vMo30985b, "build(...)");
                    C24861E.m30922g(v9, c24877vMo30985b);
                }
                break;
        }
        return c24877v;
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    public /* synthetic */ C2454F(InterfaceC2489b.a aVar, int i10, long j10, long j11) {
        this.f7956a = 0;
    }
}
