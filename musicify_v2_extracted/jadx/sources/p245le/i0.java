package p245le;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC2867o;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 extends ComponentCallbacksC2867o implements InterfaceC5402g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f64431b = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f64432a = new h0();

    @Override // p245le.InterfaceC5402g
    public final C5401f D() {
        return (C5401f) C5413s.class.cast(this.f64432a.f64428a.get("ConnectionlessLifecycleHelper"));
    }

    @Override // p245le.InterfaceC5402g
    public final void L(C5413s c5413s) {
        this.f64432a.a(c5413s);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = this.f64432a.f64428a.values().iterator();
        while (it.hasNext()) {
            ((C5401f) it.next()).getClass();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        Iterator it = this.f64432a.f64428a.values().iterator();
        while (it.hasNext()) {
            ((C5401f) it.next()).b(i10, i11, intent);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f64432a.b(bundle);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        super.onDestroy();
        h0 h0Var = this.f64432a;
        h0Var.f64429b = 5;
        Iterator it = h0Var.f64428a.values().iterator();
        while (it.hasNext()) {
            ((C5401f) it.next()).getClass();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        h0 h0Var = this.f64432a;
        h0Var.f64429b = 3;
        Iterator it = h0Var.f64428a.values().iterator();
        while (it.hasNext()) {
            ((C5401f) it.next()).d();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f64432a.c(bundle);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        h0 h0Var = this.f64432a;
        h0Var.f64429b = 2;
        Iterator it = h0Var.f64428a.values().iterator();
        while (it.hasNext()) {
            ((C5401f) it.next()).f();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        h0 h0Var = this.f64432a;
        h0Var.f64429b = 4;
        Iterator it = h0Var.f64428a.values().iterator();
        while (it.hasNext()) {
            ((C5401f) it.next()).g();
        }
    }
}
