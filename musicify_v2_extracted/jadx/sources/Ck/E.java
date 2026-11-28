package Ck;

import android.net.ConnectivityManager;
import com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment;
import com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel;
import java.util.LinkedHashMap;
import kotlin.Unit;
import p312p1.InterfaceC5645a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class E implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2207c;

    public /* synthetic */ E(Object obj, int i10, Object obj2) {
        this.f2205a = i10;
        this.f2206b = obj;
        this.f2207c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f2205a) {
            case 0:
                return Boolean.valueOf(kotlin.jvm.internal.l.c(this.f2206b, ((K) this.f2207c).f2228k.getValue()));
            case 1:
                Q5.c cVar = (Q5.c) this.f2206b;
                ConnectivityManager connectivityManager = (ConnectivityManager) this.f2207c;
                synchronized (Q5.h.f15677b) {
                    LinkedHashMap linkedHashMap = Q5.h.f15678c;
                    linkedHashMap.remove(cVar);
                    if (linkedHashMap.isEmpty()) {
                        M5.r rVarA = M5.r.a();
                        int i10 = Q5.k.f15694a;
                        rVarA.getClass();
                        connectivityManager.unregisterNetworkCallback(Q5.h.f15676a);
                        Q5.h.f15681f = false;
                        Q5.h.f15679d = null;
                        Q5.h.f15680e = false;
                    }
                    break;
                }
                return Unit.f62964a;
            case 2:
                ((p308oi.l) this.f2206b).invoke(((Sa.Q) this.f2207c).f19232a);
                return Unit.f62964a;
            case 3:
                int i11 = FamilyMemberDetailsFragment.f43384e;
                FamilyMemberDetailsFragment familyMemberDetailsFragment = (FamilyMemberDetailsFragment) this.f2206b;
                familyMemberDetailsFragment.x1().performAction(familyMemberDetailsFragment.t1(), (FamilyMemberDetailsViewModel.b) this.f2207c);
                return Unit.f62964a;
            default:
                T0.A.a((T0.A) this.f2206b);
                InterfaceC5645a1 interfaceC5645a1 = (InterfaceC5645a1) this.f2207c;
                if (interfaceC5645a1 != null) {
                    interfaceC5645a1.a();
                }
                return Unit.f62964a;
        }
    }
}
