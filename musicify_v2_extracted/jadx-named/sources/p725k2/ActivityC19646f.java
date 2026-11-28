package p725k2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9134D;
import androidx.lifecycle.FragmentC9147Q;
import androidx.lifecycle.InterfaceC9131C;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.InterfaceC24885g;

/* JADX INFO: renamed from: k2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m26487d2 = {"Lk2/f;", "Landroid/app/Activity;", "Landroidx/lifecycle/C;", "Lx2/g;", "<init>", "()V", "core_release"}, m26488k = 1, m26489mv = {1, 8, 0}, m26491xi = 48)
public class ActivityC19646f extends Activity implements InterfaceC9131C, InterfaceC24885g {

    /* JADX INFO: renamed from: a */
    public final C9134D f63366a = new C9134D(this);

    /* JADX INFO: renamed from: H */
    public void mo15962H(Intent intent) {
        navigateUpTo(intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent event) {
        C19981l.m26525g(event, "event");
        C19981l.m26524f(getWindow().getDecorView(), "window.decorView");
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        return super.dispatchKeyEvent(event);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent event) {
        C19981l.m26525g(event, "event");
        C19981l.m26524f(getWindow().getDecorView(), "window.decorView");
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        return super.dispatchKeyShortcutEvent(event);
    }

    /* JADX INFO: renamed from: f */
    public void m26214f(int i10, int i11, Intent intent) {
        onActivityResult(i10, i11, intent);
    }

    public AbstractC9187u getLifecycle() {
        return this.f63366a;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i10 = FragmentC9147Q.f31958a;
        FragmentC9147Q.a.m12789b(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        this.f63366a.m12777i(AbstractC9187u.b.CREATED);
        super.onSaveInstanceState(outState);
    }
}
