package p012Ac;

import android.graphics.Bitmap;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.model.Link;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt;
import fk.C18540b0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import p298O4.C4348E;
import p558b0.C9625O1;
import p641fc.C18447d;
import p740l0.C20101t;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;
import p984z0.InterfaceC25617r0;

/* JADX INFO: renamed from: Ac.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0114a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f383a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f384b;

    public /* synthetic */ C0114a(Object obj, int i10) {
        this.f383a = i10;
        this.f384b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        boolean z10 = false;
        Object obj2 = this.f384b;
        switch (this.f383a) {
            case 0:
                return ((Pointer) obj2).position(((Long) obj).longValue());
            case 1:
                String key = (String) obj;
                C19981l.m26525g(key, "key");
                return Boolean.valueOf(!((C4348E) obj2).m6656b().contains(key));
            case 2:
                AbstractC20556y0.a layout = (AbstractC20556y0.a) obj;
                C19981l.m26525g(layout, "$this$layout");
                int i10 = 0;
                for (AbstractC20556y0 abstractC20556y0 : (ArrayList) obj2) {
                    layout.m27094h(abstractC20556y0, i10, 0, 0.0f);
                    i10 += abstractC20556y0.f66670a;
                }
                return Unit.f64582a;
            case 3:
                String id2 = ((Link) ((List) obj2).get(((Integer) obj).intValue())).getId();
                C19981l.m26524f(id2, "getId(...)");
                return id2;
            case 4:
                String newTitle = (String) obj;
                C19981l.m26525g(newTitle, "newTitle");
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                ((PlaylistEditFragment) obj2).m15517A1().setTitleToShow(newTitle);
                return Unit.f64582a;
            case 5:
                return MarketingItemPageContentsKt.handleMarketingItemPage$lambda$1((PageViewContents) obj2, (PageViewContents.DisplayPage) obj);
            case 6:
                ((C18447d) obj2).f59633k.setValue((Bitmap) obj);
                return Unit.f64582a;
            case 7:
                int iIntValue = ((Integer) obj).intValue();
                StringBuilder sb2 = new StringBuilder();
                C18540b0 c18540b0 = (C18540b0) obj2;
                sb2.append(c18540b0.f59851e[iIntValue]);
                sb2.append(": ");
                sb2.append(c18540b0.mo24200g(iIntValue).mo24201h());
                return sb2.toString();
            case 8:
                List list = (List) obj;
                C20101t c20101t = (C20101t) obj2;
                if (c20101t.f64993U.m14004d() != null) {
                    C9625O1 c9625o1M14004d = c20101t.f64993U.m14004d();
                    C19981l.m26522d(c9625o1M14004d);
                    list.add(c9625o1M14004d.f34860a);
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            default:
                InterfaceC20458A coordinates = (InterfaceC20458A) obj;
                C19981l.m26525g(coordinates, "coordinates");
                InterfaceC20458A interfaceC20458AMo26992E = coordinates.mo26992E();
                ((InterfaceC25617r0) obj2).mo31949f(C22829a.m29134b(Float.intBitsToFloat((int) ((interfaceC20458AMo26992E != null ? interfaceC20458AMo26992E.mo27002q(coordinates, 0L) : 0L) >> 32))));
                return Unit.f64582a;
        }
    }
}
