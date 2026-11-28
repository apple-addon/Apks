package Q7;

import X2.s;
import com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt;
import kotlin.Unit;
import p135g3.q;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15697a;

    public /* synthetic */ c(int i10) {
        this.f15697a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f15697a) {
            case 0:
                String message = (String) obj;
                Float f10 = (Float) obj2;
                f10.getClass();
                kotlin.jvm.internal.l.g(message, "message");
                return new e(e.a.MLI_PROGRESS_INDICATOR, message, null, null, f10, null, null, null, null, null, 2012);
            case 1:
                return NavigableModalBottomSheetKt.NavigationSheet$lambda$6$lambda$5((Comparable) obj, (Comparable) obj2);
            case 2:
                ((q) obj).f58580a = (s) obj2;
                return Unit.f62964a;
            default:
                return Integer.valueOf((int) (Math.sin((((double) ((Float) obj).floatValue()) * 3.141592653589793d) / ((double) 180.0f)) * ((double) ((Integer) obj2).intValue())));
        }
    }
}
