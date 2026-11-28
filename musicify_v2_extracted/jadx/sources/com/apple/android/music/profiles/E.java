package com.apple.android.music.profiles;

import H.C1151a;
import Nj.C1699g;
import android.content.Context;
import androidx.glance.session.SessionWorker;
import kotlin.Unit;
import p195j3.C5085e;
import p446w0.C6458n1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class E implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f47594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f47595c;

    public /* synthetic */ E(Object obj, int i10, Object obj2) {
        this.f47593a = i10;
        this.f47594b = obj;
        this.f47595c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        boolean z10;
        switch (this.f47593a) {
            case 0:
                StringBuilder sbH = C1151a.h("Profile ID mismatch: entity.id=", ((W.d) ((W) this.f47594b)).f47680a, ", expected=");
                sbH.append((String) this.f47595c);
                return sbH.toString();
            case 1:
                C1699g.c((Nj.G) this.f47594b, null, null, new C5085e.a((SessionWorker.d.a) this.f47595c, null), 3);
                return Unit.f62964a;
            case 2:
                return Jc.a.d((Context) this.f47594b, (String) this.f47595c);
            default:
                U.L l = (U.L) this.f47594b;
                if (l.d()) {
                    C1699g.c((Nj.G) this.f47595c, null, null, new C6458n1(l, null), 3);
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
        }
    }
}
