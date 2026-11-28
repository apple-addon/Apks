package Z2;

import android.widget.RemoteViews;
import kotlin.Unit;
import p446w0.C6482q4;
import p446w0.C6506u1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Z2.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2748d implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27742c;

    public /* synthetic */ C2748d(int i10, int i11, Object obj, Object obj2) {
        this.f27740a = i11;
        this.f27741b = obj;
        this.f27742c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f27740a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C2752f.a((RemoteViews) this.f27741b, (X2.s) this.f27742c, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            default:
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                ((C6506u1) this.f27741b).a((C6482q4) this.f27742c, interfaceC6988n, iM);
                break;
        }
        return Unit.f62964a;
    }
}
