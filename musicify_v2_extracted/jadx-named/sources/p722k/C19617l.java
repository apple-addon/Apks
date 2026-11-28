package p722k;

import android.view.View;
import java.util.WeakHashMap;
import p315P0.C4569o;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: k.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19617l extends C4569o {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LayoutInflaterFactory2C19613h f63258b;

    public C19617l(LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h) {
        super(11);
        this.f63258b = layoutInflaterFactory2C19613h;
    }

    @Override // p943x2.InterfaceC24874S
    /* JADX INFO: renamed from: b */
    public final void mo11379b() {
        LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = this.f63258b;
        layoutInflaterFactory2C19613h.f63185X.setAlpha(1.0f);
        layoutInflaterFactory2C19613h.f63188a0.m30973d(null);
        layoutInflaterFactory2C19613h.f63188a0 = null;
    }

    @Override // p315P0.C4569o, p943x2.InterfaceC24874S
    /* JADX INFO: renamed from: d */
    public final void mo6878d() {
        LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = this.f63258b;
        layoutInflaterFactory2C19613h.f63185X.setVisibility(0);
        if (layoutInflaterFactory2C19613h.f63185X.getParent() instanceof View) {
            View view = (View) layoutInflaterFactory2C19613h.f63185X.getParent();
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24861E.c.m30931b(view);
        }
    }
}
