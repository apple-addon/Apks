package p195J3;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.p589ts.Ac3Extractor;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.C19966H;
import p047C3.C0549w;
import p196J4.AbstractServiceC2732k3;
import p413Tf.InterfaceC6463e;
import p419U0.C6544d;
import p520Z2.C8057E;
import p520Z2.C8059F;
import p985z1.InterfaceC25657O;
import p987z3.C25704E;

/* JADX INFO: renamed from: J3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2491c implements C0549w.a, InterfaceC6463e, ExtractorsFactory, InterfaceC25657O {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8052a;

    public /* synthetic */ C2491c(int i10) {
        this.f8052a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static Object m3973b(int i10, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i10);
    }

    /* JADX INFO: renamed from: c */
    public static String m3974c(C19966H c19966h, Class cls, StringBuilder sb2) {
        sb2.append(c19966h.mo26494b(cls));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static Pair m3975d(int i10, C8059F c8059f) {
        return new Pair(c8059f, new C8057E(i10));
    }

    @Override // p985z1.InterfaceC25657O
    /* JADX INFO: renamed from: a */
    public boolean mo3880a(C6544d c6544d, C6544d c6544d2) {
        return c6544d2.m8820a(c6544d.m8822d());
    }

    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        int i10 = AbstractServiceC2732k3.f8772k;
        return Boolean.TRUE;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo32310createExtractors() {
        return Ac3Extractor.lambda$static$0();
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        InterfaceC2489b interfaceC2489b = (InterfaceC2489b) obj;
        switch (this.f8052a) {
            case 0:
                interfaceC2489b.getClass();
                break;
            default:
                interfaceC2489b.getClass();
                break;
        }
    }

    public /* synthetic */ C2491c(InterfaceC2489b.a aVar, int i10) {
        this.f8052a = 1;
    }

    public /* synthetic */ C2491c(InterfaceC2489b.a aVar, C25704E c25704e) {
        this.f8052a = 0;
    }
}
