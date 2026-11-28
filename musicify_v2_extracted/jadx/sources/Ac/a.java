package Ac;

import O4.E;
import android.graphics.Bitmap;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.model.Link;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt;
import fk.C4958b0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import org.bytedeco.javacpp.Pointer;
import p024b0.O1;
import p123fc.d;
import p233l0.C5305t;
import p252m1.A;
import p252m1.y0;
import p308oi.l;
import p506z0.InterfaceC6996r0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f420b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f419a = i10;
        this.f420b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        boolean z10 = false;
        Object obj2 = this.f420b;
        switch (this.f419a) {
            case 0:
                return ((Pointer) obj2).position(((Long) obj).longValue());
            case 1:
                String key = (String) obj;
                kotlin.jvm.internal.l.g(key, "key");
                return Boolean.valueOf(!((E) obj2).b().contains(key));
            case 2:
                y0.a layout = (y0.a) obj;
                kotlin.jvm.internal.l.g(layout, "$this$layout");
                int i10 = 0;
                for (y0 y0Var : (ArrayList) obj2) {
                    layout.h(y0Var, i10, 0, 0.0f);
                    i10 += y0Var.f65019a;
                }
                return Unit.f62964a;
            case 3:
                String id2 = ((Link) ((List) obj2).get(((Integer) obj).intValue())).getId();
                kotlin.jvm.internal.l.f(id2, "getId(...)");
                return id2;
            case 4:
                String newTitle = (String) obj;
                kotlin.jvm.internal.l.g(newTitle, "newTitle");
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                ((PlaylistEditFragment) obj2).A1().setTitleToShow(newTitle);
                return Unit.f62964a;
            case 5:
                return MarketingItemPageContentsKt.handleMarketingItemPage$lambda$1((PageViewContents) obj2, (PageViewContents.DisplayPage) obj);
            case 6:
                ((d) obj2).f58088k.setValue((Bitmap) obj);
                return Unit.f62964a;
            case 7:
                int iIntValue = ((Integer) obj).intValue();
                StringBuilder sb2 = new StringBuilder();
                C4958b0 c4958b0 = (C4958b0) obj2;
                sb2.append(c4958b0.f58301e[iIntValue]);
                sb2.append(": ");
                sb2.append(c4958b0.g(iIntValue).h());
                return sb2.toString();
            case 8:
                List list = (List) obj;
                C5305t c5305t = (C5305t) obj2;
                if (c5305t.f63370U.d() != null) {
                    O1 o1D = c5305t.f63370U.d();
                    kotlin.jvm.internal.l.d(o1D);
                    list.add(o1D.f34333a);
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            default:
                A coordinates = (A) obj;
                kotlin.jvm.internal.l.g(coordinates, "coordinates");
                A aE = coordinates.E();
                ((InterfaceC6996r0) obj2).f(p347qi.a.b(Float.intBitsToFloat((int) ((aE != null ? aE.q(coordinates, 0L) : 0L) >> 32))));
                return Unit.f62964a;
        }
    }
}
