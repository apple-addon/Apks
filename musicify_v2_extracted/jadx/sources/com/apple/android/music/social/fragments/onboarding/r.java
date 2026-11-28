package com.apple.android.music.social.fragments.onboarding;

import androidx.lifecycle.MutableLiveData;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import p042bi.L;
import p446w0.C6461n4;
import p506z0.InterfaceC7000t0;
import p506z0.U0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f50242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f50243c;

    public /* synthetic */ r(Object obj, int i10, Object obj2) {
        this.f50241a = i10;
        this.f50242b = obj;
        this.f50243c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        LinkedHashSet linkedHashSetV;
        switch (this.f50241a) {
            case 0:
                String id2 = (String) obj;
                kotlin.jvm.internal.l.g(id2, "id");
                MutableLiveData<Set<String>> selectedPlaylistIds = ((SharePlaylistStepFragment) this.f50242b).i1().getSelectedPlaylistIds();
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) this.f50243c;
                if (((Set) interfaceC7000t0.getValue()).contains(id2)) {
                    Set set = (Set) interfaceC7000t0.getValue();
                    kotlin.jvm.internal.l.f(set, "SheetContent$lambda$3(...)");
                    linkedHashSetV = L.r(set, id2);
                } else {
                    Set set2 = (Set) interfaceC7000t0.getValue();
                    kotlin.jvm.internal.l.f(set2, "SheetContent$lambda$3(...)");
                    linkedHashSetV = L.v(set2, id2);
                }
                selectedPlaylistIds.setValue(linkedHashSetV);
                return Unit.f62964a;
            case 1:
                if (!((C6461n4) this.f50242b).d()) {
                    ((p308oi.a) this.f50243c).invoke();
                }
                return Unit.f62964a;
            default:
                U0 u9 = (U0) this.f50242b;
                Throwable th2 = (Throwable) this.f50243c;
                Throwable th3 = (Throwable) obj;
                synchronized (u9.f85932d) {
                    if (th2 == null) {
                        th2 = null;
                    } else if (th3 != null) {
                        try {
                            if (th3 instanceof CancellationException) {
                                th3 = null;
                            }
                            if (th3 != null) {
                                L0.a.g(th2, th3);
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    u9.f85934f = th2;
                    u9.f85949v.setValue(U0.d.ShutDown);
                }
                return Unit.f62964a;
        }
    }
}
