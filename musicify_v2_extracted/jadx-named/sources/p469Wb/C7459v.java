package p469Wb;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19961C;
import p151H0.C1852h;
import p306Oc.C4446c;
import p683i1.C19081x;
import p803oi.InterfaceC21237p;
import p920w0.C24040Z1;
import p920w0.C24066c4;
import p920w0.C24156n6;
import p920w0.C24158o0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Wb.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7459v implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25289a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25290b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f25291c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f25292d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f25293e;

    public /* synthetic */ C7459v(C7435A c7435a, C7439b c7439b, C19960B c19960b, C19961C c19961c) {
        this.f25290b = c7435a;
        this.f25291c = c7439b;
        this.f25292d = c19960b;
        this.f25293e = c19961c;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f25289a) {
            case 0:
                C19081x c19081x = (C19081x) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                long jM6775m = C4446c.m6775m(c19081x, true);
                EnumC7437C.Companion.getClass();
                EnumC7437C enumC7437CM9888a = EnumC7437C.a.m9888a(fFloatValue);
                if (enumC7437CM9888a != null && ((C7435A) this.f25290b).m9880a(enumC7437CM9888a) > 0) {
                    if (((float) Math.atan2(Math.abs(Float.intBitsToFloat((int) (jM6775m & 4294967295L))), Math.abs(Float.intBitsToFloat((int) (jM6775m >> 32))))) < ((float) Math.toRadians(((C7439b) this.f25291c).f25203g))) {
                        ((C19960B) this.f25292d).f64583a = true;
                        ((C19961C) this.f25293e).f64584a = fFloatValue;
                        c19081x.m25297a();
                    }
                }
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(3073);
                C24040Z1.m30360b((C24158o0) this.f25290b, (C24066c4) this.f25291c, (C24156n6) this.f25292d, (C1852h) this.f25293e, (InterfaceC25604n) obj, iM16738m);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C7459v(C24158o0 c24158o0, C24066c4 c24066c4, C24156n6 c24156n6, C1852h c1852h, int i10) {
        this.f25290b = c24158o0;
        this.f25291c = c24066c4;
        this.f25292d = c24156n6;
        this.f25293e = c1852h;
    }
}
