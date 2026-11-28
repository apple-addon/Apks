package p221k8;

import Sb.B3;
import U.InterfaceC2404d;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p200j8.C;
import p308oi.a;
import p308oi.l;
import p308oi.r;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: k8.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5228t1 implements r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f62525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f62526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B3 f62527c;

    public C5228t1(List list, l lVar, B3 b10) {
        this.f62525a = list;
        this.f62526b = lVar;
        this.f62527c = b10;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        int i10;
        InterfaceC2404d interfaceC2404d2 = interfaceC2404d;
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        if ((iIntValue2 & 6) == 0) {
            i10 = (interfaceC6988n2.O(interfaceC2404d2) ? 4 : 2) | iIntValue2;
        } else {
            i10 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i10 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
        }
        if (interfaceC6988n2.s(i10 & 1, (i10 & BR.forceLyricsButtonEnabled) != 146)) {
            C c10 = (C) this.f62525a.get(iIntValue);
            interfaceC6988n2.P(1485688325);
            interfaceC6988n2.P(325023056);
            l lVar = this.f62526b;
            boolean zO = interfaceC6988n2.O(lVar) | interfaceC6988n2.O(c10);
            Object objA = interfaceC6988n2.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new C5225s1(lVar, c10);
                interfaceC6988n2.t(objA);
            }
            a aVar = (a) objA;
            interfaceC6988n2.J();
            C5220q1.a(c10, null, aVar, iIntValue < this.f62527c.f19361a.size() - 1, false, false, interfaceC6988n2, 0, 50);
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
