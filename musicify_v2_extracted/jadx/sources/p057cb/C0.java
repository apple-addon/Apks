package p057cb;

import H0.h;
import Q7.e;
import com.apple.android.music.library3.C3716v0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p308oi.a;
import p308oi.p;
import p446w0.C6442l;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36682b;

    public /* synthetic */ C0(int i10, int i11, Object obj) {
        this.f36681a = i11;
        this.f36682b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f36682b;
        int i10 = this.f36681a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                L0.a((a) obj3, interfaceC6988n, o.m(1));
                break;
            case 1:
                C3716v0.i((e) obj3, interfaceC6988n, o.m(1));
                break;
            default:
                int iM = o.m(BR.tilesPerRow);
                float f10 = C6442l.f79334a;
                float f11 = C6442l.f79334a;
                C6442l.b((h) obj3, interfaceC6988n, iM);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C0(h hVar, int i10) {
        this.f36681a = 2;
        float f10 = C6442l.f79334a;
        float f11 = C6442l.f79334a;
        this.f36682b = hVar;
    }
}
