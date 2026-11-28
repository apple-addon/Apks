package p212K;

import android.view.View;
import android.widget.Magnifier;
import p295O1.InterfaceC4289c;
import p837qi.C22829a;

/* JADX INFO: renamed from: K.e1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3006e1 implements InterfaceC3000c1 {

    /* JADX INFO: renamed from: a */
    public static final C3006e1 f9769a = new C3006e1();

    /* JADX INFO: renamed from: K.e1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C3003d1 {
        @Override // p212K.InterfaceC2997b1
        /* JADX INFO: renamed from: b */
        public final void mo4820b(long j10, long j11, float f10) {
            boolean zIsNaN = Float.isNaN(f10);
            Magnifier magnifier = this.f9765a;
            if (!zIsNaN) {
                magnifier.setZoom(f10);
            }
            if ((9223372034707292159L & j11) != 9205357640488583168L) {
                magnifier.show(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)));
            } else {
                magnifier.show(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
            }
        }
    }

    @Override // p212K.InterfaceC3000c1
    /* JADX INFO: renamed from: a */
    public final InterfaceC2997b1 mo4836a(View view, boolean z10, long j10, float f10, float f11, boolean z11, InterfaceC4289c interfaceC4289c, float f12) {
        if (z10) {
            return new a(new Magnifier(view));
        }
        long jMo6318U1 = interfaceC4289c.mo6318U1(j10);
        float fMo6312A1 = interfaceC4289c.mo6312A1(f10);
        float fMo6312A2 = interfaceC4289c.mo6312A1(f11);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jMo6318U1 != 9205357640488583168L) {
            builder.setSize(C22829a.m29134b(Float.intBitsToFloat((int) (jMo6318U1 >> 32))), C22829a.m29134b(Float.intBitsToFloat((int) (jMo6318U1 & 4294967295L))));
        }
        if (!Float.isNaN(fMo6312A1)) {
            builder.setCornerRadius(fMo6312A1);
        }
        if (!Float.isNaN(fMo6312A2)) {
            builder.setElevation(fMo6312A2);
        }
        if (!Float.isNaN(f12)) {
            builder.setInitialZoom(f12);
        }
        builder.setClippingEnabled(z11);
        return new a(builder.build());
    }

    @Override // p212K.InterfaceC3000c1
    /* JADX INFO: renamed from: b */
    public final boolean mo4837b() {
        return true;
    }
}
