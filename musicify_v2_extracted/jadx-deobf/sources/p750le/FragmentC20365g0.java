package p750le;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: le.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class FragmentC20365g0 extends Fragment implements InterfaceC20364g {

    /* JADX INFO: renamed from: b */
    public static final WeakHashMap f66065b = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public final C20367h0 f66066a = new C20367h0();

    @Override // p750le.InterfaceC20364g
    /* JADX INFO: renamed from: D */
    public final C20362f mo26834D() {
        return (C20362f) C20379s.class.cast(this.f66066a.f66072a.get("ConnectionlessLifecycleHelper"));
    }

    @Override // p750le.InterfaceC20364g
    /* JADX INFO: renamed from: J0 */
    public final Activity mo26835J0() {
        return getActivity();
    }

    @Override // p750le.InterfaceC20364g
    /* JADX INFO: renamed from: L */
    public final void mo26836L(C20379s c20379s) {
        this.f66066a.m26837a(c20379s);
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = this.f66066a.f66072a.values().iterator();
        while (it.hasNext()) {
            ((C20362f) it.next()).getClass();
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        Iterator it = this.f66066a.f66072a.values().iterator();
        while (it.hasNext()) {
            ((C20362f) it.next()).mo26818b(i10, i11, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f66066a.m26838b(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C20367h0 c20367h0 = this.f66066a;
        c20367h0.f66073b = 5;
        Iterator it = c20367h0.f66072a.values().iterator();
        while (it.hasNext()) {
            ((C20362f) it.next()).getClass();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        C20367h0 c20367h0 = this.f66066a;
        c20367h0.f66073b = 3;
        Iterator it = c20367h0.f66072a.values().iterator();
        while (it.hasNext()) {
            ((C20362f) it.next()).mo26831d();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f66066a.m26839c(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        C20367h0 c20367h0 = this.f66066a;
        c20367h0.f66073b = 2;
        Iterator it = c20367h0.f66072a.values().iterator();
        while (it.hasNext()) {
            ((C20362f) it.next()).mo26832f();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        C20367h0 c20367h0 = this.f66066a;
        c20367h0.f66073b = 4;
        Iterator it = c20367h0.f66072a.values().iterator();
        while (it.hasNext()) {
            ((C20362f) it.next()).mo26833g();
        }
    }
}
