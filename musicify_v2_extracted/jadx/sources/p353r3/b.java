package p353r3;

import Qj.j0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.l;
import p042bi.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f74673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f74674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f74675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f74676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f74677e;

    public b(Map<String, ? extends Object> initialState) {
        l.g(initialState, "initialState");
        this.f74673a = H.B(initialState);
        this.f74674b = new LinkedHashMap();
        this.f74675c = new LinkedHashMap();
        this.f74676d = new LinkedHashMap();
        this.f74677e = new a(this);
    }

    public final <T> void a(String key, T t9) {
        l.g(key, "key");
        this.f74673a.put(key, t9);
        j0 j0Var = (j0) this.f74675c.get(key);
        if (j0Var != null) {
            j0Var.setValue(t9);
        }
        j0 j0Var2 = (j0) this.f74676d.get(key);
        if (j0Var2 != null) {
            j0Var2.setValue(t9);
        }
    }
}
