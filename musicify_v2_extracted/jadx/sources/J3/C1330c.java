package J3;

import C3.C1004w;
import J4.AbstractServiceC1423k3;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.ts.Ac3Extractor;
import java.util.ArrayList;
import kotlin.Pair;

/* JADX INFO: renamed from: J3.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1330c implements C1004w.a, Tf.e, ExtractorsFactory, p507z1.O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7961a;

    public /* synthetic */ C1330c(int i10) {
        this.f7961a = i10;
    }

    public static Object b(int i10, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i10);
    }

    public static String c(kotlin.jvm.internal.H h3, Class cls, StringBuilder sb2) {
        sb2.append(h3.b(cls));
        return sb2.toString();
    }

    public static Pair d(int i10, Z2.F f10) {
        return new Pair(f10, new Z2.E(i10));
    }

    @Override // p507z1.O
    public boolean a(U0.d dVar, U0.d dVar2) {
        return dVar2.a(dVar.d());
    }

    @Override // Tf.e
    public Object apply(Object obj) {
        int i10 = AbstractServiceC1423k3.f8673k;
        return Boolean.TRUE;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo2createExtractors() {
        return Ac3Extractor.lambda$static$0();
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        InterfaceC1328b interfaceC1328b = (InterfaceC1328b) obj;
        switch (this.f7961a) {
            case 0:
                interfaceC1328b.getClass();
                break;
            default:
                interfaceC1328b.getClass();
                break;
        }
    }

    public /* synthetic */ C1330c(InterfaceC1328b.a aVar, int i10) {
        this.f7961a = 1;
    }

    public /* synthetic */ C1330c(InterfaceC1328b.a aVar, p509z3.E e10) {
        this.f7961a = 0;
    }
}
