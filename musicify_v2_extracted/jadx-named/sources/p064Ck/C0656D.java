package p064Ck;

import android.os.Bundle;
import android.view.inputmethod.BaseInputConnection;
import com.apple.android.music.library2.InterfaceC12784J;
import com.apple.android.music.settings2.fragment.DownloadedMusicFragment;
import fk.C18538a0;
import fk.C18540b0;
import fk.InterfaceC18513C;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import la.C20227d;
import p234L0.C3425r;
import p569bk.InterfaceC10091c;
import p728k5.C19678d;
import p740l0.C20001C0;
import p803oi.InterfaceC21222a;
import p843r2.C22902c;
import p941x0.C24841v;
import p941x0.InterfaceC24794V;
import p984z0.C25512C0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ck.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0656D implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2201a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2202b;

    public /* synthetic */ C0656D(Object obj, int i10) {
        this.f2201a = i10;
        this.f2202b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InterfaceC10091c<?>[] interfaceC10091cArrTypeParametersSerializers;
        ArrayList arrayList = null;
        Object obj = this.f2202b;
        switch (this.f2201a) {
            case 0:
                return ((C0663K) obj).f2216a.mo1279n0();
            case 1:
                C19678d c19678d = ((C3425r) obj).f11480c;
                if (c19678d == null) {
                    return null;
                }
                Bundle bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                c19678d.m26263b(bundleM29230a);
                if (bundleM29230a.isEmpty()) {
                    return null;
                }
                return bundleM29230a;
            case 2:
                InterfaceC12784J interfaceC12784J = (InterfaceC12784J) obj;
                interfaceC12784J.m16570Z0();
                interfaceC12784J.m16593u();
                return Unit.f64582a;
            case 3:
                int i10 = DownloadedMusicFragment.f50731b;
                ((DownloadedMusicFragment) obj).m18998s1().setEditMode(false);
                return Unit.f64582a;
            case 4:
                InterfaceC18513C<?> interfaceC18513C = ((C18540b0) obj).f59848b;
                if (interfaceC18513C != null && (interfaceC10091cArrTypeParametersSerializers = interfaceC18513C.typeParametersSerializers()) != null) {
                    arrayList = new ArrayList(interfaceC10091cArrTypeParametersSerializers.length);
                    for (InterfaceC10091c<?> interfaceC10091c : interfaceC10091cArrTypeParametersSerializers) {
                        arrayList.add(interfaceC10091c.getDescriptor());
                    }
                }
                return C18538a0.m24719b(arrayList);
            case 5:
                return new BaseInputConnection(((C20001C0) obj).f64630a, false);
            case 6:
                ((C20227d) ((InterfaceC25623t0) obj).getValue()).f65541p.invoke();
                return Unit.f64582a;
            case 7:
                float fFloatValue = ((Number) ((InterfaceC21222a) obj).invoke()).floatValue();
                if (fFloatValue < 0.0f) {
                    fFloatValue = 0.0f;
                }
                if (fFloatValue > 1.0f) {
                    fFloatValue = 1.0f;
                }
                return Float.valueOf(fFloatValue);
            default:
                C24841v c24841v = (C24841v) obj;
                T value = c24841v.f84567l.getValue();
                if (value != 0) {
                    return value;
                }
                float fMo31756a = c24841v.f84565j.mo31756a();
                boolean zIsNaN = Float.isNaN(fMo31756a);
                C25512C0 c25512c0 = c24841v.f84562g;
                if (zIsNaN) {
                    return c25512c0.getValue();
                }
                T value2 = c25512c0.getValue();
                InterfaceC24794V interfaceC24794VM30891e = c24841v.m30891e();
                float fMo30878c = interfaceC24794VM30891e.mo30878c(value2);
                if (fMo30878c != fMo31756a && !Float.isNaN(fMo30878c)) {
                    if (fMo30878c < fMo31756a) {
                        Object objMo30876a = interfaceC24794VM30891e.mo30876a(fMo31756a, true);
                        if (objMo30876a != null) {
                            return objMo30876a;
                        }
                    } else {
                        Object objMo30876a2 = interfaceC24794VM30891e.mo30876a(fMo31756a, false);
                        if (objMo30876a2 != null) {
                            return objMo30876a2;
                        }
                    }
                }
                return value2;
        }
    }
}
