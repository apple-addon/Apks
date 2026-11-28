package p256m5;

import I.C1273x0;
import Re.M;
import android.os.Bundle;
import androidx.lifecycle.A;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;
import p218k5.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f65097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1273x0 f65098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M f65099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f65100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f65101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bundle f65102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f65103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f65104h;

    public b(e owner, C1273x0 c1273x0) {
        l.g(owner, "owner");
        this.f65097a = owner;
        this.f65098b = c1273x0;
        this.f65099c = new M(7);
        this.f65100d = new LinkedHashMap();
        this.f65104h = true;
    }

    public final void a() {
        e eVar = this.f65097a;
        if (eVar.getLifecycle().b() != AbstractC2922u.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.f65101e) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        this.f65098b.invoke();
        eVar.getLifecycle().a(new A() { // from class: m5.a
            @Override // androidx.lifecycle.A
            public final void i(C c10, AbstractC2922u.a aVar) {
                AbstractC2922u.a aVar2 = AbstractC2922u.a.ON_START;
                b bVar = this.f65096a;
                if (aVar == aVar2) {
                    bVar.f65104h = true;
                } else if (aVar == AbstractC2922u.a.ON_STOP) {
                    bVar.f65104h = false;
                }
            }
        });
        this.f65101e = true;
    }
}
