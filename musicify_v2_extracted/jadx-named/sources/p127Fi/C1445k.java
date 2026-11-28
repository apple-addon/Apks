package p127Fi;

import ai.C8535l;
import ai.EnumC8536m;
import dj.C18164c;
import dj.C18167f;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p106Ei.InterfaceC1133b0;
import p699ij.AbstractC19227g;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: Fi.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1445k implements InterfaceC1436b {

    /* JADX INFO: renamed from: a */
    public final AbstractC0422m f4473a;

    /* JADX INFO: renamed from: b */
    public final C18164c f4474b;

    /* JADX INFO: renamed from: c */
    public final Map<C18167f, AbstractC19227g<?>> f4475c;

    /* JADX INFO: renamed from: d */
    public final Object f4476d;

    public C1445k(AbstractC0422m builtIns, C18164c fqName, Map map) {
        C19981l.m26525g(builtIns, "builtIns");
        C19981l.m26525g(fqName, "fqName");
        this.f4473a = builtIns;
        this.f4474b = fqName;
        this.f4475c = map;
        this.f4476d = C8535l.m11030a(EnumC8536m.PUBLICATION, new C1444j(this, 0));
    }

    @Override // p127Fi.InterfaceC1436b
    /* JADX INFO: renamed from: a */
    public final Map<C18167f, AbstractC19227g<?>> mo2472a() {
        return this.f4475c;
    }

    @Override // p127Fi.InterfaceC1436b
    /* JADX INFO: renamed from: c */
    public final C18164c mo2473c() {
        return this.f4474b;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
    @Override // p127Fi.InterfaceC1436b
    public final AbstractC23607z getType() {
        Object value = this.f4476d.getValue();
        C19981l.m26524f(value, "getValue(...)");
        return (AbstractC23607z) value;
    }

    @Override // p127Fi.InterfaceC1436b
    /* JADX INFO: renamed from: h */
    public final InterfaceC1133b0 mo2474h() {
        return InterfaceC1133b0.f3439a;
    }
}
