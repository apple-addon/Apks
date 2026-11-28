package p212K;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.replayinapp.EnumC14507a;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p757m1.AbstractC20556y0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K.j1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3021j1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9819a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f9820b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9821c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f9822d;

    public /* synthetic */ C3021j1(C3030m1 c3030m1, int i10, AbstractC20556y0 abstractC20556y0) {
        this.f9821c = c3030m1;
        this.f9820b = i10;
        this.f9822d = abstractC20556y0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        String title;
        Object obj2 = this.f9821c;
        int i10 = this.f9820b;
        Object obj3 = this.f9822d;
        switch (this.f9819a) {
            case 0:
                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                C3030m1 c3030m1 = (C3030m1) obj2;
                int iMo31950p = c3030m1.f9857L.f9871a.mo31950p();
                if (iMo31950p < 0) {
                    iMo31950p = 0;
                }
                if (iMo31950p <= i10) {
                    i10 = iMo31950p;
                }
                int i11 = -i10;
                boolean z10 = c3030m1.f9858M;
                int i12 = z10 ? 0 : i11;
                if (!z10) {
                    i11 = 0;
                }
                aVar.f66675a = true;
                AbstractC20556y0.a.m27089l(aVar, (AbstractC20556y0) obj3, i12, i11);
                Unit unit = Unit.f64582a;
                aVar.f66675a = false;
                break;
            default:
                EnumC14507a assetKind = (EnumC14507a) obj;
                C19981l.m26525g(assetKind, "assetKind");
                Bundle bundle = new Bundle();
                Relationship relationship = (Relationship) obj3;
                if (relationship == null || (title = relationship.getTitle()) == null) {
                    title = "";
                }
                bundle.putString("KEY_RELATIONSHIP_TITLE", title);
                bundle.putInt("KEY_SHELF_INDEX", i10);
                ((InterfaceC21237p) obj2).invoke(assetKind, bundle);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C3021j1(InterfaceC21237p interfaceC21237p, Relationship relationship, int i10) {
        this.f9821c = interfaceC21237p;
        this.f9822d = relationship;
        this.f9820b = i10;
    }
}
