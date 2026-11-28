package p170I;

import android.view.View;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.apple.android.music.C10574K;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.C11557O;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.storeapi.model.BagConfig;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.WeakHashMap;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p151H0.C1852h;
import p195J3.InterfaceC2489b;
import p625ei.InterfaceC18310e;
import p855rf.C22957A;
import p910v5.AbstractC23659p;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;
import p984z0.C25579e1;
import p984z0.C25613q;

/* JADX INFO: renamed from: I.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2044B0 implements InterfaceC0873e, C0549w.a, InterfaceC0875g, C22957A.b, BufferSizeAdaptationBuilder.DynamicFormatFilter, InterfaceC10423g0, AbstractC23659p.e {
    /* JADX INFO: renamed from: c */
    public static Object m3391c(BagConfig bagConfig, String str, Boolean bool) {
        return new BagConfig.BagValueReader(bagConfig, str, bool).value();
    }

    /* JADX INFO: renamed from: f */
    public static C25579e1 m3392f(InterfaceC18310e interfaceC18310e, C25613q c25613q) {
        C25579e1 c25579e1 = new C25579e1(interfaceC18310e);
        c25613q.mo31830t(c25579e1);
        return c25579e1;
    }

    /* JADX INFO: renamed from: g */
    public static void m3393g(int i10, C1852h c1852h, C25613q c25613q, boolean z10) {
        c1852h.invoke(c25613q, Integer.valueOf(i10));
        c25613q.m31917Y(z10);
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Throwable it = (Throwable) obj;
        C19981l.m26525g(it, "it");
        FirebaseCrashlytics.getInstance().recordException(it);
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        EnumC11551N.b bVar = (EnumC11551N.b) obj;
        C11557O c11557o = bVar.f41752a;
        boolean z10 = bVar.f41755d;
        CollectionItemView collectionItemView = c11557o.f41786d;
        ArtworkVariantType artworkVariantType = c11557o.f41785c;
        if (z10) {
            collectionItemView.setImageUrl(bVar.f41754c, artworkVariantType);
        }
        if (bVar.f41757f) {
            collectionItemView.setImageUrlCacheKey(bVar.f41756e, artworkVariantType);
        }
        return c11557o;
    }

    @Override // p855rf.C22957A.b
    /* JADX INFO: renamed from: b */
    public C24877V mo224b(View view, C24877V c24877v, C22957A.c cVar) {
        boolean z10 = view.getResources().getBoolean(R.bool.isrtl);
        int iM30980b = c24877v.m30980b();
        int iM30981c = c24877v.m30981c();
        int i10 = cVar.f76673a + (z10 ? iM30981c : iM30980b);
        cVar.f76673a = i10;
        int i11 = cVar.f76675c;
        if (!z10) {
            iM30980b = iM30981c;
        }
        int i12 = i11 + iM30980b;
        cVar.f76675c = i12;
        int i13 = cVar.f76676d;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        view.setPaddingRelative(i10, cVar.f76674b, i12, i13);
        return c24877v;
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        PlaylistPageController.addHeaderModel$lambda$53$lambda$52((C10574K) abstractC10469w, (AbstractC10432l.a) obj);
    }

    @Override // p910v5.AbstractC23659p.e
    /* JADX INFO: renamed from: e */
    public void mo136e(AbstractC23659p.d dVar, AbstractC23659p abstractC23659p) {
        dVar.mo17451c(abstractC23659p);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    @Override // com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.DynamicFormatFilter
    public boolean isFormatAllowed(Format format, int i10, boolean z10) {
        return BufferSizeAdaptationBuilder.DynamicFormatFilter.lambda$static$0(format, i10, z10);
    }
}
