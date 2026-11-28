package p195J3;

import android.os.Bundle;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import p047C3.C0549w;
import p413Tf.InterfaceC6463e;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8204r;
import p543a4.C8408a;
import p987z3.C25716Q;

/* JADX INFO: renamed from: J3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2501h implements C0549w.a, InterfaceC8204r, InterfaceC10423g0, InterfaceC6463e {
    /* JADX INFO: renamed from: b */
    public static String m3991b(StringBuilder sb2, boolean z10, String str) {
        sb2.append(z10);
        sb2.append(str);
        return sb2.toString();
    }

    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        C25716Q.a aVar = (C25716Q.a) obj;
        aVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putBundle(C25716Q.a.f88603f, aVar.f88608b.m32107d());
        bundle.putIntArray(C25716Q.a.f88604g, aVar.f88610d);
        bundle.putBooleanArray(C25716Q.a.f88605h, aVar.f88611e);
        bundle.putBoolean(C25716Q.a.f88606i, aVar.f88609c);
        return bundle;
    }

    @Override // p521Z3.InterfaceC8204r
    public InterfaceC8200n[] createExtractors() {
        return new InterfaceC8200n[]{new C8408a()};
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        ((AbsolutePeekCarousel) obj).setBackground(null);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
