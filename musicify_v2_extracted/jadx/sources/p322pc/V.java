package p322pc;

import H0.i;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p027b3.h;
import p135g3.j;
import p308oi.r;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class V implements r<h, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f68442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f68443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f68444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f68445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H0.h f68446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f68447f;

    public V(ArrayList arrayList, float f10, ArrayList arrayList2, int i10, H0.h hVar, float f11) {
        this.f68442a = arrayList;
        this.f68443b = f10;
        this.f68444c = arrayList2;
        this.f68445d = i10;
        this.f68446e = hVar;
        this.f68447f = f11;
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
            List list = (List) this.f68442a.get(iIntValue);
            interfaceC6988n2.P(-1420940702);
            j.a(null, 0, 0, i.c(-660442576, true, new U(this.f68443b, iIntValue, this.f68444c, list, this.f68445d, this.f68446e, this.f68447f), interfaceC6988n2), interfaceC6988n2, 3072, 7);
            interfaceC6988n2.J();
        }
        return Unit.f62964a;
    }
}
