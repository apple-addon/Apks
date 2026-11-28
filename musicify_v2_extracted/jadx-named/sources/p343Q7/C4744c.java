package p343Q7;

import com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p480X2.InterfaceC7616s;
import p651g3.C18657q;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Q7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4744c implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15893a;

    public /* synthetic */ C4744c(int i10) {
        this.f15893a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f15893a) {
            case 0:
                String message = (String) obj;
                Float f10 = (Float) obj2;
                f10.getClass();
                C19981l.m26525g(message, "message");
                return new C4746e(C4746e.a.MLI_PROGRESS_INDICATOR, message, null, null, f10, null, null, null, null, null, 2012);
            case 1:
                return NavigableModalBottomSheetKt.NavigationSheet$lambda$6$lambda$5((Comparable) obj, (Comparable) obj2);
            case 2:
                ((C18657q) obj).f60135a = (InterfaceC7616s) obj2;
                return Unit.f64582a;
            default:
                return Integer.valueOf((int) (Math.sin((((double) ((Float) obj).floatValue()) * 3.141592653589793d) / ((double) 180.0f)) * ((double) ((Integer) obj2).intValue())));
        }
    }
}
