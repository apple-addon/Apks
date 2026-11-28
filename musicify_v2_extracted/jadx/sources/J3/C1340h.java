package J3;

import C3.C1004w;
import Z3.InterfaceC2806n;
import android.os.Bundle;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;

/* JADX INFO: renamed from: J3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1340h implements C1004w.a, Z3.r, com.airbnb.epoxy.g0, Tf.e {
    public static String b(StringBuilder sb2, boolean z10, String str) {
        sb2.append(z10);
        sb2.append(str);
        return sb2.toString();
    }

    @Override // Tf.e
    public Object apply(Object obj) {
        z3.Q.a aVar = (z3.Q.a) obj;
        aVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putBundle(z3.Q.a.f86677f, aVar.f86682b.d());
        bundle.putIntArray(z3.Q.a.f86678g, aVar.f86684d);
        bundle.putBooleanArray(z3.Q.a.f86679h, aVar.f86685e);
        bundle.putBoolean(z3.Q.a.f86680i, aVar.f86683c);
        return bundle;
    }

    @Override // Z3.r
    public InterfaceC2806n[] createExtractors() {
        return new InterfaceC2806n[]{new p006a4.a()};
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        ((AbsolutePeekCarousel) obj).setBackground(null);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
