package p750le;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC9028o;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: le.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20369i0 extends ComponentCallbacksC9028o implements InterfaceC20364g {

    /* JADX INFO: renamed from: b */
    public static final WeakHashMap f66075b = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public final C20367h0 f66076a = new C20367h0();

    @Override // p750le.InterfaceC20364g
    /* JADX INFO: renamed from: D */
    public final C20362f mo26834D() {
        return (C20362f) C20379s.class.cast(this.f66076a.f66072a.get("ConnectionlessLifecycleHelper"));
    }

    @Override // p750le.InterfaceC20364g
    /* JADX INFO: renamed from: L */
    public final void mo26836L(C20379s c20379s) {
        this.f66076a.m26837a(c20379s);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = this.f66076a.f66072a.values().iterator();
        while (it.hasNext()) {
            ((C20362f) it.next()).getClass();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        Iterator it = this.f66076a.f66072a.values().iterator();
        while (it.hasNext()) {
            ((C20362f) it.next()).mo26818b(i10, i11, intent);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f66076a.m26838b(bundle);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        super.onDestroy();
        C20367h0 c20367h0 = this.f66076a;
        c20367h0.f66073b = 5;
        Iterator it = c20367h0.f66072a.values().iterator();
        while (it.hasNext()) {
            ((C20362f) it.next()).getClass();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        C20367h0 c20367h0 = this.f66076a;
        c20367h0.f66073b = 3;
        Iterator it = c20367h0.f66072a.values().iterator();
        while (it.hasNext()) {
            ((C20362f) it.next()).mo26831d();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f66076a.m26839c(bundle);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        C20367h0 c20367h0 = this.f66076a;
        c20367h0.f66073b = 2;
        Iterator it = c20367h0.f66072a.values().iterator();
        while (it.hasNext()) {
            ((C20362f) it.next()).mo26832f();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        C20367h0 c20367h0 = this.f66076a;
        c20367h0.f66073b = 4;
        Iterator it = c20367h0.f66072a.values().iterator();
        while (it.hasNext()) {
            ((C20362f) it.next()).mo26833g();
        }
    }
}
