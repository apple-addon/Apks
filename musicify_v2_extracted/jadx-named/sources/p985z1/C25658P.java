package p985z1;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p118F9.C1363i;
import p118F9.C1364j;
import p170I.C2084W;
import p195J3.C2448C;
import p214K1.C3083o;
import p295O1.C4287a;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;

/* JADX INFO: renamed from: z1.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25658P {

    /* JADX INFO: renamed from: a */
    public final C25672c f88221a;

    /* JADX INFO: renamed from: b */
    public final C25665X f88222b;

    /* JADX INFO: renamed from: c */
    public final List<C25672c.d<C25643A>> f88223c;

    /* JADX INFO: renamed from: d */
    public final int f88224d;

    /* JADX INFO: renamed from: e */
    public final boolean f88225e;

    /* JADX INFO: renamed from: f */
    public final int f88226f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC4289c f88227g;

    /* JADX INFO: renamed from: h */
    public final EnumC4300n f88228h;

    /* JADX INFO: renamed from: i */
    public final AbstractC0751f.a f88229i;

    /* JADX INFO: renamed from: j */
    public final long f88230j;

    public C25658P() {
        throw null;
    }

    public C25658P(C25672c c25672c, C25665X c25665x, List list, int i10, boolean z10, int i11, InterfaceC4289c interfaceC4289c, EnumC4300n enumC4300n, AbstractC0751f.a aVar, long j10) {
        this.f88221a = c25672c;
        this.f88222b = c25665x;
        this.f88223c = list;
        this.f88224d = i10;
        this.f88225e = z10;
        this.f88226f = i11;
        this.f88227g = interfaceC4289c;
        this.f88228h = enumC4300n;
        this.f88229i = aVar;
        this.f88230j = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25658P)) {
            return false;
        }
        C25658P c25658p = (C25658P) obj;
        return C19981l.m26521c(this.f88221a, c25658p.f88221a) && C19981l.m26521c(this.f88222b, c25658p.f88222b) && C19981l.m26521c(this.f88223c, c25658p.f88223c) && this.f88224d == c25658p.f88224d && this.f88225e == c25658p.f88225e && this.f88226f == c25658p.f88226f && C19981l.m26521c(this.f88227g, c25658p.f88227g) && this.f88228h == c25658p.f88228h && C19981l.m26521c(this.f88229i, c25658p.f88229i) && C4287a.m6447b(this.f88230j, c25658p.f88230j);
    }

    public final int hashCode() {
        return Long.hashCode(this.f88230j) + ((this.f88229i.hashCode() + ((this.f88228h.hashCode() + ((this.f88227g.hashCode() + C2084W.m3470a(this.f88226f, C1364j.m2296b((C1363i.m2293d(C2448C.m3854c(this.f88221a.hashCode() * 31, 31, this.f88222b), 31, this.f88223c) + this.f88224d) * 31, 31, this.f88225e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TextLayoutInput(text=" + ((Object) this.f88221a) + ", style=" + this.f88222b + ", placeholders=" + this.f88223c + ", maxLines=" + this.f88224d + ", softWrap=" + this.f88225e + ", overflow=" + ((Object) C3083o.m4899a(this.f88226f)) + ", density=" + this.f88227g + ", layoutDirection=" + this.f88228h + ", fontFamilyResolver=" + this.f88229i + ", constraints=" + ((Object) C4287a.m6456k(this.f88230j)) + ')';
    }
}
