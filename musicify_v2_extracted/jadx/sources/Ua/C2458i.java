package Ua;

import Ta.C2388m;
import kotlin.Pair;
import kotlin.Unit;
import p221k8.C5180d0;
import p446w0.C6472p1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Ua.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2458i implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22438c;

    public /* synthetic */ C2458i(int i10, int i11, Object obj, Object obj2) {
        this.f22436a = i11;
        this.f22437b = obj;
        this.f22438c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f22436a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                B.c((Pair) this.f22437b, (C2388m) this.f22438c, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            default:
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                C5180d0.c((O0.i) this.f22437b, (C6472p1) this.f22438c, interfaceC6988n, iM);
                break;
        }
        return Unit.f62964a;
    }
}
