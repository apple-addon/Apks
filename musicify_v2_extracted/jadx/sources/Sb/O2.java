package Sb;

import com.apple.android.music.library3.C3716v0;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class O2 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19668b;

    public /* synthetic */ O2(int i10, int i11, Object obj) {
        this.f19667a = i11;
        this.f19668b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f19667a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                P2.a((List) this.f19668b, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            default:
                C3716v0.h((O0.i.a) this.f19668b, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
        }
        return Unit.f62964a;
    }
}
