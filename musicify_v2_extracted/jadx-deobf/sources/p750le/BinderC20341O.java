package p750le;

import android.content.Context;
import java.util.Set;
import je.C19512b;
import ke.AbstractC19926g;
import ne.C20838d;
import p144Ge.HandlerC1671f;
import p391Se.C6195b;
import p391Se.C6198e;
import p391Se.InterfaceC6199f;
import p412Te.BinderC6450d;

/* JADX INFO: renamed from: le.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC20341O extends BinderC6450d implements AbstractC19926g.a, AbstractC19926g.b {

    /* JADX INFO: renamed from: m */
    public static final C6195b f66008m = C6198e.f20886a;

    /* JADX INFO: renamed from: f */
    public final Context f66009f;

    /* JADX INFO: renamed from: g */
    public final HandlerC1671f f66010g;

    /* JADX INFO: renamed from: h */
    public final C6195b f66011h;

    /* JADX INFO: renamed from: i */
    public final Set f66012i;

    /* JADX INFO: renamed from: j */
    public final C20838d f66013j;

    /* JADX INFO: renamed from: k */
    public InterfaceC6199f f66014k;

    /* JADX INFO: renamed from: l */
    public C20328B f66015l;

    public BinderC20341O(Context context, HandlerC1671f handlerC1671f, C20838d c20838d) {
        attachInterface(this, "com.google.android.gms.signin.internal.ISignInCallbacks");
        this.f66009f = context;
        this.f66010g = handlerC1671f;
        this.f66013j = c20838d;
        this.f66012i = c20838d.f67625b;
        this.f66011h = f66008m;
    }

    @Override // p750le.InterfaceC20358d
    /* JADX INFO: renamed from: A */
    public final void mo26806A(int i10) {
        C20328B c20328b = this.f66015l;
        C20385y c20385y = (C20385y) c20328b.f65984f.f66057k.get(c20328b.f65980b);
        if (c20385y != null) {
            if (c20385y.f66111n) {
                c20385y.m26856l(new C19512b(17, null, null));
            } else {
                c20385y.mo26806A(i10);
            }
        }
    }

    @Override // p750le.InterfaceC20358d
    /* JADX INFO: renamed from: j1 */
    public final void mo26807j1() {
        this.f66014k.mo8463p(this);
    }

    @Override // p750le.InterfaceC20371k
    /* JADX INFO: renamed from: s */
    public final void mo26808s(C19512b c19512b) {
        this.f66015l.m26801b(c19512b);
    }
}
