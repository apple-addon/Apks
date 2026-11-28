package p005A5;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C8978A;
import androidx.fragment.app.ComponentCallbacksC9028o;

/* JADX INFO: renamed from: A5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0067c extends AbstractC8989G.m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ComponentCallbacksC9028o f281a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FrameLayout f282b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC0066b f283c;

    public C0067c(AbstractC0066b abstractC0066b, ComponentCallbacksC9028o componentCallbacksC9028o, FrameLayout frameLayout) {
        this.f283c = abstractC0066b;
        this.f281a = componentCallbacksC9028o;
        this.f282b = frameLayout;
    }

    @Override // androidx.fragment.app.AbstractC8989G.m
    /* JADX INFO: renamed from: g */
    public final void mo214g(AbstractC8989G abstractC8989G, ComponentCallbacksC9028o componentCallbacksC9028o, View view, Bundle bundle) {
        if (componentCallbacksC9028o == this.f281a) {
            C8978A c8978a = abstractC8989G.f31351n;
            synchronized (c8978a.f31305a) {
                try {
                    int size = c8978a.f31305a.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (c8978a.f31305a.get(i10).f31307a == this) {
                            c8978a.f31305a.remove(i10);
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            AbstractC0066b abstractC0066b = this.f283c;
            FrameLayout frameLayout = this.f282b;
            abstractC0066b.getClass();
            AbstractC0066b.m188w(view, frameLayout);
        }
    }
}
