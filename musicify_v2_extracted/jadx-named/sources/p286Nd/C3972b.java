package p286Nd;

import java.util.HashMap;
import java.util.Map;
import p101Ed.EnumC1063e;
import p349Qd.InterfaceC4786a;

/* JADX INFO: renamed from: Nd.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3972b extends AbstractC3975e {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4786a f13552a;

    /* JADX INFO: renamed from: b */
    public final HashMap f13553b;

    public C3972b(InterfaceC4786a interfaceC4786a, HashMap map) {
        this.f13552a = interfaceC4786a;
        this.f13553b = map;
    }

    @Override // p286Nd.AbstractC3975e
    /* JADX INFO: renamed from: a */
    public final InterfaceC4786a mo6060a() {
        return this.f13552a;
    }

    @Override // p286Nd.AbstractC3975e
    /* JADX INFO: renamed from: c */
    public final Map<EnumC1063e, AbstractC3975e.a> mo6061c() {
        return this.f13553b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC3975e)) {
            return false;
        }
        AbstractC3975e abstractC3975e = (AbstractC3975e) obj;
        return this.f13552a.equals(abstractC3975e.mo6060a()) && this.f13553b.equals(abstractC3975e.mo6061c());
    }

    public final int hashCode() {
        return this.f13553b.hashCode() ^ ((this.f13552a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f13552a + ", values=" + this.f13553b + "}";
    }
}
