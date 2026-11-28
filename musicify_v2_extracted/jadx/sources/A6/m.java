package A6;

import C3.C1004w;
import C3.InterfaceC0997o;
import J3.InterfaceC1328b;
import J4.n4;
import android.view.View;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.g0;
import com.airbnb.epoxy.i0;
import com.apple.android.music.C3608i1;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.flv.FlvExtractor;
import p468x2.E;
import p468x2.InterfaceC6773q;
import p468x2.V;
import p509z3.N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements C1004w.a, InterfaceC0997o, Tf.e, i0, InterfaceC6773q, ExtractorsFactory, g0 {
    public static Mh.h a(String str) {
        return p522zh.m.e(new b(str));
    }

    public static StringBuilder b(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        sb2.append(str5);
        return sb2;
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        ((n4) obj).stop();
    }

    @Override // Tf.e
    public Object apply(Object obj) {
        return Integer.valueOf(((N) obj).f86552c);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo2createExtractors() {
        return FlvExtractor.lambda$static$0();
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        AlbumPageController.buildModelsInternal$lambda$95$lambda$94$lambda$93((C3608i1) abstractC3245w, (AbstractC3235l.a) obj);
    }

    @Override // p468x2.InterfaceC6773q
    public V f(View v9, V v10) {
        kotlin.jvm.internal.l.g(v9, "v");
        E.g(v9, v10);
        return v10;
    }

    @Override // com.airbnb.epoxy.i0
    public void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
