package Sb;

import android.graphics.drawable.Icon;
import kotlin.Unit;
import p268mh.C5525w;
import p456wa.C6703v;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2155a2 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f20027c;

    public /* synthetic */ C2155a2(int i10, int i11, Object obj, Object obj2) {
        this.f20025a = i11;
        this.f20026b = obj;
        this.f20027c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f20025a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C2162b2.a((Sa.M) this.f20026b, (O0.i) this.f20027c, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            case 1:
                com.apple.android.music.ui.modal.A0.a((String) this.f20026b, (p308oi.a) this.f20027c, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            case 2:
                ((p132g0.B) this.f20026b).b((Icon) this.f20027c, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(49));
                break;
            case 3:
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                p242la.B1.a((p242la.M1) this.f20026b, (C5525w) this.f20027c, interfaceC6988n, iM);
                break;
            default:
                C6703v.a(com.apple.android.music.library3.librarypin.o.m(1), (O0.i.a) this.f20026b, (String) this.f20027c, interfaceC6988n);
                break;
        }
        return Unit.f62964a;
    }
}
