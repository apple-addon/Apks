package com.apple.android.music.profiles;

import android.content.Context;
import androidx.glance.session.SessionWorker;
import kotlin.Unit;
import p150H.C1787a;
import p204Jc.C2859a;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p418U.C6509L;
import p705j3.C19278e;
import p803oi.InterfaceC21222a;
import p920w0.C24151n1;

/* JADX INFO: renamed from: com.apple.android.music.profiles.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C14043E implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48880a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f48881b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f48882c;

    public /* synthetic */ C14043E(Object obj, int i10, Object obj2) {
        this.f48880a = i10;
        this.f48881b = obj;
        this.f48882c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        boolean z10;
        switch (this.f48880a) {
            case 0:
                StringBuilder sbM3022h = C1787a.m3022h("Profile ID mismatch: entity.id=", ((AbstractC14074W.d) ((AbstractC14074W) this.f48881b)).f48968a, ", expected=");
                sbM3022h.append((String) this.f48882c);
                return sbM3022h.toString();
            case 1:
                C4101g.m6221c((InterfaceC4052G) this.f48881b, null, null, new C19278e.a((SessionWorker.C9127d.a) this.f48882c, null), 3);
                return Unit.f64582a;
            case 2:
                return C2859a.m4706d((Context) this.f48881b, (String) this.f48882c);
            default:
                C6509L c6509l = (C6509L) this.f48881b;
                if (c6509l.mo4866d()) {
                    C4101g.m6221c((InterfaceC4052G) this.f48882c, null, null, new C24151n1(c6509l, null), 3);
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
        }
    }
}
