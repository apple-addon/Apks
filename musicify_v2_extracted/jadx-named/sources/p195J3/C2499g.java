package p195J3;

import android.os.Bundle;
import android.os.Looper;
import android.text.format.Formatter;
import androidx.car.app.utils.C8808j;
import androidx.car.app.utils.RemoteUtils;
import androidx.fragment.app.InterfaceC8995M;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.model.CollectionItemView;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p112F3.C1255m;
import p196J4.BinderC2820z1;
import p196J4.C2544B;
import p196J4.C2594L;
import p196J4.C2694e1;
import p196J4.C2745m4;
import p434Uf.C6809l0;
import p803oi.InterfaceC21237p;
import p987z3.C25703D;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J3.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2499g implements C0549w.a, BinderC2820z1.a, RemoteUtils.InterfaceC8797a, InterfaceC8995M, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8055a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8056b;

    public /* synthetic */ C2499g(InterfaceC2489b.a aVar, C25703D c25703d) {
        this.f8055a = 0;
        this.f8056b = c25703d;
    }

    @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
    /* JADX INFO: renamed from: a */
    public Object mo3986a() {
        C8808j.m11440a();
        C8808j.m11440a();
        throw null;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
        int i10 = BaseActivity.f42337R0;
        BaseActivity baseActivity = (BaseActivity) this.f8056b;
        baseActivity.getClass();
        if (abstractC10525l == null || abstractC10525l.getItemCount() <= 0) {
            return;
        }
        CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(0);
        String fileSize = Formatter.formatFileSize(baseActivity, 100000000L);
        C11378b.c cVar = new C11378b.c();
        cVar.f41406a = baseActivity.getString(R.string.offline_item_too_big_for_network_title, fileSize);
        cVar.f41407b = baseActivity.getString(R.string.offline_item_too_big_for_network_body, itemAtIndex.getTitle());
        baseActivity.mo15647l0(cVar);
        abstractC10525l.release();
    }

    @Override // androidx.fragment.app.InterfaceC8995M
    /* JADX INFO: renamed from: b */
    public void mo831b(String p8, Bundle bundle) {
        InterfaceC21237p interfaceC21237p = (InterfaceC21237p) this.f8056b;
        C19981l.m26525g(p8, "p0");
        interfaceC21237p.invoke(p8, bundle);
    }

    @Override // p196J4.BinderC2820z1.a
    /* JADX INFO: renamed from: f */
    public void mo3987f(C2694e1 c2694e1) {
        boolean z10;
        boolean z11;
        if (c2694e1.mo4184k()) {
            InterfaceC25705F.a aVar = c2694e1.f8616y;
            InterfaceC25705F.a aVar2 = (InterfaceC25705F.a) this.f8056b;
            if (Objects.equals(aVar, aVar2)) {
                return;
            }
            c2694e1.f8616y = aVar2;
            InterfaceC25705F.a aVar3 = c2694e1.f8617z;
            InterfaceC25705F.a aVarM4345e = c2694e1.m4345e(c2694e1.f8615x, aVar2);
            c2694e1.f8617z = aVarM4345e;
            if (aVarM4345e.equals(aVar3)) {
                z10 = false;
                z11 = false;
            } else {
                C6809l0 c6809l0 = c2694e1.f8612u;
                C6809l0 c6809l1 = c2694e1.f8613v;
                C6809l0 c6809l0M4327L0 = C2694e1.m4327L0(c2694e1.f8611t, c2694e1.f8610s, c2694e1.f8614w, c2694e1.f8617z, c2694e1.f8591I);
                c2694e1.f8612u = c6809l0M4327L0;
                c2694e1.f8613v = C2694e1.m4326K0(c6809l0M4327L0, c2694e1.f8610s, c2694e1.f8591I, c2694e1.f8614w, c2694e1.f8617z, c2694e1.m4354x0());
                z10 = !c2694e1.f8612u.equals(c6809l0);
                z11 = !c2694e1.f8613v.equals(c6809l1);
                c2694e1.f8600i.m1055f(13, new C2594L(c2694e1));
            }
            if (z11) {
                C2544B c2544bMo4350t0 = c2694e1.mo4350t0();
                c2544bMo4350t0.getClass();
                C1255m.m2211y(Looper.myLooper() == c2544bMo4350t0.f8089e.getLooper());
                c2544bMo4350t0.f8088d.getClass();
            }
            if (z10) {
                C2544B c2544bMo4350t1 = c2694e1.mo4350t0();
                c2544bMo4350t1.getClass();
                C1255m.m2211y(Looper.myLooper() == c2544bMo4350t1.f8089e.getLooper());
                c2544bMo4350t1.f8088d.mo4141j();
            }
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        switch (this.f8055a) {
            case 0:
                ((InterfaceC2489b) obj).onPlayerError((C25703D) this.f8056b);
                break;
            default:
                ((InterfaceC25705F.c) obj).onPlaylistMetadataChanged(((C2745m4) this.f8056b).f8911m);
                break;
        }
    }

    public /* synthetic */ C2499g(Object obj, int i10) {
        this.f8055a = i10;
        this.f8056b = obj;
    }
}
