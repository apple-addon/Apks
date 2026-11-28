package p558b0;

import p056Cc.C0620a;
import p234L0.C3408a;
import p234L0.C3428u;
import p293O.EnumC4150D0;
import p419U0.C6544d;
import p548a9.C8459p;
import p902ui.C23539j;
import p984z0.C25506A0;
import p984z0.C25512C0;
import p984z0.C25525G1;
import p984z0.C25641z0;
import p985z1.C25664W;

/* JADX INFO: renamed from: b0.J1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9610J1 {

    /* JADX INFO: renamed from: g */
    public static final C3428u f34794g = C3408a.m5312q(new C0620a(6), new C8459p(1, 0));

    /* JADX INFO: renamed from: a */
    public final C25641z0 f34795a;

    /* JADX INFO: renamed from: b */
    public final C25641z0 f34796b;

    /* JADX INFO: renamed from: c */
    public final C25506A0 f34797c;

    /* JADX INFO: renamed from: d */
    public C6544d f34798d;

    /* JADX INFO: renamed from: e */
    public long f34799e;

    /* JADX INFO: renamed from: f */
    public final C25512C0 f34800f;

    public C9610J1(EnumC4150D0 enumC4150D0, float f10) {
        this.f34795a = new C25641z0(f10);
        this.f34796b = new C25641z0(0.0f);
        this.f34797c = new C25506A0(0);
        this.f34798d = C6544d.f22020e;
        this.f34799e = C25664W.f88245b;
        this.f34800f = new C25512C0(enumC4150D0, C25525G1.f87792a);
    }

    /* JADX INFO: renamed from: a */
    public final void m13978a(EnumC4150D0 enumC4150D0, C6544d c6544d, int i10, int i11) {
        float f10;
        float f11 = i11 - i10;
        this.f34796b.mo31896o(f11);
        C6544d c6544d2 = this.f34798d;
        float f12 = c6544d2.f22021a;
        float f13 = c6544d.f22021a;
        C25641z0 c25641z0 = this.f34795a;
        float f14 = c6544d.f22022b;
        if (f13 != f12 || f14 != c6544d2.f22022b) {
            boolean z10 = enumC4150D0 == EnumC4150D0.Vertical;
            if (z10) {
                f13 = f14;
            }
            float f15 = z10 ? c6544d.f22024d : c6544d.f22023c;
            float fMo31756a = c25641z0.mo31756a();
            float f16 = i10;
            float f17 = fMo31756a + f16;
            if (f15 <= f17 && (f13 >= fMo31756a || f15 - f13 <= f16)) {
                f10 = (f13 >= fMo31756a || f15 - f13 > f16) ? 0.0f : f13 - fMo31756a;
            } else {
                f10 = f15 - f17;
            }
            c25641z0.mo31896o(c25641z0.mo31756a() + f10);
            this.f34798d = c6544d;
        }
        c25641z0.mo31896o(C23539j.m29859g(c25641z0.mo31756a(), 0.0f, f11));
        this.f34797c.mo31949f(i10);
    }

    public /* synthetic */ C9610J1(EnumC4150D0 enumC4150D0) {
        this(enumC4150D0, 0.0f);
    }

    public C9610J1() {
        this(EnumC4150D0.Vertical);
    }
}
