package p218k5;

import android.os.Bundle;
import androidx.lifecycle.r;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p256m5.b f61874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p218k5.a.C0736a f61875b;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(e eVar);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        Bundle a();
    }

    public c(p256m5.b bVar) {
        this.f61874a = bVar;
    }

    public final Bundle a(String key) {
        l.g(key, "key");
        p256m5.b bVar = this.f61874a;
        if (!bVar.f65103g) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle = bVar.f65102f;
        if (bundle == null) {
            return null;
        }
        Bundle bundleB = bundle.containsKey(key) ? p218k5.b.b(key, bundle) : null;
        bundle.remove(key);
        if (bundle.isEmpty()) {
            bVar.f65102f = null;
        }
        return bundleB;
    }

    public final b b() {
        b bVar;
        p256m5.b bVar2 = this.f61874a;
        synchronized (bVar2.f65099c) {
            Iterator it = bVar2.f65100d.entrySet().iterator();
            do {
                bVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                b bVar3 = (b) entry.getValue();
                if (l.c(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    bVar = bVar3;
                }
            } while (bVar == null);
        }
        return bVar;
    }

    public final void c(String str, b provider) {
        l.g(provider, "provider");
        p256m5.b bVar = this.f61874a;
        synchronized (bVar.f65099c) {
            if (bVar.f65100d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            bVar.f65100d.put(str, provider);
            Unit unit = Unit.f62964a;
        }
    }

    public final void d() {
        if (!this.f61874a.f65104h) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        p218k5.a.C0736a c0736a = this.f61875b;
        if (c0736a == null) {
            c0736a = new p218k5.a.C0736a(this);
        }
        this.f61875b = c0736a;
        try {
            r.a.class.getDeclaredConstructor(new Class[0]);
            p218k5.a.C0736a c0736a2 = this.f61875b;
            if (c0736a2 != null) {
                c0736a2.f61873a.add(r.a.class.getName());
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + r.a.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }
}
