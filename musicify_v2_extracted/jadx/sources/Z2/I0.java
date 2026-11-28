package Z2;

import com.apple.android.music.player2.C4004v;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27649a;

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f27649a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                if (((X2.s.b) obj2) instanceof Y2.b) {
                    iIntValue++;
                }
                return Integer.valueOf(iIntValue);
            case 1:
                ((Integer) obj2).getClass();
                C4004v.b((InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            default:
                return Integer.valueOf((int) (Math.cos((((double) ((Float) obj).floatValue()) * 3.141592653589793d) / ((double) 180.0f)) * ((double) ((Integer) obj2).intValue())));
        }
    }
}
