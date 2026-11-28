package p268Mf;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.internal.cast.C16546G6;
import com.google.android.gms.internal.cast.C16707b;
import com.google.android.gms.internal.cast.C16798l0;
import com.google.android.gms.internal.cast.C16807m0;
import ne.C20856m;
import p064Ck.C0681b0;
import p170I.C2124k1;
import p225Kc.C3278s;
import p234L0.C3428u;
import p372Rf.C5417p;
import p582ce.AbstractC10316i;
import p582ce.C10312e;
import p582ce.InterfaceC10318k;
import p753lh.C20394f;

/* JADX INFO: renamed from: Mf.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3723c implements InterfaceC10318k {

    /* JADX INFO: renamed from: a */
    public Object f12639a;

    public /* synthetic */ C3723c(Object obj) {
        this.f12639a = obj;
    }

    /* JADX INFO: renamed from: a */
    public int m5742a() {
        return 31 - ((int) (Math.log(((Enum[]) this.f12639a).length) / Math.log(2.0d)));
    }

    @Override // p582ce.InterfaceC10318k
    public void onSessionEnded(AbstractC10316i abstractC10316i, int i10) {
        C16798l0 c16798l0 = new C16798l0(9);
        c16798l0.f54624a = Integer.valueOf(i10);
        C16546G6 c16546g6 = (C16546G6) this.f12639a;
        c16798l0.f54625b = Boolean.valueOf(c16546g6.f54351b.f54335g == 2);
        c16546g6.m20390a(new C16807m0(c16798l0));
        c16546g6.m20392c();
    }

    @Override // p582ce.InterfaceC10318k
    public /* bridge */ /* synthetic */ void onSessionEnding(AbstractC10316i abstractC10316i) {
    }

    @Override // p582ce.InterfaceC10318k
    public void onSessionResumeFailed(AbstractC10316i abstractC10316i, int i10) {
        C16798l0 c16798l0 = new C16798l0(8);
        c16798l0.f54624a = Integer.valueOf(i10);
        C16807m0 c16807m0 = new C16807m0(c16798l0);
        C16546G6 c16546g6 = (C16546G6) this.f12639a;
        c16546g6.m20390a(c16807m0);
        c16546g6.m20392c();
    }

    @Override // p582ce.InterfaceC10318k
    public /* synthetic */ void onSessionResumed(AbstractC10316i abstractC10316i, boolean z10) {
        C16807m0 c16807m0 = new C16807m0(new C16798l0(4));
        C16546G6 c16546g6 = (C16546G6) this.f12639a;
        c16546g6.m20390a(c16807m0);
        C16707b c16707b = c16546g6.f54353d;
        C20856m.m27427h(c16707b);
        c16707b.m20489a((C10312e) abstractC10316i);
    }

    @Override // p582ce.InterfaceC10318k
    public void onSessionResuming(AbstractC10316i abstractC10316i, String str) {
        C16807m0 c16807m0 = new C16807m0(new C16798l0(7));
        C16546G6 c16546g6 = (C16546G6) this.f12639a;
        c16546g6.m20390a(c16807m0);
        C16707b c16707b = c16546g6.f54353d;
        C20856m.m27427h(c16707b);
        c16707b.m20489a((C10312e) abstractC10316i);
        C16707b c16707b2 = c16546g6.f54353d;
        C20856m.m27427h(c16707b2);
        String str2 = c16707b2.f54513k;
        if (str2 == null) {
            c16707b2.f54513k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            c16707b2.m20490b(4);
        }
    }

    @Override // p582ce.InterfaceC10318k
    public void onSessionStartFailed(AbstractC10316i abstractC10316i, int i10) {
        C16798l0 c16798l0 = new C16798l0(5);
        c16798l0.f54624a = Integer.valueOf(i10);
        C16807m0 c16807m0 = new C16807m0(c16798l0);
        C16546G6 c16546g6 = (C16546G6) this.f12639a;
        c16546g6.m20390a(c16807m0);
        c16546g6.m20392c();
    }

    @Override // p582ce.InterfaceC10318k
    public void onSessionStarted(AbstractC10316i abstractC10316i, String str) {
        C16807m0 c16807m0 = new C16807m0(new C16798l0(4));
        C16546G6 c16546g6 = (C16546G6) this.f12639a;
        c16546g6.m20390a(c16807m0);
        C16707b c16707b = c16546g6.f54353d;
        C20856m.m27427h(c16707b);
        c16707b.m20489a((C10312e) abstractC10316i);
        C16707b c16707b2 = c16546g6.f54353d;
        C20856m.m27427h(c16707b2);
        String str2 = c16707b2.f54513k;
        if (str2 == null) {
            c16707b2.f54513k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            c16707b2.m20490b(4);
        }
    }

    @Override // p582ce.InterfaceC10318k
    public void onSessionStarting(AbstractC10316i abstractC10316i) {
        C10312e c10312e = (C10312e) abstractC10316i;
        C16798l0 c16798l0 = new C16798l0(2);
        C16546G6 c16546g6 = (C16546G6) this.f12639a;
        c16798l0.f54625b = Boolean.valueOf(c16546g6.f54351b.f54335g == 2);
        c16546g6.m20390a(new C16807m0(c16798l0));
        C16707b c16707b = c16546g6.f54353d;
        C20856m.m27427h(c16707b);
        c16707b.m20489a(c10312e);
        c10312e.f37849m = c16546g6.f54354e;
    }

    @Override // p582ce.InterfaceC10318k
    public void onSessionSuspended(AbstractC10316i abstractC10316i, int i10) {
        C16798l0 c16798l0 = new C16798l0(6);
        c16798l0.f54624a = Integer.valueOf(i10);
        C16807m0 c16807m0 = new C16807m0(c16798l0);
        C16546G6 c16546g6 = (C16546G6) this.f12639a;
        c16546g6.m20390a(c16807m0);
        C16707b c16707b = c16546g6.f54353d;
        C20856m.m27427h(c16707b);
        c16707b.m20489a((C10312e) abstractC10316i);
    }

    public C3723c(Context context) {
        C20394f c20394f = new C20394f(context);
        C5417p c5417pM8045a = C5417p.m8045a(new C3278s(c20394f, C5417p.m8045a(C3728h.f12646a), new C2124k1(c20394f)));
        this.f12639a = C5417p.m8045a(new C3428u(c5417pM8045a, C5417p.m8045a(new C0681b0(c5417pM8045a))));
    }
}
