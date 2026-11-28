package I;

import C3.C1004w;
import J3.InterfaceC1328b;
import android.view.View;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.storeapi.model.BagConfig;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.WeakHashMap;
import p506z0.C6967e1;
import p506z0.C6994q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B0 implements Dh.e, C1004w.a, Dh.g, rf.A.b, BufferSizeAdaptationBuilder.DynamicFormatFilter, com.airbnb.epoxy.g0, v5.p.e {
    public static Object c(BagConfig bagConfig, String str, Boolean bool) {
        return new BagConfig.BagValueReader(bagConfig, str, bool).value();
    }

    public static C6967e1 f(p108ei.e eVar, C6994q c6994q) {
        C6967e1 c6967e1 = new C6967e1(eVar);
        c6994q.t(c6967e1);
        return c6967e1;
    }

    public static void g(int i10, H0.h hVar, C6994q c6994q, boolean z10) {
        hVar.invoke(c6994q, Integer.valueOf(i10));
        c6994q.Y(z10);
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Throwable it = (Throwable) obj;
        kotlin.jvm.internal.l.g(it, "it");
        FirebaseCrashlytics.getInstance().recordException(it);
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        com.apple.android.music.common.N.b bVar = (com.apple.android.music.common.N.b) obj;
        com.apple.android.music.common.O o10 = bVar.f40566a;
        boolean z10 = bVar.f40569d;
        CollectionItemView collectionItemView = o10.f40600d;
        ArtworkVariantType artworkVariantType = o10.f40599c;
        if (z10) {
            collectionItemView.setImageUrl(bVar.f40568c, artworkVariantType);
        }
        if (bVar.f40571f) {
            collectionItemView.setImageUrlCacheKey(bVar.f40570e, artworkVariantType);
        }
        return o10;
    }

    @Override // rf.A.b
    public p468x2.V b(View view, p468x2.V v9, rf.A.c cVar) {
        boolean z10 = view.getResources().getBoolean(R.bool.isrtl);
        int iB = v9.b();
        int iC = v9.c();
        int i10 = cVar.f74951a + (z10 ? iC : iB);
        cVar.f74951a = i10;
        int i11 = cVar.f74953c;
        if (!z10) {
            iB = iC;
        }
        int i12 = i11 + iB;
        cVar.f74953c = i12;
        int i13 = cVar.f74954d;
        WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
        view.setPaddingRelative(i10, cVar.f74952b, i12, i13);
        return v9;
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        PlaylistPageController.addHeaderModel$lambda$53$lambda$52((com.apple.android.music.K) abstractC3245w, (AbstractC3235l.a) obj);
    }

    @Override // v5.p.e
    public void e(v5.p.d dVar, p433v5.p pVar) {
        dVar.c(pVar);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    @Override // com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.DynamicFormatFilter
    public boolean isFormatAllowed(Format format, int i10, boolean z10) {
        return BufferSizeAdaptationBuilder.DynamicFormatFilter.lambda$static$0(format, i10, z10);
    }
}
