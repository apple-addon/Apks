package p446w0;

import H0.h;
import H0.i;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6428j implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f79267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f79268b;

    public C6428j(p pVar, h hVar) {
        this.f79267a = pVar;
        this.f79268b = hVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            float f10 = C6442l.f79334a;
            C6442l.b(i.c(-459506658, true, new C6421i(this.f79267a, this.f79268b), interfaceC6988n2), interfaceC6988n2, BR.tileUrl);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
