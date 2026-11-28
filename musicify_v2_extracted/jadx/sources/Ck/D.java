package Ck;

import android.os.Bundle;
import android.view.inputmethod.BaseInputConnection;
import com.apple.android.music.settings2.fragment.DownloadedMusicFragment;
import fk.C4956a0;
import fk.C4958b0;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import p233l0.C0;
import p242la.C5328d;
import p466x0.C6752v;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class D implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2204b;

    public /* synthetic */ D(Object obj, int i10) {
        this.f2203a = i10;
        this.f2204b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        p044bk.c<?>[] cVarArrTypeParametersSerializers;
        ArrayList arrayList = null;
        Object obj = this.f2204b;
        switch (this.f2203a) {
            case 0:
                return ((K) obj).f2218a.n0();
            case 1:
                p218k5.d dVar = ((L0.r) obj).f11354c;
                if (dVar == null) {
                    return null;
                }
                Bundle bundleA = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                dVar.b(bundleA);
                if (bundleA.isEmpty()) {
                    return null;
                }
                return bundleA;
            case 2:
                com.apple.android.music.library2.J j10 = (com.apple.android.music.library2.J) obj;
                j10.Z0();
                j10.u();
                return Unit.f62964a;
            case 3:
                int i10 = DownloadedMusicFragment.f49362b;
                ((DownloadedMusicFragment) obj).s1().setEditMode(false);
                return Unit.f62964a;
            case 4:
                fk.C<?> c10 = ((C4958b0) obj).f58298b;
                if (c10 != null && (cVarArrTypeParametersSerializers = c10.typeParametersSerializers()) != null) {
                    arrayList = new ArrayList(cVarArrTypeParametersSerializers.length);
                    for (p044bk.c<?> cVar : cVarArrTypeParametersSerializers) {
                        arrayList.add(cVar.getDescriptor());
                    }
                }
                return C4956a0.b(arrayList);
            case 5:
                return new BaseInputConnection(((C0) obj).f63011a, false);
            case 6:
                ((C5328d) ((InterfaceC7000t0) obj).getValue()).f63906p.invoke();
                return Unit.f62964a;
            case 7:
                float fFloatValue = ((Number) ((p308oi.a) obj).invoke()).floatValue();
                if (fFloatValue < 0.0f) {
                    fFloatValue = 0.0f;
                }
                if (fFloatValue > 1.0f) {
                    fFloatValue = 1.0f;
                }
                return Float.valueOf(fFloatValue);
            default:
                C6752v c6752v = (C6752v) obj;
                T value = c6752v.l.getValue();
                if (value != 0) {
                    return value;
                }
                float fA = c6752v.f82718j.a();
                boolean zIsNaN = Float.isNaN(fA);
                p506z0.C0 c11 = c6752v.f82715g;
                if (zIsNaN) {
                    return c11.getValue();
                }
                T value2 = c11.getValue();
                p466x0.V vE = c6752v.e();
                float fC = vE.c(value2);
                if (fC != fA && !Float.isNaN(fC)) {
                    if (fC < fA) {
                        Object objA = vE.a(fA, true);
                        if (objA != null) {
                            return objA;
                        }
                    } else {
                        Object objA2 = vE.a(fA, false);
                        if (objA2 != null) {
                            return objA2;
                        }
                    }
                }
                return value2;
        }
    }
}
