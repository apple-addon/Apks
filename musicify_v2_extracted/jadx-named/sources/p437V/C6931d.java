package p437V;

import bi.C10083v;
import kotlin.jvm.internal.C19981l;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.EnumC4300n;
import p356R.C4907d;
import p377S.C5584e;
import p457W.InterfaceC7310W;

/* JADX INFO: renamed from: V.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6931d implements InterfaceC6916Q {

    /* JADX INFO: renamed from: a */
    public final C6935g f23414a;

    /* JADX INFO: renamed from: b */
    public long f23415b = C4288b.m6460b(0, 0, 15);

    /* JADX INFO: renamed from: c */
    public float f23416c;

    /* JADX INFO: renamed from: d */
    public C6915P f23417d;

    public C6931d(C6935g c6935g) {
        this.f23414a = c6935g;
    }

    @Override // p437V.InterfaceC6916Q
    /* JADX INFO: renamed from: a */
    public final C6915P mo9307a(InterfaceC7310W interfaceC7310W, long j10) {
        if (this.f23417d != null && C4287a.m6447b(this.f23415b, j10) && this.f23416c == interfaceC7310W.getDensity()) {
            C6915P c6915p = this.f23417d;
            C19981l.m26522d(c6915p);
            return c6915p;
        }
        this.f23415b = j10;
        this.f23416c = interfaceC7310W.getDensity();
        C6935g c6935g = this.f23414a;
        if (C4287a.m6453h(j10) == Integer.MAX_VALUE) {
            C4907d.m7139a("LazyVerticalGrid's width should be bound by parent.");
        }
        int iM6453h = C4287a.m6453h(j10);
        C5584e.e eVar = (C5584e.e) c6935g.f23434c;
        int[] iArrM14425L0 = C10083v.m14425L0(((InterfaceC6927b.a) c6935g.f23433b).mo9322a(iM6453h, interfaceC7310W.mo6324x0(eVar.mo8189a())));
        int[] iArr = new int[iArrM14425L0.length];
        eVar.mo8187c(interfaceC7310W, iM6453h, iArrM14425L0, EnumC4300n.Ltr, iArr);
        C6915P c6915p2 = new C6915P(iArrM14425L0, iArr);
        this.f23417d = c6915p2;
        return c6915p2;
    }
}
