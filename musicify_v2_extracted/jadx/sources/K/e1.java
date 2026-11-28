package K;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e1 implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e1 f9657a = new e1();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends d1 {
        @Override // K.b1
        public final void b(long j10, long j11, float f10) {
            boolean zIsNaN = Float.isNaN(f10);
            Magnifier magnifier = this.f9653a;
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

    @Override // K.c1
    public final b1 a(View view, boolean z10, long j10, float f10, float f11, boolean z11, O1.c cVar, float f12) {
        if (z10) {
            return new a(new Magnifier(view));
        }
        long jU1 = cVar.U1(j10);
        float fA1 = cVar.A1(f10);
        float fA2 = cVar.A1(f11);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jU1 != 9205357640488583168L) {
            builder.setSize(p347qi.a.b(Float.intBitsToFloat((int) (jU1 >> 32))), p347qi.a.b(Float.intBitsToFloat((int) (jU1 & 4294967295L))));
        }
        if (!Float.isNaN(fA1)) {
            builder.setCornerRadius(fA1);
        }
        if (!Float.isNaN(fA2)) {
            builder.setElevation(fA2);
        }
        if (!Float.isNaN(f12)) {
            builder.setInitialZoom(f12);
        }
        builder.setClippingEnabled(z11);
        return new a(builder.build());
    }

    @Override // K.c1
    public final boolean b() {
        return true;
    }
}
