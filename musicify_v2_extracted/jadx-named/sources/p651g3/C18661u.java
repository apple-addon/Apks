package p651g3;

import kotlin.jvm.internal.C19981l;
import p480X2.InterfaceC7616s;

/* JADX INFO: renamed from: g3.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18661u implements InterfaceC7616s.b {

    /* JADX INFO: renamed from: a */
    public final C18659s f60139a;

    /* JADX INFO: renamed from: b */
    public final C18659s f60140b;

    /* JADX INFO: renamed from: c */
    public final C18659s f60141c;

    /* JADX INFO: renamed from: d */
    public final C18659s f60142d;

    /* JADX INFO: renamed from: e */
    public final C18659s f60143e;

    /* JADX INFO: renamed from: f */
    public final C18659s f60144f;

    public C18661u() {
        this(null, null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18661u)) {
            return false;
        }
        C18661u c18661u = (C18661u) obj;
        return C19981l.m26521c(this.f60139a, c18661u.f60139a) && C19981l.m26521c(this.f60140b, c18661u.f60140b) && C19981l.m26521c(this.f60141c, c18661u.f60141c) && C19981l.m26521c(this.f60142d, c18661u.f60142d) && C19981l.m26521c(this.f60143e, c18661u.f60143e) && C19981l.m26521c(this.f60144f, c18661u.f60144f);
    }

    public final int hashCode() {
        return this.f60144f.hashCode() + ((this.f60143e.hashCode() + ((this.f60142d.hashCode() + ((this.f60141c.hashCode() + ((this.f60140b.hashCode() + (this.f60139a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PaddingModifier(left=" + this.f60139a + ", start=" + this.f60140b + ", top=" + this.f60141c + ", right=" + this.f60142d + ", end=" + this.f60143e + ", bottom=" + this.f60144f + ')';
    }

    public C18661u(C18659s c18659s, C18659s c18659s2, C18659s c18659s3, C18659s c18659s4, C18659s c18659s5, C18659s c18659s6) {
        this.f60139a = c18659s;
        this.f60140b = c18659s2;
        this.f60141c = c18659s3;
        this.f60142d = c18659s4;
        this.f60143e = c18659s5;
        this.f60144f = c18659s6;
    }

    public /* synthetic */ C18661u(C18659s c18659s, C18659s c18659s2, C18659s c18659s3, C18659s c18659s4, int i10) {
        this(new C18659s(0.0f, 3), (i10 & 2) != 0 ? new C18659s(0.0f, 3) : c18659s, (i10 & 4) != 0 ? new C18659s(0.0f, 3) : c18659s2, new C18659s(0.0f, 3), (i10 & 16) != 0 ? new C18659s(0.0f, 3) : c18659s3, (i10 & 32) != 0 ? new C18659s(0.0f, 3) : c18659s4);
    }
}
