package J3;

import C3.C1004w;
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
import p468x2.InterfaceC6773q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements C1004w.a, InterfaceC6773q, Dh.e, ExtractorsFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7867a;

    public /* synthetic */ F(int i10) {
        this.f7867a = i10;
    }

    public static int a(int i10, int i11, int i12, int i13) {
        return ((i10 * i11) / i12) + i13;
    }

    public static long b() {
        return D1.v.e().a().dsid();
    }

    public static String c(int i10, int i11, String str) {
        return str.substring(i11, str.length() - i10);
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Objects.toString((Throwable) obj);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo2createExtractors() {
        return Mp3Extractor.lambda$static$0();
    }

    @Override // p468x2.InterfaceC6773q
    public p468x2.V f(View v9, p468x2.V v10) {
        switch (this.f7867a) {
            case 3:
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                kotlin.jvm.internal.l.g(v9, "v");
                p272n2.b bVarG = v10.f82818a.g(519);
                kotlin.jvm.internal.l.f(bVarG, "getInsets(...)");
                v9.setPadding(bVarG.f65670a, 0, bVarG.f65672c, 0);
                break;
            default:
                int i10 = Search2ResultsPagerFragment.f48920u0;
                kotlin.jvm.internal.l.g(v9, "v");
                if (!v9.getResources().getBoolean(R.bool.draws_under_system_bars)) {
                    p468x2.E.g(v9, v10);
                } else {
                    p272n2.b bVarH = v10.f82818a.h(519);
                    kotlin.jvm.internal.l.f(bVarH, "getInsetsIgnoringVisibility(...)");
                    x2.V.b cVar = Build.VERSION.SDK_INT >= 34 ? new x2.V.c() : new x2.V.b();
                    cVar.h(519, p272n2.b.a(bVarH.f65670a, bVarH.f65671b, bVarH.f65672c, 0));
                    p468x2.V vB = cVar.b();
                    kotlin.jvm.internal.l.f(vB, "build(...)");
                    p468x2.E.g(v9, vB);
                }
                break;
        }
        return v10;
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    public /* synthetic */ F(InterfaceC1328b.a aVar, int i10, long j10, long j11) {
        this.f7867a = 0;
    }
}
