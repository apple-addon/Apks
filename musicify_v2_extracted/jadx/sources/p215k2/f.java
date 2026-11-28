package p215k2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.lifecycle.D;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p468x2.E;
import p468x2.InterfaceC6763g;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lk2/f;", "Landroid/app/Activity;", "Landroidx/lifecycle/C;", "Lx2/g;", "<init>", "()V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class f extends Activity implements C, InterfaceC6763g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f61764a = new D(this);

    public void H(Intent intent) {
        navigateUpTo(intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent event) {
        l.g(event, "event");
        l.f(getWindow().getDecorView(), "window.decorView");
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        return super.dispatchKeyEvent(event);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent event) {
        l.g(event, "event");
        l.f(getWindow().getDecorView(), "window.decorView");
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        return super.dispatchKeyShortcutEvent(event);
    }

    public void f(int i10, int i11, Intent intent) {
        onActivityResult(i10, i11, intent);
    }

    public AbstractC2922u getLifecycle() {
        return this.f61764a;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i10 = androidx.lifecycle.Q.f31493a;
        androidx.lifecycle.Q.a.b(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        l.g(outState, "outState");
        this.f61764a.i(AbstractC2922u.b.CREATED);
        super.onSaveInstanceState(outState);
    }
}
