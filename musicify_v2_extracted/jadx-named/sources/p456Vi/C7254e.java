package p456Vi;

import dj.C18164c;
import dj.C18167f;
import java.util.Map;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1138e;
import p127Fi.InterfaceC1436b;
import p699ij.AbstractC19227g;
import p738kj.C19955d;
import p903uj.AbstractC23607z;
import p938wj.C24724l;

/* JADX INFO: renamed from: Vi.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7254e implements InterfaceC1436b {

    /* JADX INFO: renamed from: a */
    public static final C7254e f24627a = new C7254e();

    @Override // p127Fi.InterfaceC1436b
    /* JADX INFO: renamed from: a */
    public final Map<C18167f, AbstractC19227g<?>> mo2472a() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // p127Fi.InterfaceC1436b
    /* JADX INFO: renamed from: c */
    public final C18164c mo2473c() {
        InterfaceC1138e interfaceC1138eM26450d = C19955d.m26450d(this);
        if (interfaceC1138eM26450d != null) {
            if (C24724l.m30719f(interfaceC1138eM26450d)) {
                interfaceC1138eM26450d = null;
            }
            if (interfaceC1138eM26450d != null) {
                return C19955d.m26449c(interfaceC1138eM26450d);
            }
        }
        return null;
    }

    @Override // p127Fi.InterfaceC1436b
    public final AbstractC23607z getType() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // p127Fi.InterfaceC1436b
    /* JADX INFO: renamed from: h */
    public final InterfaceC1133b0 mo2474h() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    public final String toString() {
        return "[EnhancedType]";
    }
}
