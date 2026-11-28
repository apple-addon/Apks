package p006A6;

import android.view.View;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.C12445i1;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.flv.FlvExtractor;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p1000zh.AbstractC25927m;
import p195J3.InterfaceC2489b;
import p196J4.C2751n4;
import p270Mh.C3754h;
import p413Tf.InterfaceC6463e;
import p943x2.C24861E;
import p943x2.C24877V;
import p943x2.InterfaceC24895q;
import p987z3.C25713N;

/* JADX INFO: renamed from: A6.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0087m implements C0549w.a, InterfaceC0540o, InterfaceC6463e, InterfaceC10427i0, InterfaceC24895q, ExtractorsFactory, InterfaceC10423g0 {
    /* JADX INFO: renamed from: a */
    public static C3754h m225a(String str) {
        return AbstractC25927m.m32286e(new C0076b(str));
    }

    /* JADX INFO: renamed from: b */
    public static StringBuilder m226b(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        sb2.append(str5);
        return sb2;
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        ((C2751n4) obj).stop();
    }

    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        return Integer.valueOf(((C25713N) obj).f88474c);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo32310createExtractors() {
        return FlvExtractor.lambda$static$0();
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        AlbumPageController.buildModelsInternal$lambda$95$lambda$94$lambda$93((C12445i1) abstractC10469w, (AbstractC10432l.a) obj);
    }

    @Override // p943x2.InterfaceC24895q
    /* JADX INFO: renamed from: f */
    public C24877V mo223f(View v9, C24877V c24877v) {
        C19981l.m26525g(v9, "v");
        C24861E.m30922g(v9, c24877v);
        return c24877v;
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
