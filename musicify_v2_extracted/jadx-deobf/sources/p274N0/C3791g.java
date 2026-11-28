package p274N0;

import androidx.lifecycle.InterfaceC9131C;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p592d1.InterfaceC18030a;
import p803oi.InterfaceC21222a;
import p984z0.C25576d1;
import p984z0.C25597k1;
import p984z0.C25600l1;
import p984z0.C25606n1;
import p984z0.C25613q;

/* JADX INFO: renamed from: N0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3791g implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12801a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f12802b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f12803c;

    public /* synthetic */ C3791g(Object obj, int i10, Object obj2) {
        this.f12801a = i10;
        this.f12802b = obj;
        this.f12803c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bf  */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        List listM14465u0;
        C25597k1 c25597k1M31789f;
        Object obj = this.f12803c;
        Object obj2 = this.f12802b;
        switch (this.f12801a) {
            case 0:
                C25613q c25613q = ((C3792h) obj2).f12805a;
                C25600l1 c25600l1 = c25613q.f88057c;
                C25597k1 c25597k1M31789f2 = c25600l1.m31789f();
                int i10 = 0;
                while (true) {
                    try {
                        C3799o c3799o = null;
                        if (i10 < c25600l1.f87978b) {
                            if (c25597k1M31789f2.m31777l(i10)) {
                                Object objM31779n = c25597k1M31789f2.m31779n(i10);
                                if (objM31779n != obj) {
                                    C25576d1 c25576d1 = objM31779n instanceof C25576d1 ? (C25576d1) objM31779n : null;
                                    if ((c25576d1 != null ? c25576d1.f87916a : null) == obj) {
                                    }
                                }
                                C3799o c3799o2 = new C3799o(i10, null);
                                c25597k1M31789f2.m31768c();
                                c3799o = c3799o2;
                                if (c3799o != null) {
                                    int i11 = c3799o.f12811a;
                                    Integer num = c3799o.f12812b;
                                    c25597k1M31789f = c25600l1.m31789f();
                                    try {
                                        ArrayList arrayListM5775c = C3787c.m5775c(c25597k1M31789f, i11, num);
                                        c25597k1M31789f.m31768c();
                                        listM14465u0 = C10083v.m14465u0(c25613q.m31930l0(), arrayListM5775c);
                                    } catch (Throwable th2) {
                                        c25597k1M31789f.m31768c();
                                        throw th2;
                                    }
                                } else {
                                    listM14465u0 = C10085x.f36819a;
                                }
                                return new C3785a(listM14465u0);
                            }
                            int[] iArr = c25597k1M31789f2.f87959b;
                            int i12 = i10 + 1;
                            int iM31839c = (i12 < c25597k1M31789f2.f87960c ? iArr[(i12 * 5) + 4] : c25597k1M31789f2.f87962e) - C25606n1.m31839c(i10, iArr);
                            int i13 = 0;
                            while (true) {
                                if (i13 >= iM31839c) {
                                    i10 = i12;
                                } else {
                                    Object objM31773h = c25597k1M31789f2.m31773h(i10, i13);
                                    if (objM31773h != obj) {
                                        C25576d1 c25576d2 = objM31773h instanceof C25576d1 ? (C25576d1) objM31773h : null;
                                        if ((c25576d2 != null ? c25576d2.f87916a : null) != obj) {
                                            i13++;
                                        }
                                    }
                                    c3799o = new C3799o(i10, Integer.valueOf(i13));
                                }
                            }
                        } else {
                            Unit unit = Unit.f64582a;
                        }
                        c25597k1M31789f2.m31768c();
                        if (c3799o != null) {
                            int i14 = c3799o.f12811a;
                            Integer num2 = c3799o.f12812b;
                            c25597k1M31789f = c25600l1.m31789f();
                            ArrayList arrayListM5775c2 = C3787c.m5775c(c25597k1M31789f, i14, num2);
                            c25597k1M31789f.m31768c();
                            listM14465u0 = C10083v.m14465u0(c25613q.m31930l0(), arrayListM5775c2);
                        } else {
                            listM14465u0 = C10085x.f36819a;
                        }
                        return new C3785a(listM14465u0);
                    } catch (Throwable th3) {
                        c25597k1M31789f2.m31768c();
                        throw th3;
                    }
                }
            case 1:
                ((InterfaceC18030a) obj2).mo24018a(0);
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            default:
                return ListenNowEpoxyController.countDownToLiveEvent_delegate$lambda$2((InterfaceC9131C) obj2, (ListenNowEpoxyController) obj);
        }
    }
}
