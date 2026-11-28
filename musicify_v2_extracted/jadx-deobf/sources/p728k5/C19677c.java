package p728k5;

import android.os.Bundle;
import androidx.lifecycle.C9184r;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p761m5.C20577b;

/* JADX INFO: renamed from: k5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19677c {

    /* JADX INFO: renamed from: a */
    public final C20577b f63478a;

    /* JADX INFO: renamed from: b */
    public C19675a.a f63479b;

    /* JADX INFO: renamed from: k5.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo12822a(InterfaceC19679e interfaceC19679e);
    }

    /* JADX INFO: renamed from: k5.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        Bundle mo12148a();
    }

    public C19677c(C20577b c20577b) {
        this.f63478a = c20577b;
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m26258a(String key) {
        C19981l.m26525g(key, "key");
        C20577b c20577b = this.f63478a;
        if (!c20577b.f66754g) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle = c20577b.f66753f;
        if (bundle == null) {
            return null;
        }
        Bundle bundleM26254b = bundle.containsKey(key) ? C19676b.m26254b(key, bundle) : null;
        bundle.remove(key);
        if (bundle.isEmpty()) {
            c20577b.f66753f = null;
        }
        return bundleM26254b;
    }

    /* JADX INFO: renamed from: b */
    public final b m26259b() {
        b bVar;
        C20577b c20577b = this.f63478a;
        synchronized (c20577b.f66750c) {
            Iterator it = c20577b.f66751d.entrySet().iterator();
            do {
                bVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                b bVar2 = (b) entry.getValue();
                if (C19981l.m26521c(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    bVar = bVar2;
                }
            } while (bVar == null);
        }
        return bVar;
    }

    /* JADX INFO: renamed from: c */
    public final void m26260c(String str, b provider) {
        C19981l.m26525g(provider, "provider");
        C20577b c20577b = this.f63478a;
        synchronized (c20577b.f66750c) {
            if (c20577b.f66751d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            c20577b.f66751d.put(str, provider);
            Unit unit = Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m26261d() {
        if (!this.f63478a.f66755h) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        C19675a.a aVar = this.f63479b;
        if (aVar == null) {
            aVar = new C19675a.a(this);
        }
        this.f63479b = aVar;
        try {
            C9184r.a.class.getDeclaredConstructor(new Class[0]);
            C19675a.a aVar2 = this.f63479b;
            if (aVar2 != null) {
                aVar2.f63477a.add(C9184r.a.class.getName());
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + C9184r.a.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }
}
