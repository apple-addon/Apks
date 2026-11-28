package p609e;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: e.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18208s {

    /* JADX INFO: renamed from: a */
    public final Object f58549a;

    /* JADX INFO: renamed from: b */
    public boolean f58550b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f58551c;

    public C18208s(ActivityC18198i.d executor, C18201l c18201l) {
        C19981l.m26525g(executor, "executor");
        this.f58549a = new Object();
        this.f58551c = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m24225a() {
        synchronized (this.f58549a) {
            try {
                this.f58550b = true;
                Iterator it = this.f58551c.iterator();
                while (it.hasNext()) {
                    ((InterfaceC21222a) it.next()).invoke();
                }
                this.f58551c.clear();
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
