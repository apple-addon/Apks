package Ua;

import kotlin.Unit;
import p446w0.C6461n4;
import p446w0.EnumC6468o4;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class D implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22272a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f22272a) {
            case 0:
                ((Integer) obj2).getClass();
                F.a((InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            case 1:
                return (EnumC6468o4) ((C6461n4) obj2).f79432d.f82715g.getValue();
            default:
                return Integer.valueOf(((K1.f.b) obj2).f9872a);
        }
    }

    public /* synthetic */ D(int i10, byte b10) {
        this.f22272a = i10;
    }
}
