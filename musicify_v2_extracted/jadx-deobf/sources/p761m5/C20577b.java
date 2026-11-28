package p761m5;

import android.os.Bundle;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;
import p170I.C2162x0;
import p371Re.C5173M;
import p728k5.InterfaceC19679e;

/* JADX INFO: renamed from: m5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20577b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19679e f66748a;

    /* JADX INFO: renamed from: b */
    public final C2162x0 f66749b;

    /* JADX INFO: renamed from: c */
    public final C5173M f66750c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f66751d;

    /* JADX INFO: renamed from: e */
    public boolean f66752e;

    /* JADX INFO: renamed from: f */
    public Bundle f66753f;

    /* JADX INFO: renamed from: g */
    public boolean f66754g;

    /* JADX INFO: renamed from: h */
    public boolean f66755h;

    public C20577b(InterfaceC19679e owner, C2162x0 c2162x0) {
        C19981l.m26525g(owner, "owner");
        this.f66748a = owner;
        this.f66749b = c2162x0;
        this.f66750c = new C5173M(7);
        this.f66751d = new LinkedHashMap();
        this.f66755h = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m27123a() {
        InterfaceC19679e interfaceC19679e = this.f66748a;
        if (interfaceC19679e.getLifecycle().mo12770b() != AbstractC9187u.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.f66752e) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        this.f66749b.invoke();
        interfaceC19679e.getLifecycle().mo12769a(new InterfaceC9129A() { // from class: m5.a
            @Override // androidx.lifecycle.InterfaceC9129A
            /* JADX INFO: renamed from: i */
            public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
                AbstractC9187u.a aVar2 = AbstractC9187u.a.ON_START;
                C20577b c20577b = this.f66747a;
                if (aVar == aVar2) {
                    c20577b.f66755h = true;
                } else if (aVar == AbstractC9187u.a.ON_STOP) {
                    c20577b.f66755h = false;
                }
            }
        });
        this.f66752e = true;
    }
}
