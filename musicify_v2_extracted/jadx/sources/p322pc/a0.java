package p322pc;

import H0.i;
import O1.f;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p027b3.h;
import p135g3.j;
import p308oi.q;
import p308oi.r;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements r<h, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f68464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f68465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f68466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f68467d;

    public a0(List list, q qVar, f fVar, List list2) {
        this.f68464a = list;
        this.f68465b = qVar;
        this.f68466c = fVar;
        this.f68467d = list2;
    }

    @Override // p308oi.r
    public final Unit invoke(h hVar, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        int i10;
        h hVar2 = hVar;
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        if ((iIntValue2 & 6) == 0) {
            i10 = ((iIntValue2 & 8) == 0 ? interfaceC6988n2.O(hVar2) : interfaceC6988n2.C(hVar2) ? 4 : 2) | iIntValue2;
        } else {
            i10 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i10 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
        }
        if ((i10 & BR.forceLyricsButtonEnabled) == 146 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            Object obj = this.f68464a.get(iIntValue);
            interfaceC6988n2.P(1834193955);
            j.a(null, 0, 0, i.c(942726003, true, new Z(this.f68465b, obj, this.f68466c, iIntValue, this.f68467d), interfaceC6988n2), interfaceC6988n2, 3072, 7);
            interfaceC6988n2.J();
        }
        return Unit.f62964a;
    }
}
