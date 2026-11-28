package Ua;

import Ta.C2392q;
import kotlin.Pair;
import kotlin.Unit;
import p221k8.C5180d0;
import p446w0.C6472p1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ua.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2457h implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22435c;

    public /* synthetic */ C2457h(int i10, int i11, Object obj, Object obj2) {
        this.f22433a = i11;
        this.f22434b = obj;
        this.f22435c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f22433a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                B.d((Pair) this.f22434b, (C2392q) this.f22435c, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            case 1:
                int iM = com.apple.android.music.library3.librarypin.o.m(7);
                ((b0.J.a) this.f22434b).a((H0.h) this.f22435c, interfaceC6988n, iM);
                break;
            default:
                C5180d0.b((InterfaceC7000t0) this.f22434b, (C6472p1) this.f22435c, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
        }
        return Unit.f62964a;
    }
}
