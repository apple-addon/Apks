package p785o0;

import ai.C8531h;
import android.os.Trace;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p067D1.AbstractC0751f;
import p067D1.C0752g;
import p116F7.C1330m;
import p118F9.C1364j;
import p179I8.C2316a;
import p195J3.C2448C;
import p214K1.C3077i;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p356R.C4907d;
import p377S.C5591g0;
import p377S.C5627s0;
import p424U5.C6623G;
import p438V0.AbstractC7014v;
import p438V0.C6989e0;
import p438V0.C7017y;
import p438V0.InterfaceC6957C;
import p438V0.InterfaceC7016x;
import p478X0.AbstractC7569f;
import p478X0.C7572i;
import p558b0.C9697l1;
import p757m1.AbstractC20556y0;
import p757m1.C20509b;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20547u;
import p786o1.AbstractC20970L;
import p786o1.C20962H;
import p786o1.C21008k;
import p786o1.InterfaceC20950B;
import p786o1.InterfaceC20961G0;
import p786o1.InterfaceC21022r;
import p921w1.C24245D;
import p921w1.C24249H;
import p921w1.C24252K;
import p921w1.C24260a;
import p921w1.C24275p;
import p921w1.InterfaceC24253L;
import p985z1.C25654L;
import p985z1.C25665X;
import p985z1.C25670b;
import p985z1.C25672c;
import p985z1.InterfaceC25692w;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: o0.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20947q extends InterfaceC4280i.c implements InterfaceC20950B, InterfaceC21022r, InterfaceC20961G0 {

    /* JADX INFO: renamed from: L */
    public String f68097L;

    /* JADX INFO: renamed from: M */
    public C25665X f68098M;

    /* JADX INFO: renamed from: Q */
    public AbstractC0751f.a f68099Q;

    /* JADX INFO: renamed from: T */
    public int f68100T;

    /* JADX INFO: renamed from: U */
    public boolean f68101U;

    /* JADX INFO: renamed from: V */
    public int f68102V;

    /* JADX INFO: renamed from: W */
    public int f68103W;

    /* JADX INFO: renamed from: X */
    public InterfaceC6957C f68104X;

    /* JADX INFO: renamed from: Y */
    public HashMap f68105Y;

    /* JADX INFO: renamed from: Z */
    public C20936f f68106Z;

    /* JADX INFO: renamed from: a0 */
    public C0752g f68107a0;

    /* JADX INFO: renamed from: b0 */
    public a f68108b0;

    /* JADX INFO: renamed from: o0.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f68109a;

        /* JADX INFO: renamed from: b */
        public String f68110b;

        /* JADX INFO: renamed from: c */
        public boolean f68111c = false;

        /* JADX INFO: renamed from: d */
        public C20936f f68112d = null;

        public a(String str, String str2) {
            this.f68109a = str;
            this.f68110b = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f68109a, aVar.f68109a) && C19981l.m26521c(this.f68110b, aVar.f68110b) && this.f68111c == aVar.f68111c && C19981l.m26521c(this.f68112d, aVar.f68112d);
        }

        public final int hashCode() {
            int iM2296b = C1364j.m2296b(C2448C.m3853a(this.f68109a.hashCode() * 31, 31, this.f68110b), 31, this.f68111c);
            C20936f c20936f = this.f68112d;
            return iM2296b + (c20936f == null ? 0 : c20936f.hashCode());
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("TextSubstitution(layoutCache=");
            sb2.append(this.f68112d);
            sb2.append(", isShowingSubstitution=");
            return C2316a.m3648a(sb2, this.f68111c, ')');
        }
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: I0 */
    public final void mo4787I0(InterfaceC24253L interfaceC24253L) {
        C0752g c0752g = this.f68107a0;
        if (c0752g == null) {
            c0752g = new C0752g(this, 7);
            this.f68107a0 = c0752g;
        }
        C25672c c25672c = new C25672c(this.f68097L);
        InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
        interfaceC24253L.mo11527d(C24245D.f81874B, C0354c.m568l(c25672c));
        a aVar = this.f68108b0;
        if (aVar != null) {
            boolean z10 = aVar.f68111c;
            C24252K<Boolean> c24252k = C24245D.f81876D;
            InterfaceC23823l<Object>[] interfaceC23823lArr2 = C24249H.f81936a;
            InterfaceC23823l<Object> interfaceC23823l = interfaceC23823lArr2[17];
            interfaceC24253L.mo11527d(c24252k, Boolean.valueOf(z10));
            C25672c c25672c2 = new C25672c(aVar.f68110b);
            C24252K<C25672c> c24252k2 = C24245D.f81875C;
            InterfaceC23823l<Object> interfaceC23823l2 = interfaceC23823lArr2[16];
            interfaceC24253L.mo11527d(c24252k2, c25672c2);
        }
        interfaceC24253L.mo11527d(C24275p.f81989l, new C24260a(null, new C5591g0(this, 7)));
        interfaceC24253L.mo11527d(C24275p.f81990m, new C24260a(null, new C6623G(this, 11)));
        interfaceC24253L.mo11527d(C24275p.f81991n, new C24260a(null, new C1330m(this, 13)));
        C24249H.m30462b(interfaceC24253L, c0752g);
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: h */
    public final int mo3007h(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        C20936f c20936fM27541r2;
        a aVar = this.f68108b0;
        if (aVar == null) {
            c20936fM27541r2 = m27541r2();
        } else {
            if (!aVar.f68111c) {
                aVar = null;
            }
            if (aVar == null || (c20936fM27541r2 = aVar.f68112d) == null) {
                c20936fM27541r2 = m27541r2();
            }
        }
        c20936fM27541r2.m27532d(abstractC20970L);
        return C9697l1.m14029a(c20936fM27541r2.m27533e(abstractC20970L.getLayoutDirection()).mo3108c());
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0016  */
    @Override // p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: i */
    public final void mo4790i(C20962H c20962h) {
        C20936f c20936fM27541r2;
        if (this.f14548H) {
            a aVar = this.f68108b0;
            if (aVar == null) {
                c20936fM27541r2 = m27541r2();
            } else {
                if (!aVar.f68111c) {
                    aVar = null;
                }
                if (aVar == null || (c20936fM27541r2 = aVar.f68112d) == null) {
                    c20936fM27541r2 = m27541r2();
                }
            }
            C25670b c25670b = c20936fM27541r2.f68014j;
            if (c25670b == null) {
                C4907d.m7140b("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=" + this.f68106Z + ", textSubstitution=" + this.f68108b0 + ')');
                throw new C8531h();
            }
            InterfaceC7016x interfaceC7016xM10019a = c20962h.f68192a.f25710b.m10019a();
            boolean z10 = c20936fM27541r2.f68015k;
            if (z10) {
                long j10 = c20936fM27541r2.f68016l;
                interfaceC7016xM10019a.save();
                interfaceC7016xM10019a.mo9411f(0.0f, 0.0f, (int) (j10 >> 32), (int) (j10 & 4294967295L), 1);
            }
            try {
                C25654L c25654l = this.f68098M.f88249a;
                C3077i c3077i = c25654l.f88210m;
                if (c3077i == null) {
                    c3077i = C3077i.f9987b;
                }
                C3077i c3077i2 = c3077i;
                C6989e0 c6989e0 = c25654l.f88211n;
                if (c6989e0 == null) {
                    c6989e0 = C6989e0.f23546d;
                }
                C6989e0 c6989e1 = c6989e0;
                AbstractC7569f abstractC7569f = c25654l.f88213p;
                if (abstractC7569f == null) {
                    abstractC7569f = C7572i.f25725a;
                }
                AbstractC7569f abstractC7569f2 = abstractC7569f;
                AbstractC7014v abstractC7014vMo4890d = c25654l.f88198a.mo4890d();
                if (abstractC7014vMo4890d != null) {
                    c25670b.m32011l(interfaceC7016xM10019a, abstractC7014vMo4890d, this.f68098M.f88249a.f88198a.getAlpha(), c6989e1, c3077i2, abstractC7569f2);
                } else {
                    InterfaceC6957C interfaceC6957C = this.f68104X;
                    long jMo9332a = interfaceC6957C != null ? interfaceC6957C.mo9332a() : C7017y.f23612i;
                    if (jMo9332a == 16) {
                        jMo9332a = this.f68098M.m31996b() != 16 ? this.f68098M.m31996b() : C7017y.f23605b;
                    }
                    c25670b.m32010k(interfaceC7016xM10019a, jMo9332a, c6989e1, c3077i2, abstractC7569f2);
                }
            } finally {
                if (z10) {
                    interfaceC7016xM10019a.mo9412g();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: k */
    public final int mo3008k(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        C20936f c20936fM27541r2;
        a aVar = this.f68108b0;
        if (aVar == null) {
            c20936fM27541r2 = m27541r2();
        } else {
            if (!aVar.f68111c) {
                aVar = null;
            }
            if (aVar == null || (c20936fM27541r2 = aVar.f68112d) == null) {
                c20936fM27541r2 = m27541r2();
            }
        }
        c20936fM27541r2.m27532d(abstractC20970L);
        return c20936fM27541r2.m27529a(i10, abstractC20970L.getLayoutDirection());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: n */
    public final int mo3009n(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        C20936f c20936fM27541r2;
        a aVar = this.f68108b0;
        if (aVar == null) {
            c20936fM27541r2 = m27541r2();
        } else {
            if (!aVar.f68111c) {
                aVar = null;
            }
            if (aVar == null || (c20936fM27541r2 = aVar.f68112d) == null) {
                c20936fM27541r2 = m27541r2();
            }
        }
        c20936fM27541r2.m27532d(abstractC20970L);
        return c20936fM27541r2.m27529a(i10, abstractC20970L.getLayoutDirection());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0015 A[Catch: all -> 0x0092, TryCatch #0 {all -> 0x0092, blocks: (B:3:0x0005, B:5:0x0009, B:10:0x0011, B:13:0x0019, B:15:0x0028, B:16:0x002b, B:18:0x0036, B:20:0x0042, B:21:0x0049, B:22:0x006b, B:12:0x0015), top: B:28:0x0005 }] */
    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        C20936f c20936fM27541r2;
        Trace.beginSection("TextStringSimpleNode::measure");
        try {
            a aVar = this.f68108b0;
            if (aVar == null) {
                c20936fM27541r2 = m27541r2();
            } else {
                if (!aVar.f68111c) {
                    aVar = null;
                }
                if (aVar == null || (c20936fM27541r2 = aVar.f68112d) == null) {
                    c20936fM27541r2 = m27541r2();
                }
            }
            c20936fM27541r2.m27532d(interfaceC20514d0);
            boolean zM27530b = c20936fM27541r2.m27530b(j10, interfaceC20514d0.getLayoutDirection());
            InterfaceC25692w interfaceC25692w = c20936fM27541r2.f68018n;
            if (interfaceC25692w != null) {
                interfaceC25692w.mo3106a();
            }
            Unit unit = Unit.f64582a;
            C25670b c25670b = c20936fM27541r2.f68014j;
            C19981l.m26522d(c25670b);
            long j11 = c20936fM27541r2.f68016l;
            if (zM27530b) {
                C21008k.m27768e(this, 2).m27717C1();
                HashMap map = this.f68105Y;
                if (map == null) {
                    map = new HashMap(2);
                    this.f68105Y = map;
                }
                map.put(C20509b.f66602a, Integer.valueOf(Math.round(c25670b.m32002c())));
                map.put(C20509b.f66603b, Integer.valueOf(Math.round(c25670b.m32005f())));
            }
            int i10 = (int) (j11 >> 32);
            int i11 = (int) (j11 & 4294967295L);
            AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(C4287a.a.m6458b(i10, i10, i11, i11));
            HashMap map2 = this.f68105Y;
            C19981l.m26522d(map2);
            return interfaceC20514d0.mo9770G0(i10, i11, map2, new C5627s0(1, abstractC20556y0Mo27057z));
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: r2 */
    public final C20936f m27541r2() {
        if (this.f68106Z == null) {
            this.f68106Z = new C20936f(this.f68097L, this.f68098M, this.f68099Q, this.f68100T, this.f68101U, this.f68102V, this.f68103W);
        }
        C20936f c20936f = this.f68106Z;
        C19981l.m26522d(c20936f);
        return c20936f;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: s */
    public final int mo3010s(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        C20936f c20936fM27541r2;
        a aVar = this.f68108b0;
        if (aVar == null) {
            c20936fM27541r2 = m27541r2();
        } else {
            if (!aVar.f68111c) {
                aVar = null;
            }
            if (aVar == null || (c20936fM27541r2 = aVar.f68112d) == null) {
                c20936fM27541r2 = m27541r2();
            }
        }
        c20936fM27541r2.m27532d(abstractC20970L);
        return C9697l1.m14029a(c20936fM27541r2.m27533e(abstractC20970L.getLayoutDirection()).mo3107b());
    }
}
