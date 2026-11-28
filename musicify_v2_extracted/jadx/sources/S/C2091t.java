package S;

import com.apple.android.music.radio3.RadioScheduleFragment;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: S.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2091t implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18852a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18854c;

    public /* synthetic */ C2091t(H0.h hVar, C2097w c2097w) {
        this.f18853b = hVar;
        this.f18854c = c2097w;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f18853b;
        Object obj4 = this.f18854c;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f18852a) {
            case 0:
                int iIntValue = num.intValue();
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((H0.h) obj3).invoke((C2097w) obj4, interfaceC6988n, 0);
                } else {
                    interfaceC6988n.I();
                }
                break;
            default:
                num.getClass();
                int i10 = RadioScheduleFragment.f48281d;
                ((RadioScheduleFragment) obj3).v1((List) obj4, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C2091t(RadioScheduleFragment radioScheduleFragment, List list, int i10) {
        this.f18853b = radioScheduleFragment;
        this.f18854c = list;
    }
}
