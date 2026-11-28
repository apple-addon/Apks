package p844r3;

import bi.C10056H;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p355Qj.InterfaceC4871j0;

/* JADX INFO: renamed from: r3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C22910b {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f76391a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f76392b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f76393c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f76394d;

    /* JADX INFO: renamed from: e */
    public final C22909a f76395e;

    public C22910b(Map<String, ? extends Object> initialState) {
        C19981l.m26525g(initialState, "initialState");
        this.f76391a = C10056H.m14321B(initialState);
        this.f76392b = new LinkedHashMap();
        this.f76393c = new LinkedHashMap();
        this.f76394d = new LinkedHashMap();
        this.f76395e = new C22909a(this);
    }

    /* JADX INFO: renamed from: a */
    public final <T> void m29235a(String key, T t9) {
        C19981l.m26525g(key, "key");
        this.f76391a.put(key, t9);
        InterfaceC4871j0 interfaceC4871j0 = (InterfaceC4871j0) this.f76393c.get(key);
        if (interfaceC4871j0 != null) {
            interfaceC4871j0.setValue(t9);
        }
        InterfaceC4871j0 interfaceC4871j1 = (InterfaceC4871j0) this.f76394d.get(key);
        if (interfaceC4871j1 != null) {
            interfaceC4871j1.setValue(t9);
        }
    }
}
