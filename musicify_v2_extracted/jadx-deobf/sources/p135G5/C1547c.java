package p135G5;

import kotlin.jvm.internal.C19981l;
import p114F5.C1280b;

/* JADX INFO: renamed from: G5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1547c implements InterfaceC1546b {

    /* JADX INFO: renamed from: a */
    public final C1280b f5061a;

    /* JADX INFO: renamed from: b */
    public final a f5062b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1546b.b f5063c;

    /* JADX INFO: renamed from: G5.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: b */
        public static final a f5064b = new a("FOLD");

        /* JADX INFO: renamed from: c */
        public static final a f5065c = new a("HINGE");

        /* JADX INFO: renamed from: a */
        public final String f5066a;

        public a(String str) {
            this.f5066a = str;
        }

        public final String toString() {
            return this.f5066a;
        }
    }

    public C1547c(C1280b c1280b, a aVar, InterfaceC1546b.b bVar) {
        this.f5061a = c1280b;
        this.f5062b = aVar;
        this.f5063c = bVar;
        if (c1280b.m2240b() == 0 && c1280b.m2239a() == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if (c1280b.f3890a != 0 && c1280b.f3891b != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    @Override // p135G5.InterfaceC1546b
    /* JADX INFO: renamed from: a */
    public final InterfaceC1546b.a mo2658a() {
        C1280b c1280b = this.f5061a;
        return c1280b.m2240b() > c1280b.m2239a() ? InterfaceC1546b.a.f5056c : InterfaceC1546b.a.f5055b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C1547c.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        C1547c c1547c = (C1547c) obj;
        return C19981l.m26521c(this.f5061a, c1547c.f5061a) && C19981l.m26521c(this.f5062b, c1547c.f5062b) && C19981l.m26521c(this.f5063c, c1547c.f5063c);
    }

    @Override // p135G5.InterfaceC1546b
    public final InterfaceC1546b.b getState() {
        return this.f5063c;
    }

    public final int hashCode() {
        return this.f5063c.hashCode() + ((this.f5062b.hashCode() + (this.f5061a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return C1547c.class.getSimpleName() + " { " + this.f5061a + ", type=" + this.f5062b + ", state=" + this.f5063c + " }";
    }
}
